package com.persagy.validate.utility.framework.jackson;

import com.persagy.validate.utility.enumeration.base.BaseEnum;
import org.jspecify.annotations.NonNull;
import com.persagy.validate.utility.framework.jackson.serializer.BaseEnumSerializer;
import com.persagy.validate.utility.framework.jackson.deserializer.CompatibleLocalDateTimeDeserializer;
import com.persagy.validate.utility.pattern.DatePattern;
import org.springframework.boot.jackson.autoconfigure.JacksonProperties;
import org.springframework.boot.jackson.autoconfigure.JsonMapperBuilderCustomizer;
import tools.jackson.core.StreamWriteFeature;
import tools.jackson.databind.json.JsonMapper;
import tools.jackson.databind.cfg.ConstructorDetector;
import tools.jackson.databind.module.SimpleModule;
import tools.jackson.databind.ext.javatime.deser.LocalDateDeserializer;
import tools.jackson.databind.ext.javatime.deser.LocalDateTimeDeserializer;
import tools.jackson.databind.ext.javatime.deser.LocalTimeDeserializer;
import tools.jackson.databind.ext.javatime.deser.MonthDayDeserializer;
import tools.jackson.databind.ext.javatime.deser.YearDeserializer;
import tools.jackson.databind.ext.javatime.deser.YearMonthDeserializer;
import tools.jackson.databind.ext.javatime.ser.LocalDateSerializer;
import tools.jackson.databind.ext.javatime.ser.LocalDateTimeSerializer;
import tools.jackson.databind.ext.javatime.ser.LocalTimeSerializer;
import tools.jackson.databind.ext.javatime.ser.MonthDaySerializer;
import tools.jackson.databind.ext.javatime.ser.YearMonthSerializer;
import tools.jackson.databind.ext.javatime.ser.YearSerializer;

import java.math.BigInteger;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.MonthDay;
import java.time.Year;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.util.Objects;
import java.util.TimeZone;

/**
 * Jackson 自动配置
 *
 * <p>该类自动配置了全局的 Jackson 序列化/反序列化规则（作用于 {@code @RequestBody}）：
 * <ul>
 *     <li>{@link BigInteger} / {@link Long} 遵循框架大数策略，SMART 模式下仅超出 JS 安全整数范围时转字符串</li>
 *     <li>{@link BaseEnum} 按其 {@code value()} 序列化</li>
 *     <li>常用时间类型统一使用 {@link DatePattern} 中定义的中文习惯格式</li>
 * </ul>
 * <p>实现 {@link JsonMapperBuilderCustomizer} 是为了在 Spring Boot 已有的
 * Jackson 默认配置之上"追加"自定义规则，而不是整体替换默认 {@code ObjectMapper}。
 *
 * <p><b>迁移说明</b>：
 * <ul>
 *     <li>原实现基于 Jackson 2 的 {@code Jackson2ObjectMapperBuilderCustomizer}，
 *     升级后改为 {@link JsonMapperBuilderCustomizer}；</li>
 *     <li>Jackson 3 移除了 builder 级的 {@code serializerByType/deserializerByType}，
 *     改为在 {@link SimpleModule} 中按类型注册；</li>
 *     <li>{@code OffsetDateTime} / {@code OffsetTime} / {@code ZonedDateTime} 的自定义
 *     serializer 在 Jackson 3 中构造器为 protected，无法复用，改为使用框架默认实现
 *     （ISO-8601，与本项目其他接口无冲突）。</li>
 * </ul>
 *
 * @author JiYinchuan
 * @since 1.5.0
 */
public class JacksonObjectMapperBuilder implements JsonMapperBuilderCustomizer {

    /**
     * 默认时区
     */
    private static final TimeZone DEFAULT_TIME_ZONE = TimeZone.getTimeZone("GMT+8");

    /**
     * Jackson 配置文件
     */
    private final JacksonProperties jacksonProperties;

    /**
     * 构造器
     *
     * @param jacksonProperties Jackson 配置文件
     * @since 1.5.0
     */
    public JacksonObjectMapperBuilder(@NonNull JacksonProperties jacksonProperties) {
        this.jacksonProperties = jacksonProperties;
    }

    @Override
    public void customize(JsonMapper.@NonNull Builder builder) {
        // Boot 4 未配置时默认填充 DEFAULT；仅此时应用项目兼容策略，其他显式策略不得被覆盖。
        if (JacksonProperties.ConstructorDetectorStrategy.DEFAULT.equals(this.jacksonProperties.getConstructorDetector())) {
            builder.constructorDetector(ConstructorDetector.DEFAULT.withAllowImplicitWithDefaultConstructor(false));
        }
        SimpleModule module = new SimpleModule("persagy-javatime-custom");
        String dateFormat = this.jacksonProperties.getDateFormat();
        DateTimeFormatter dateTimeFormatter = Objects.isNull(dateFormat)
                ? DatePattern.NORM_DATETIME_FORMATTER : DateTimeFormatter.ofPattern(dateFormat);

        // 数字规则由先执行的 ys-cloud 定制器统一承接，避免本模块再次覆盖 SMART/STRING/NONE 配置。
        // 序列化器已声明 BaseEnum 为 handledType，直接注册并按 value() 输出。
        module.addSerializer(new BaseEnumSerializer());

        // 时间类型统一按 DatePattern 中的中文习惯格式输出
        module.addSerializer(LocalTime.class, new LocalTimeSerializer(DatePattern.NORM_TIME_FORMATTER));
        module.addSerializer(LocalDate.class, new LocalDateSerializer(DatePattern.NORM_DATE_FORMATTER));
        module.addSerializer(LocalDateTime.class, new LocalDateTimeSerializer(dateTimeFormatter));
        module.addSerializer(Year.class, new YearSerializer(DatePattern.NORM_YEAR_FORMATTER));
        module.addSerializer(YearMonth.class, new YearMonthSerializer(DatePattern.NORM_YEARMONTH_FORMATTER));
        module.addSerializer(MonthDay.class, new MonthDaySerializer(DatePattern.NORM_MONTHDAY_FORMATTER));

        // 反序列化同样绑定格式：前端传 "yyyy-MM-dd HH:mm:ss" 时不需要每个 DTO 再加 @JsonFormat
        module.addDeserializer(LocalTime.class, new LocalTimeDeserializer(DatePattern.NORM_TIME_FORMATTER));
        module.addDeserializer(LocalDate.class, new LocalDateDeserializer(DatePattern.NORM_DATE_FORMATTER));
        // 默认协议兼容旧框架的多格式和毫秒时间戳；显式全局格式保持严格解析。
        module.addDeserializer(LocalDateTime.class, Objects.isNull(dateFormat)
                ? new CompatibleLocalDateTimeDeserializer() : new LocalDateTimeDeserializer(dateTimeFormatter));
        module.addDeserializer(Year.class, new YearDeserializer(DatePattern.NORM_YEAR_FORMATTER));
        module.addDeserializer(YearMonth.class, new YearMonthDeserializer(DatePattern.NORM_YEARMONTH_FORMATTER));
        module.addDeserializer(MonthDay.class, new MonthDayDeserializer(DatePattern.NORM_MONTHDAY_FORMATTER));

        builder.addModule(module);

        // BigDecimal 以普通小数输出，避免科学计数法导致前端展示异常
        builder.enable(StreamWriteFeature.WRITE_BIGDECIMAL_AS_PLAIN);

        // 未显式配置时区时使用项目统一的 GMT+8
        if (Objects.isNull(this.jacksonProperties.getTimeZone())) {
            builder.defaultTimeZone(DEFAULT_TIME_ZONE);
        }

        // 未显式配置 java.util.Date 格式时，默认按 yyyy-MM-dd HH:mm:ss 输出
        if (Objects.isNull(this.jacksonProperties.getDateFormat())) {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat(DatePattern.NORM_DATETIME_PATTERN);
            simpleDateFormat.setTimeZone(DEFAULT_TIME_ZONE);
            builder.defaultDateFormat(simpleDateFormat);
        }
    }
}
