# 测试环境与本地启动

验证 issue 前先选环境：**同一「运行监控管理」项目同时有 meosai 和 X 平台两端的问题**——issue 标题/描述带 `meosai` 的用 meosai-test，不带（测试同学提的 bug 默认）用 x-test；本地开发调试用 MeosAi-Dev。以上是云端（`meos-control-server`）。**meosai 平台没有边缘端**；边缘端（`meos-control-server-edge`）只属于 X 平台，且可能有多个边缘实例、每个实例对应单独的启动配置，见下文单独小节。

## 先查本机是否已有实例在跑（云端/边缘端通用）

用户有时会自己启动服务。调接口前先看 `127.0.0.1:8080` 是否已监听（如 `Test-NetConnection 127.0.0.1 -Port 8080 -InformationLevel Quiet`）；**已启动就直接复用该实例排查**，不要重复启动（会端口冲突），也不要停掉用户启动的进程。只有端口空闲时才自己启动，且用完停掉自己起的进程。

确认已有实例是哪一端/哪个环境，看 java 进程的命令行：

```powershell
Get-CimInstance Win32_Process -Filter "Name='java.exe'" | Select-Object ProcessId,CommandLine
```

- 主类 `com.persagy.apccontrol.ApcControlServerApplication` = 云端；`com.persagy.apccontrol.ApcControlServerEdgeApplication` = 边缘端。
- `NACOS_NAMESPACE`：`x_test`=x-test，`qa`=meosai-test，`dev`=MeosAi-Dev（边缘端是独立 UUID，见各运行配置）。

## 云端（meos-control-server）

### 本地启动

- 配置入口：`.run/X-Test.run.xml`（x-test）、`.run/MeosAi-Test.run.xml`（meosai-test）、`.run/MeosAi-Dev.run.xml`（dev）。均为 `local` profile、关闭 Nacos 注册，参数见各文件。
- 命令行启动：先打 jar（`meos-control-server/apps/java-server` 下 `mvn -B -DskipTests package`），再用运行配置里的 `-D...` VM 参数启动 `target/meos-control-server.jar`。
  - **PowerShell 陷阱**：每个 `-Dxxx` 参数必须单独加双引号，否则 `-Dspring.cloud...` 会被拆开报“找不到或无法加载主类”。
- 端口与路径：主端口 `8080`、管理端口 `8091`；**本地没有 `/meos-control-server` 路径前缀**（该前缀只由网关转发加），例如本地调 `http://127.0.0.1:8080/runAnalysis/report/chapterTree`。
- 业务请求要带 `group-code`、`project-id` 请求头（大小写各一份更稳，如 `group-code` + `groupcode`）。
- 启动约 35s 才出现 `Started ApcControlServerApplication`；之后还会做缓存初始化（可能再花几分钟），日志停住不代表未就绪，可直接调接口确认。
- 日志：`Start-Process` 重定向 stdout 到文件有缓冲（可能攒几百 KB 才落盘），排查时容易误以为没日志；要实时看请用后台终端直跑。
- `qa-gw.meos.net.cn` 网关无登录态返回 403，issue 里贴的 token 很快失效；不要依赖网关和旧 token 复现，查数据走本地启动或只读直连测试库。

### 环境坐标（不含凭证）

库账号/密码在 `.run/*.run.xml` 的 `-D` 参数与 Nacos 对应配置里，不要写进文档或记忆。

| 环境 | 运行配置 | Nacos（地址 / namespace / group） | MySQL / 租户库 |
| --- | --- | --- | --- |
| x-test（X 平台测试） | `.run/X-Test.run.xml` | `172.19.0.95:8848` / `x_test` / `X`（`common.platform: x`） | `172.19.0.45`，租户库如 `TYXK_meos_control`（无环境后缀）；库账号由运行配置 `-Ddatabase.main.username/password` 覆盖 |
| meosai-test | `.run/MeosAi-Test.run.xml` | `172.19.1.104:8848` / `qa` / `MEOS_AI`（`common.platform: meosai`） | `172.19.17.166`，租户库如 `TYXK_meos_control` |
| dev（本地） | `.run/MeosAi-Dev.run.xml` | `172.19.1.104:8848` / `dev` / `MEOS_AI` | `172.19.17.166`，租户库如 `TYXK_meos_control_dev` |
| 旧仓 Server-Test | `D:\IdeaProjects\meos-control-parent\.run\Server-Test.run.xml` | `172.19.0.241:8848` / `e1c7fa4c-0a35-49f7-8c3b-69a752276ce4` / `xp` | 与 x-test 同一个库 `172.19.0.45`（旧版 bootstrap 配置） |

已知环境数据差异：meosai-test（qa）的运行复盘报告项目没有 `shell_config_report` 壳配置、`analysis_report` 为空；运行复盘报告的测试数据在 x-test 库。

## 边缘端（meos-control-server-edge）

- **平台归属**：只有 X 平台有边缘端，meosai 没有边缘端。X 平台可能有多个边缘实例（不同项目/现场），**每个边缘实例对应一个单独的启动配置**和独立的 Nacos namespace；排查边缘端问题先确认是哪个边缘实例。
- 模块 `meos-control-server-edge`（工程在 `meos-control-server-edge/apps/java-server`），主类 `com.persagy.apccontrol.ApcControlServerEdgeApplication`，默认端口 **8080，与云端冲突**：本机同一时间通常只能起一端（要同时起需改 `server.port`）。
- 配置导入与云端不同：`x-common-edge.yml` + `meos-control-server-edge.yml`（group 默认 `X`）；`local` profile 再导入 `meos-control-server-edge-local.yml`。边缘端各环境 namespace 都是独立 ID，没有通用值。
- 运行配置：当前仓库已有 `.run/X-Test-Edge.run.xml` → Nacos `192.168.101.73:34038` / namespace `3da1f70c-ad6c-4553-a368-469398488a76` / group `X`；该配置额外带 `-Dspring.cloud.nacos.config.preference=local`（覆盖默认 REMOTE，本地配置优先）、`-Dpaas.flyway.enabled=true`、`-Dxxl.job.enabled=true`。新增边缘实例时按同样式建独立的 `*-Edge.run.xml`（旧仓 `meos-control-parent/.run/` 的 `Edge-Test-TYXK/TYXN/JTZGZDHCS5/TYIFC`、`Edge-PRE-*`、`Edge-Dev` 可参考）。
- 边缘端数据库/中间件坐标在其 Nacos 的 `x-common-edge.yml` 与 local 覆盖配置里，不在本文展开。

## 只读直连 MySQL

本机没有 mysql CLI，用仓库自带的只读查询工具（单文件 JDBC，仅允许 `SELECT/SHOW/DESCRIBE/DESC/EXPLAIN/WITH`，结果 UTF-8 TSV 落盘避免 PowerShell 中文乱码）：

```powershell
java -cp "D:\localRepository\com\mysql\mysql-connector-j\9.7.0\mysql-connector-j-9.7.0.jar" `
  scripts\db-query\DbQuery.java <host> <port> <user> <password> <database> "<SQL>" <outFile>
```

- 驱动在 Maven 本地仓库 `D:\localRepository\com\mysql\mysql-connector-j\9.7.0\`；找不到时从 `meos-control-server/apps/java-server/target/meos-control-server.jar` 的 `BOOT-INF/lib/` 解出。
- 工具强制只读；要改测试数据必须走应用接口（注意 `/runAnalysis/report/build` 这类接口会先删旧数据再重建，调用前确认）。
