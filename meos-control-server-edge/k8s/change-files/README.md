# 配置变更单目录（`*.change.yml`）

本目录是流水线 **「提交配置变更单」** 步骤（`cm_pipeline.py submit-changes`）的扫描目录，
对应配置中心接口 `POST /change-files/import-yaml`——把文件**原文**直传给 ps-config-server，
由服务端同步解析、校验、应用，CI 侧不解析文件内容。

扫描目录由 `k8s/k8s_config_params` 的 `CM_CHANGE_DIR` 指定（默认即本目录），
匹配规则是**递归** glob `**/*.change.yml`。

## 它解决什么问题

Nacos 配置内容如果直接在 Nacos 控制台改，改动不可 review、不可追溯、无法随代码一起回滚。
变更单把「这次要改哪个配置项、从什么改成什么」写成声明式 YAML 提交进仓库，
跟着代码走同一条流水线，由配置中心执行落库。

## 目录约定

```text
k8s/change-files/
├── README.md
├── examples/                          # 示例，*.change.yml.example 不会被扫描
│   ├── 20260817-add-redis.change.yml.example
│   ├── 20260817-update-datasource.change.yml.example
│   └── 20260817-delete-legacy-key.change.yml.example
└── <你的变更单>.change.yml             # 放这里才会被提交
```

**启用示例只需去掉 `.example` 后缀**：

```bash
cp k8s/change-files/examples/20260817-add-redis.change.yml.example \
   k8s/change-files/20260817-add-redis.change.yml
```

示例默认带 `.example` 后缀是刻意的：变更单一旦被扫描到就会**真实提交并执行**，
`action: add` 且目标资产不存在时服务端会自动建资产，不该在你没准备好时被误触发。

## 文件命名 = 幂等唯一键（最容易踩的坑）

`fileName`（不含路径的文件名）就是服务端的幂等唯一键，务必带日期或序号保证唯一。
CI 提交前会先调 `POST /change-files/batch-precheck` 批量预检，按 `verdict` 分流：

| 预检结果 | 流水线行为 |
| --- | --- |
| `NEW` | 提交执行 |
| `IDEMPOTENT_HIT` + `existingStatus=SUCCESS` | 跳过（已成功执行过，不重复执行） |
| `IDEMPOTENT_HIT` + `FAILED` / `VOIDED` | 同名重提（修好内容直接原名推，服务端按「修复重提」处理） |
| `CONFLICT` | **流水线直接失败**：同名单已成功执行且内容不一致，必须改文件名后重提 |

所以：

- 变更单是**一次性执行**的，已成功的单改内容会撞 `A0619`，请新建一个新文件名，不要改老文件；
- 同一次提交里两个文件同名（即使在不同子目录）流水线会直接报错——`fileName` 不含路径。

内容指纹按接口文档 §6.2 算：去 BOM → CRLF/CR 统一为 LF → 去每行行尾空白 → 末尾归一为单个 `\n`，
再取 SHA-256 小写 hex。由 `cm_client.content_fingerprint()` 实现，无需手工计算。

## 协议要点与错误码

```yaml
version: 1
metadata:
  app-name: ci-template-java     # 必填，服务编码，须与 CM_APP_CODE 一致
  side: cloud                    # 必填，cloud / edge，须与 CM_SIDE 一致
  target-type: nacos-config      # 必填，文件级默认目标资产类型
  author: zhangsan               # 必填
  date: 2026-08-17               # 必填，yyyy-MM-dd
  description: 新增 redis 连接配置  # 必填
changes:
  - action: add                   # add / update / delete
    target: ci-template-java.yml  # 目标资产文件名（Nacos DataId 对应的资产）
    path: spring.data.redis.host  # PathExpression，点号分隔
    value: "${REDIS_HOST}"
    comment: redis 主机地址
    change-status: 1              # 1=已确认；2=待确认（发布时阻断 A0605）
```

| 错误码 | 原因 | 处理 |
| --- | --- | --- |
| `A0605` | 有 `change-status: 2` 的待确认项 | 确认后改成 `1` |
| `A0606` | `changes[]` 项里写了部署环境字段（`profile`/`mode`/`side`/`groupCode`/`projectId`） | 环境差异靠环境变量表达，变更项里不许带 |
| `A0607` | `changeNo` 复用在不同内容上（服务端按 `app-name` + `date` 生成） | 改 `metadata.date` 或拆单 |
| `A0608` | `add` 的 key 已存在 | 改成 `action: update` |
| `A0609` | `update` / `delete` 的 key 不存在 | 改成 `action: add`，或核对 `path` |
| `A0610` | `metadata` 缺 `app-name` / `side` / `target-type` | 补齐 |
| `A0619` | 同名单已成功执行且内容不一致 | 改文件名重提 |
| `B0620` | `value` 里的 `${XXX}` 占位符在目标环境无对应变量 | 把变量加进 `CM_ENV_VAR_KEYS` 白名单并确保值非空（白名单现在默认留空，参见下方说明），或请运维在配置中心侧维护该变量 |

## `${XXX}` 与 `{{ env.XXX }}` 的区别

| 写法 | 谁来替换 | 用在哪 |
| --- | --- | --- |
| `${REDIS_HOST}` | **不替换**，原样存进配置，运行时由容器/框架解析 | 变更单的 `value`、Nacos 配置正文 |
| `{{ env.XXX }}` | ps-config-server 渲染时替换成 CI 上报的环境变量值 | 配置中心里的 K8s 资产（deployment / service / ingress …）|

两者不要混用。变更单里写 `{{ env.X }}` 不会被处理；
K8s 资产里写 `${X}` 会被原样留给容器，而构建期就能定死的值应该走 `{{ env.X }}`。
