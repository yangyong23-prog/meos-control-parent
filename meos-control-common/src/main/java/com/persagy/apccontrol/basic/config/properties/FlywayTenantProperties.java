package com.persagy.apccontrol.basic.config.properties;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.cloud.context.config.annotation.RefreshScope;

import java.util.ArrayList;
import java.util.List;

/**
 * Flyway 多租户建库清单配置
 *
 * <p>与 ys-flyway-starter 读取同一配置键（paas.flyway.multi-tenant.tenants），让任务遍历的
 * 集团范围与实际建库清单同源，避免运维平台返回的集团和本部署生效的集团不一致。
 * 与 starter 的属性类绑定同键不冲突，Spring 允许多个 Bean 绑定同一前缀。</p>
 *
 * @since v7.261102.0
 */
@Data
@ConfigurationProperties(prefix = FlywayTenantProperties.KEY)
@RefreshScope
public class FlywayTenantProperties {

    public static final String KEY = "paas.flyway.multi-tenant";

    /**
     * 生效集团编码清单；云端由 Nacos 按环境配置，边缘端为 project.groupcode 单集团，本地关迁移时可为空
     */
    private List<String> tenants = new ArrayList<>();
}