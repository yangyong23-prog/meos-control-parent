package com.persagy.validate.utility.framework;

import org.jspecify.annotations.NonNull;
import com.persagy.validate.utility.framework.converter.DateConverter;
import com.persagy.validate.utility.framework.converter.LocalDateConverter;
import com.persagy.validate.utility.framework.converter.LocalDateTimeConverter;
import com.persagy.validate.utility.framework.converter.LocalTimeConverter;
import com.persagy.validate.utility.framework.converter.MonthDayConverter;
import com.persagy.validate.utility.framework.converter.OffsetDateTimeConverter;
import com.persagy.validate.utility.framework.converter.OffsetTimeConverter;
import com.persagy.validate.utility.framework.converter.YearConverter;
import com.persagy.validate.utility.framework.converter.YearMonthConverter;
import com.persagy.validate.utility.framework.converter.ZonedDateTimeConverter;
import com.persagy.validate.utility.framework.converter.enumeration.EnumConverterFactory;
import com.persagy.validate.utility.framework.jackson.JacksonObjectMapperBuilder;
import org.springframework.boot.jackson.autoconfigure.JacksonProperties;
import org.springframework.boot.jackson.autoconfigure.JsonMapperBuilderCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.format.FormatterRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * 通用自动配置类
 *
 * <p>提供两类能力：
 * <ul>
 *     <li><b>URL 参数（@RequestParam / @PathVariable）</b>：通过 {@link WebMvcConfigurer#addFormatters}
 *     注册各时间类型与枚举的 {@code Converter}，支持 {@code yyyy-MM-dd HH:mm:ss} 等中文习惯格式</li>
 *     <li><b>请求体（@RequestBody JSON）</b>：注册 {@link JacksonObjectMapperBuilder}，
 *     为全局 Jackson 追加时间格式与 Long 转字符串等规则</li>
 * </ul>
 *
 * <p><b>迁移说明</b>：原实现是 jar 内的自动配置（`@Configuration` + `spring.factories`），
 * 源码吸收并升级 Boot 4 后按 §16 规范改为 {@code @AutoConfiguration}，并通过
 * {@code META-INF/spring/org.springframework.boot.autoconfigure.AutoConfiguration.imports}
 * 注册。两类入口不能漏：少了 imports 文件自动配置不会加载。
 *
 * <p><b>装配策略</b>：两个 {@code @Bean} 不加 {@code @ConditionalOnMissingBean}——该开关是
 * jar 形态下供使用方注册同名 bean 让默认配置退让用的；源码吸收自维护后默认配置固定生效，
 * 调整默认行为直接改本类即可，无需保留覆盖入口。
 *
 * @author JiYinchuan
 * @since 1.5.0
 */
@org.springframework.boot.autoconfigure.AutoConfiguration
public class AutoConfiguration {

    /**
     * 注册 URL 参数的类型转换器
     *
     * <p>只影响 {@code @RequestParam} / {@code @PathVariable} 等非 JSON 入参；
     * {@code @RequestBody} 的时间格式由 {@link JacksonObjectMapperBuilder} 负责。
     *
     * @return WebMvcConfigurer 实例
     * @since 1.5.0
     */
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

    /**
     * 注册 Jackson 全局定制（作用于 {@code @RequestBody} 的序列化/反序列化）
     *
     * <p>Boot 4 已把自定义入口从 {@code Jackson2ObjectMapperBuilderCustomizer}
     * 改为 {@link JsonMapperBuilderCustomizer}，这里返回新实现即可被自动装配收集。
     *
     * @param jacksonProperties Boot 的 Jackson 配置（用于读取 time-zone / date-format）
     * @return JsonMapper 定制器
     * @since 1.5.0
     */
    @Bean
    public JsonMapperBuilderCustomizer persagyJsonMapperBuilderCustomizer(@NonNull JacksonProperties jacksonProperties) {
        return new JacksonObjectMapperBuilder(jacksonProperties);
    }
}
