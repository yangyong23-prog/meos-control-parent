package com.persagy.validate.utility.enumeration;

import com.baomidou.mybatisplus.annotation.EnumValue;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.persagy.framework.common.i18n.I18nUtil;
import com.persagy.validate.utility.enumeration.base.BaseEnum;

import java.time.LocalTime;
import java.time.temporal.ChronoField;
import java.time.temporal.ChronoUnit;
import java.time.temporal.TemporalField;
import java.time.temporal.TemporalUnit;

/**
 * 时间类型枚举
 *
 * @author JiYinchuan
 * @since 1.3.1
 */
public enum TimeTypeEnum implements BaseEnum<String> {

    /**
     * 秒
     */
    SECOND("SECOND", I18nUtil.getString("ENUMERATION_SECOND", "秒")),

    /**
     * 分
     */
    MINUTE("MINUTE", I18nUtil.getString("ENUMERATION_MINUTE", "分")),

    /**
     * 时
     */
    HOUR("HOUR", I18nUtil.getString("ENUMERATION_HOUR", "时"));

    /**
     * 枚举值
     */
    @EnumValue
    private final String value;

    /**
     * 枚举信息
     */
    private final String reasonPhrase;

    /**
     * 构造器
     *
     * @param value        枚举值
     * @param reasonPhrase 枚举信息
     * @since 1.3.1
     */
    TimeTypeEnum(String value, String reasonPhrase) {
        this.value = value;
        this.reasonPhrase = reasonPhrase;
    }

    /**
     * 转换日期时间类型枚举
     *
     * @return 日期时间类型枚举
     * @since 1.3.1
     */
    public DateTimeTypeEnum toDateTimeTypeEnum() {
        switch (this) {
            case SECOND:
                return DateTimeTypeEnum.SECOND;
            case MINUTE:
                return DateTimeTypeEnum.MINUTE;
            case HOUR:
                return DateTimeTypeEnum.HOUR;
            default:
                throw BaseEnum.DEFAULT_ANALYZE_EXCEPTION.apply(this.getClass().getSimpleName(), this);
        }
    }

    /**
     * 转换时间
     *
     * @return {@code TemporalUnit }
     * @since 1.3.1
     */
    public TemporalUnit convertTemporalUnit() {
        switch (this) {
            case SECOND:
                return ChronoUnit.SECONDS;
            case MINUTE:
                return ChronoUnit.MINUTES;
            case HOUR:
                return ChronoUnit.HOURS;
            default:
                throw BaseEnum.DEFAULT_ANALYZE_EXCEPTION.apply(TimeTypeEnum.class.getSimpleName(), this);
        }
    }

    /**
     * 转换时间字段
     *
     * @return {@code TemporalField }
     * @since 1.4.3
     */
    public TemporalField convertTemporalField() {
        switch (this) {
            case SECOND:
                return ChronoField.SECOND_OF_MINUTE;
            case MINUTE:
                return ChronoField.MINUTE_OF_HOUR;
            case HOUR:
                return ChronoField.HOUR_OF_DAY;
            default:
                throw BaseEnum.DEFAULT_ANALYZE_EXCEPTION.apply(this.getClass().getSimpleName(), this);
        }
    }

    /**
     * 格式化时间
     *
     * @param source 数据源
     * @return 格式化后的时间
     * @since 1.3.1
     */
    public LocalTime truncate(LocalTime source) {
        switch (this) {
            case SECOND:
            case MINUTE:
            case HOUR:
                return source.truncatedTo(convertTemporalUnit());
            default:
                throw BaseEnum.DEFAULT_ANALYZE_EXCEPTION.apply(TimeTypeEnum.class.getSimpleName(), this);
        }
    }

    @Override
    public String value() {
        return this.value;
    }

    @Override
    public String getReasonPhrase() {
        return this.reasonPhrase;
    }

    @Override
    public String toString() {
        return this.value;
    }

    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static TimeTypeEnum resolve(String value) {
        return BaseEnum.analyze(value, TimeTypeEnum.class);
    }
}
