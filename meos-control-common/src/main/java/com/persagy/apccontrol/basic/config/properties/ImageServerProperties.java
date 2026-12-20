package com.persagy.apccontrol.basic.config.properties;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.cloud.context.config.annotation.RefreshScope;

/**
 * 图片服务凭证配置文件
 *
 * @since v7.261102.0
 */
@Data
@ConfigurationProperties(prefix = ImageServerProperties.KEY)
@RefreshScope
public class ImageServerProperties {

    public static final String KEY = "image.server";

    /**
     * 图片服务系统标识
     */
    private String systemId = "";

    /**
     * 图片服务密钥
     */
    private String secret = "";
}
