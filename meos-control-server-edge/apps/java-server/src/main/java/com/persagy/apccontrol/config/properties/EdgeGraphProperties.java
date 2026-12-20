package com.persagy.apccontrol.config.properties;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.NestedConfigurationProperty;
import org.springframework.cloud.context.config.annotation.RefreshScope;

/**
 * 边缘端图形配置文件
 *
 * @since v7.261102.0
 */
@Data
@ConfigurationProperties(prefix = EdgeGraphProperties.KEY)
@RefreshScope
public class EdgeGraphProperties {

    public static final String KEY = "edge.graph";

    /**
     * 图片配置
     */
    @NestedConfigurationProperty
    private Pic pic = new Pic();

    /**
     * 图片配置
     */
    @Data
    public static class Pic {

        /**
         * MinIO 图标访问 host
         */
        private String host = "";
    }
}
