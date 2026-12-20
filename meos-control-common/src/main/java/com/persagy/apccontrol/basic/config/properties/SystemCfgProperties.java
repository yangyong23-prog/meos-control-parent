package com.persagy.apccontrol.basic.config.properties;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.NestedConfigurationProperty;
import org.springframework.cloud.context.config.annotation.RefreshScope;

/**
 * 系统图与图标配置文件
 *
 * @since v7.261102.0
 */
@Data
@ConfigurationProperties(prefix = SystemCfgProperties.KEY)
@RefreshScope
public class SystemCfgProperties {

    public static final String KEY = "system";

    /**
     * 应用名称
     */
    private String appName = "";

    /**
     * 图例配置
     */
    @NestedConfigurationProperty
    private Legend legend = new Legend();

    /**
     * 系统图配置
     */
    @NestedConfigurationProperty
    private Graph graph = new Graph();

    /**
     * 图例配置
     */
    @Data
    public static class Legend {

        /**
         * 图标配置
         */
        @NestedConfigurationProperty
        private Icon icon = new Icon();

        /**
         * 图标配置
         */
        @Data
        public static class Icon {

            /**
             * 引擎图标 host
             */
            private String host = "";
        }
    }

    /**
     * 系统图配置
     */
    @Data
    public static class Graph {

        /**
         * 异步任务配置
         */
        @NestedConfigurationProperty
        private Async async = new Async();

        /**
         * 异步任务配置
         */
        @Data
        public static class Async {

            /**
             * 异步超时时间，单位秒，默认 120
             */
            private Long timeout = 120L;
        }
    }
}
