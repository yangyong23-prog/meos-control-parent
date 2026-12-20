# 部署一次性执行 SQL

本目录存放部署时一次性执行的 SQL（非 Flyway 常规迁移）。

常规数据库迁移走 Flyway，脚本位于 `apps/java-server/src/main/resources/db/migration/`，由 ys-flyway-starter 统一接管，不在此目录维护。