package com.persagy.validate.utility.framework.config.properties.children;

import com.persagy.validate.utility.framework.config.properties.UtilityProperties;
import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * Fastjson配置文件
 *
 * @author JiYinchuan
 * @since 1.5.0
 */
@Data
@ConfigurationProperties(prefix = UtilityFastjsonProperties.KEY)
public class UtilityFastjsonProperties {

    public static final String KEY = UtilityProperties.KEY + "." + "fastjson";

    /**
     * 是否启动自动配置
     */
    private boolean enable = true;

}
