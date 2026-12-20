# meos-control-server-edge

能源监控边缘端接口服务，面向边缘侧部署场景（`com.persagy:meos-control-server-edge`），自当前 meos-control-parent 工程拆分为独立代码仓库。

## CI/CD

本仓库为**可部署 Spring Boot 服务**，按 ci-template-java 模版接入 CI：`.gitea/workflows/build_deploy.yml` 为引导壳（禁止修改），构建时从中央 ci-template-infra 拉取基线；`k8s/k8s_env_config.yml` 为唯一 CI 配置（IMAGE_NAME=meos-control-server-edge、CM_SIDE=edge、VERSION_TAG=7.261102.0、MAVEN_MODULE_PATH=apps/java-server）。服务发布链路（打镜像 → 推 Harbor → 配置中心发布）适用。

## 项目结构

```text
meos-control-server-edge
├── .gitea/workflows/build_deploy.yml   # CI 引导壳（模版逐字）
├── k8s/
│   ├── k8s_env_config.yml              # 唯一 CI 配置
│   ├── change-files/                   # Nacos 配置变更单
│   └── performance-statement.md        # 性能声明
├── sql/                                # 部署一次性 SQL
└── apps/java-server/                   # 服务 Maven 工程（自包含，parent 直挂 ys-parent）
    ├── pom.xml
    └── src/
```

## 构建

```bash
# 前置：公共库入本地仓库（独立仓库场景走 deploy 私服后解析）
mvn -f ../../meos-control-common/pom.xml clean install -DskipTests

# 本服务打包（在本目录执行）
cd apps/java-server
mvn clean package -DskipTests
```

产物：`apps/java-server/target/meos-control-server-edge.jar`（Spring Boot 可执行 JAR）。

## 本地运行

启动类：`com.persagy.apccontrol.ApcControlServerEdgeApplication`

| 端口 | 用途 |
| --- | --- |
| 8080 | 服务主端口 |

启动前准备 Nacos 参数：`NACOS_SERVERS`（host:port）/ `NACOS_USERNAME` / `NACOS_PASSWORD` / `NACOS_NAMESPACE` / `NACOS_GROUP`，与云端同名同义（可通过 `-DNACOS_SERVERS=...` 启动参数传入）。

```bash
cd apps/java-server
mvn spring-boot:run
# 或打包后运行
java -jar target/meos-control-server-edge.jar
```

接口文档：`http://localhost:8080/doc.html`

## 配置说明

- `application.yml` 通过 `spring.config.import` 导入 Nacos 远端配置：`x-common-edge.yml`（公共）与 `meos-control-server-edge.yml`（服务私有），`optional:` 前缀保证配置中心不可用时可本地启动。
- 默认引入 profile：paas、db、redis、knife4j、rabbitmq、xxljob、kafka。
- 数据库：人大金仓（Flyway postgresql 方言）。Flyway 迁移脚本位于 `apps/java-server/src/main/resources/db/migration/`。
- 边缘能力：MQTT 消息收发（ys-mqtt-starter）、SSE 数据推送；历史 WebSocket 保留兼容（冻结，新变更一律走 SSE）。

## 技术栈

JDK 25 / Spring Boot 4.1.1 / ys-cloud 2026.10.3 / Nacos / Maven。

## 测试

```bash
cd apps/java-server
mvn test
```