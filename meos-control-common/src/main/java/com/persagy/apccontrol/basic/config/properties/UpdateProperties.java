package com.persagy.apccontrol.basic.config.properties;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.NestedConfigurationProperty;
import org.springframework.cloud.context.config.annotation.RefreshScope;

/**
 * 更新开关配置文件
 *
 * @since v7.261102.0
 */
@Data
@ConfigurationProperties(prefix = UpdateProperties.KEY)
@RefreshScope
public class UpdateProperties {

    public static final String KEY = "update";

    /**
     * 系统更新配置
     */
    @NestedConfigurationProperty
    private SystemCfg system = new SystemCfg();

    /**
     * 系统更新配置
     */
    @Data
    public static class SystemCfg {

        /**
         * 是否更新系统图，默认开启
         */
        private Boolean graph = true;
    }
}
