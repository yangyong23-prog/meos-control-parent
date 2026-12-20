package com.persagy.apccontrol.config.properties;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.NestedConfigurationProperty;
import org.springframework.cloud.context.config.annotation.RefreshScope;

/**
 * 数据库业务配置文件
 *
 * <p>只登记应用内直接读取的业务参数，连接池配置仍由 application-db.yml 维护。</p>
 *
 * @since v7.261102.0
 */
@Data
@ConfigurationProperties(prefix = MysqlCfgProperties.KEY)
@RefreshScope
public class MysqlCfgProperties {

    public static final String KEY = "mysql";

    /**
     * 数据库配置
     */
    @NestedConfigurationProperty
    private Database database = new Database();

    /**
     * 数据库配置
     */
    @Data
    public static class Database {

        /**
         * 租户库名是否大小写敏感，默认 true
         */
        private Boolean tenantCaseSensitive = true;
    }
}
