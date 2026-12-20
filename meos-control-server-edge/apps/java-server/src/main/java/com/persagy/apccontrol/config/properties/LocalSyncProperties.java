package com.persagy.apccontrol.config.properties;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.cloud.context.config.annotation.RefreshScope;

/**
 * 本地同步配置文件
 *
 * @since v7.261102.0
 */
@Data
@ConfigurationProperties(prefix = LocalSyncProperties.KEY)
@RefreshScope
public class LocalSyncProperties {

    public static final String KEY = "local.sync";

    /**
     * 是否同步 shell 配置，默认开启
     */
    private Boolean shellConfig = true;
}
