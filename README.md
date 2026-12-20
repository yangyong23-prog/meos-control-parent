# meos-control（边缘）

本仓库跟随上游 2026-12-18 代码包的结构：

- `meos-control-common/`：云边共用公共库（上游 `meos-control-common` 7.261102.0，源码取自私服 sources 包）
- `meos-control-server-edge/`：边缘端服务（上游 `meos-control-server-edge` 代码包）
- `docs/`：上游 `meos-control-module` 的设计文档；`docs/opt/` 是我们改造项的开关清单

分支约定：每次拿到上游新代码包，先提交一份“纯上游快照”，再把我们的改造合并上去，改造均由 `switch.opt.*` 开关控制，默认关闭。

构建（JDK 25）：

```bash
mvn -f meos-control-common/pom.xml clean install -DskipTests
mvn -f meos-control-server-edge/apps/java-server/pom.xml clean package -DskipTests
```
