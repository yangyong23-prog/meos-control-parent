package com.persagy.validate.utility.framework.jackson;

import com.persagy.validate.utility.annotation.jsr.NonNull;
import com.persagy.validate.utility.enumeration.base.BaseEnum;
import com.persagy.validate.utility.framework.jackson.deserializer.FormatterDeserializer;
import com.persagy.validate.utility.framework.jackson.serializer.BaseEnumSerializer;
import com.persagy.validate.utility.framework.jackson.serializer.FormatterSerializer;
import com.persagy.validate.utility.pattern.DatePattern;
import org.springframework.beans.BeanUtils;
import org.springframework.boot.jackson.autoconfigure.JacksonProperties;
import org.springframework.boot.jackson.autoconfigure.JsonMapperBuilderCustomizer;
import org.springframework.core.Ordered;
import org.springframework.util.ClassUtils;
import org.springframework.util.StringUtils;
import tools.jackson.core.StreamWriteFeature;
import tools.jackson.databind.json.JsonMapper;
import tools.jackson.databind.module.SimpleModule;
import tools.jackson.databind.ser.std.ToStringSerializer;

import java.math.BigInteger;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.Objects;
import java.util.TimeZone;

/**
 * Jackson自动配置
 *
 * <p>该类自动配置了 Jackson 的常用功能
 * 已默认配置序列化/反序列化规则如下:
 * <ul>
 *     <li>{@link BigInteger} auto mapping {@link String}</li>
 *     <li>{@link Long} auto mapping {@link String}</li>
 *     <li>{@link Enum} auto mapping {@link String}</li>
 *     <li>{@link BaseEnum} auto mapping {@link BaseEnum#value()}</li>
 *     <li>{@link Date} auto mapping if not configured {@code yyyy-MM-dd HH:mm:ss}</li>
 *     <li>{@link LocalDateTime} auto mapping if not configured {@code yyyy-MM-dd HH:mm:ss}</li>
 *     <li>{@link LocalDate} auto mapping {@code yyyy-MM-dd}</li>
 *     <li>{@link LocalTime} auto mapping {@code HH:mm:ss}</li>
 *     <li>{@link Year} auto mapping {@code yyyy}</li>
 *     <li>{@link YearMonth} auto mapping {@code yyyy-MM}</li>
 *     <li>{@link MonthDay} auto mapping {@code MM-dd}</li>
 *     <li>{@link ZonedDateTime} auto mapping {@code yyyy-MM-dd HH:mm:ss+HH:MM:ss[ZoneRegionId()]}</li>
 *     <li>{@link OffsetDateTime} auto mapping {@code yyyy-MM-dd HH:mm:ss+HH:MM:ss}</li>
 *     <li>{@link OffsetTime} auto mapping {@code HH:mm:ss+HH:MM:ss}</li>
 * </ul>
 * <p>该类采用 {@link JsonMapperBuilderCustomizer} 的原因是默认 Jackson 已存在一些默认配置内容,
 * 通过此种方式可以实现在不修改默认配置的情况下新增我们自定义的配置
 *
 * @author JiYinchuan
 * <p>迁移到 Jackson 3 / Spring Boot 4：改为实现 {@link JsonMapperBuilderCustomizer}，规则与原版一致。
 * 以最低优先级执行，覆盖 ys-json-starter 的同类型配置，保持与老框架一致的输出格式。
 *
 * @since 1.5.0
 */
public class JacksonObjectMapperBuilder implements JsonMapperBuilderCustomizer, Ordered {

    /**
     * 默认时区
     */
    private static final TimeZone DEFAULT_TIME_ZONE = StringUtils.parseTimeZoneString("GMT+8");

    /**
     * Jackson配置文件
     */
    private final JacksonProperties jacksonProperties;

    /**
     * 构造器
     *
     * @param jacksonProperties Jackson配置文件
     * @since 1.5.0
     */
    public JacksonObjectMapperBuilder(@NonNull JacksonProperties jacksonProperties) {
        this.jacksonProperties = jacksonProperties;
    }

    @Override
    public int getOrder() {
        return Ordered.LOWEST_PRECEDENCE;
    }

    @Override
    @SuppressWarnings({"unchecked", "rawtypes"})
    public void customize(JsonMapper.Builder builder) {
        builder.enable(StreamWriteFeature.WRITE_BIGDECIMAL_AS_PLAIN);

        SimpleModule module = new SimpleModule("utility-jackson");
        module.addSerializer(BigInteger.class, ToStringSerializer.instance);
        module.addSerializer(Long.class, ToStringSerializer.instance);
        module.addSerializer((Class) Enum.class, ToStringSerializer.instance);
        module.addSerializer((Class) BaseEnum.class, new BaseEnumSerializer());

        module.addSerializer(LocalTime.class, new FormatterSerializer<>(LocalTime.class, DatePattern.NORM_TIME_FORMATTER));
        module.addSerializer(LocalDate.class, new FormatterSerializer<>(LocalDate.class, DatePattern.NORM_DATE_FORMATTER));
        module.addSerializer(Year.class, new FormatterSerializer<>(Year.class, DatePattern.NORM_YEAR_FORMATTER));
        module.addSerializer(YearMonth.class,
                new FormatterSerializer<>(YearMonth.class, DatePattern.NORM_YEARMONTH_FORMATTER));
        module.addSerializer(MonthDay.class,
                new FormatterSerializer<>(MonthDay.class, DatePattern.NORM_MONTHDAY_FORMATTER));
        module.addSerializer(ZonedDateTime.class,
                new FormatterSerializer<>(ZonedDateTime.class, DatePattern.NORM_ZONED_DATETIME_FORMATTER));
        module.addSerializer(OffsetDateTime.class,
                new FormatterSerializer<>(OffsetDateTime.class, DatePattern.NORM_OFFSET_DATETIME_FORMATTER));
        module.addSerializer(OffsetTime.class,
                new FormatterSerializer<>(OffsetTime.class, DatePattern.NORM_OFFSET_TIME_FORMATTER));

        module.addDeserializer(LocalTime.class,
                new FormatterDeserializer<>(LocalTime.class, DatePattern.NORM_TIME_FORMATTER, LocalTime::from));
        module.addDeserializer(LocalDate.class,
                new FormatterDeserializer<>(LocalDate.class, DatePattern.NORM_DATE_FORMATTER, LocalDate::from));
        module.addDeserializer(Year.class,
                new FormatterDeserializer<>(Year.class, DatePattern.NORM_YEAR_FORMATTER, Year::from));
        module.addDeserializer(YearMonth.class,
                new FormatterDeserializer<>(YearMonth.class, DatePattern.NORM_YEARMONTH_FORMATTER, YearMonth::from));
        module.addDeserializer(MonthDay.class,
                new FormatterDeserializer<>(MonthDay.class, DatePattern.NORM_MONTHDAY_FORMATTER, MonthDay::from));
        module.addDeserializer(ZonedDateTime.class, new FormatterDeserializer<>(ZonedDateTime.class,
                DatePattern.NORM_ZONED_DATETIME_FORMATTER, ZonedDateTime::from));
        module.addDeserializer(OffsetDateTime.class, new FormatterDeserializer<>(OffsetDateTime.class,
                DatePattern.NORM_OFFSET_DATETIME_FORMATTER, OffsetDateTime::from));
        module.addDeserializer(OffsetTime.class, new FormatterDeserializer<>(OffsetTime.class,
                DatePattern.NORM_OFFSET_TIME_FORMATTER, OffsetTime::from));

        TimeZone timeZone = Objects.isNull(jacksonProperties.getTimeZone())
                ? DEFAULT_TIME_ZONE : jacksonProperties.getTimeZone();
        builder.defaultTimeZone(timeZone);

        DateTimeFormatter localDateTimeFormatter = DatePattern.NORM_DATETIME_FORMATTER;
        String dateFormat = jacksonProperties.getDateFormat();
        if (Objects.isNull(dateFormat)) {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat(DatePattern.NORM_DATETIME_PATTERN);
            simpleDateFormat.setTimeZone(timeZone);
            builder.defaultDateFormat(simpleDateFormat);
        } else {
            try {
                Class<?> dateFormatClass = ClassUtils.forName(dateFormat, null);
                builder.defaultDateFormat((DateFormat) BeanUtils.instantiateClass(dateFormatClass));
            } catch (ClassNotFoundException ex) {
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat(dateFormat);
                simpleDateFormat.setTimeZone(timeZone);
                builder.defaultDateFormat(simpleDateFormat);
                localDateTimeFormatter = DateTimeFormatter.ofPattern(dateFormat);
            }
        }
        module.addSerializer(LocalDateTime.class, new FormatterSerializer<>(LocalDateTime.class, localDateTimeFormatter));
        module.addDeserializer(LocalDateTime.class,
                new FormatterDeserializer<>(LocalDateTime.class, localDateTimeFormatter, LocalDateTime::from));
        builder.addModule(module);
    }
}
