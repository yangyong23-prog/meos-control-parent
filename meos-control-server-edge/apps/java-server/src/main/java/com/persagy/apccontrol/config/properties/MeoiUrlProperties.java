package com.persagy.apccontrol.config.properties;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.cloud.context.config.annotation.RefreshScope;

/**
 * MEOI 地址配置文件
 *
 * @since v7.261102.0
 */
@Data
@ConfigurationProperties(prefix = MeoiUrlProperties.KEY)
@RefreshScope
public class MeoiUrlProperties {

    public static final String KEY = "meoi.url";

    /**
     * 地址前缀
     */
    private String pre = "";
}
