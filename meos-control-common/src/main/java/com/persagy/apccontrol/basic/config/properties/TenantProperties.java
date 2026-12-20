package com.persagy.apccontrol.basic.config.properties;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.cloud.context.config.annotation.RefreshScope;

import java.util.ArrayList;
import java.util.List;

/**
 * 租户初始化配置文件
 *
 * @since v7.261102.0
 */
@Data
@ConfigurationProperties(prefix = TenantProperties.KEY)
@RefreshScope
public class TenantProperties {

    public static final String KEY = "tenant.data.init";

    /**
     * 指定可用的集团编码清单；为空时查询全部有效集团
     */
    private List<String> assignTenants = new ArrayList<>();
}
