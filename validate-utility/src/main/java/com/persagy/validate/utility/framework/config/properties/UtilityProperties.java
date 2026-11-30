package com.persagy.validate.utility.framework.config.properties;

import com.persagy.validate.utility.framework.config.properties.children.UtilityFastjsonProperties;
import com.persagy.validate.utility.framework.config.properties.children.UtilityJacksonProperties;
import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.boot.context.properties.NestedConfigurationProperty;

/**
 * 配置文件
 *
 * @author JiYinchuan
 * @since 1.5.0
 */
@Data
@ConfigurationProperties(prefix = UtilityProperties.KEY)
@EnableConfigurationProperties({
        UtilityJacksonProperties.class,
        UtilityFastjsonProperties.class
})
public class UtilityProperties {

    public static final String KEY = "utility";

    /**
     * Jackson配置文件
     */
    @NestedConfigurationProperty
    private UtilityJacksonProperties jackson = new UtilityJacksonProperties();

    /**
     * Fastjson配置文件
     */
    @NestedConfigurationProperty
    private UtilityFastjsonProperties fastjson = new UtilityFastjsonProperties();

}
