package com.persagy.apccontrol.basic.config.properties;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.cloud.context.config.annotation.RefreshScope;

/**
 * 公共配置文件，对应 Nacos 共享配置 x-common-cloud.yml 中的 common 段
 *
 * @since v7.261102.0
 */
@Data
@ConfigurationProperties(prefix = CommonProperties.KEY)
@RefreshScope
public class CommonProperties {

    public static final String KEY = "common";

    /**
     * 部署平台标识，由 x-common-cloud.yml 统一下发；取值 meosai 表示 meos-ai 平台。
     * 取代原 switch.meosAi 开关，避免各服务私有配置重复声明平台归属
     */
    private String platform;
}