package com.persagy.apccontrol.config.properties;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.NestedConfigurationProperty;
import org.springframework.cloud.context.config.annotation.RefreshScope;

/**
 * PAAS 平台业务配置文件
 *
 * <p>只登记应用内直接读取的业务参数，PAAS starter 自身配置不入此类。</p>
 *
 * @since v7.261102.0
 */
@Data
@ConfigurationProperties(prefix = PaasCfgProperties.KEY)
@RefreshScope
public class PaasCfgProperties {

    public static final String KEY = "paas";

    /**
     * WebSocket 端口，默认 8849
     */
    private String websocketPort = "8849";

    /**
     * MQTT 配置
     */
    @NestedConfigurationProperty
    private Mqtt mqtt = new Mqtt();

    /**
     * MQTT 配置
     */
    @Data
    public static class Mqtt {

        /**
         * 是否启用 MQTT，默认开启
         */
        private Boolean enabled = true;
    }
}
