package com.persagy.validate.utility.framework;

import com.persagy.validate.utility.annotation.jsr.NonNull;
import com.persagy.validate.utility.framework.config.properties.UtilityProperties;
import com.persagy.validate.utility.framework.config.properties.children.UtilityJacksonProperties;
import com.persagy.validate.utility.framework.converter.*;
import com.persagy.validate.utility.framework.converter.enumeration.EnumConverterFactory;
import com.persagy.validate.utility.framework.jackson.JacksonObjectMapperBuilder;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.jackson.autoconfigure.JacksonProperties;
import org.springframework.boot.jackson.autoconfigure.JsonMapperBuilderCustomizer;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.format.FormatterRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * WebMvc自动配置类
 *
 * @author JiYinchuan
 * @since 1.5.0
 */
@org.springframework.boot.autoconfigure.AutoConfiguration
@EnableConfigurationProperties(UtilityProperties.class)
public class AutoConfiguration {

    @Bean
    public WebMvcConfigurer webMvcConfigurer() {
        return new WebMvcConfigurer() {
            @Override
            public void addFormatters(@NonNull FormatterRegistry registry) {
                registry.addConverterFactory(new EnumConverterFactory());
                registry.addConverter(new DateConverter());
                registry.addConverter(new LocalDateTimeConverter());
                registry.addConverter(new LocalDateConverter());
                registry.addConverter(new LocalTimeConverter());
                registry.addConverter(new YearConverter());
                registry.addConverter(new YearMonthConverter());
                registry.addConverter(new MonthDayConverter());
                registry.addConverter(new ZonedDateTimeConverter());
                registry.addConverter(new OffsetDateTimeConverter());
                registry.addConverter(new OffsetTimeConverter());
            }
        };
    }

    @Configuration(proxyBeanMethods = false)
    @ConditionalOnProperty(
            prefix = UtilityJacksonProperties.KEY,
            name = "enable",
            havingValue = "true",
            matchIfMissing = true
    )
    static class JacksonAutoConfiguration {

        @Bean
        public JsonMapperBuilderCustomizer utilityJsonMapperBuilderCustomizer(
                JacksonProperties jacksonProperties) {
            return new JacksonObjectMapperBuilder(jacksonProperties);
        }
    }
}
