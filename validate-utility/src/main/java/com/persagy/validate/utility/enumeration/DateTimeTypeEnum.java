package com.persagy.validate.utility.enumeration;

import com.baomidou.mybatisplus.annotation.EnumValue;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.persagy.framework.common.i18n.I18nUtil;
import com.persagy.validate.utility.enumeration.base.BaseEnum;

import java.time.LocalDateTime;
import java.time.temporal.ChronoField;
import java.time.temporal.ChronoUnit;
import java.time.temporal.TemporalField;
import java.time.temporal.TemporalUnit;

/**
 * 日期时间类型枚举
 *
 * @author JiYinchuan
 * @since 1.3.0
 */
public enum DateTimeTypeEnum implements BaseEnum<String> {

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
    HOUR("HOUR", I18nUtil.getString("ENUMERATION_HOUR", "时")),

    /**
     * 日
     */
    DAY("DAY", I18nUtil.getString("ENUMERATION_DAY", "日")),

    /**
     * 月
     */
    MONTH("MONTH", I18nUtil.getString("ENUMERATION_MONTH", "月")),

    /**
     * 年
     */
    YEAR("YEAR", I18nUtil.getString("ENUMERATION_YEAR", "年"));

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
     * @since 1.3.0
     */
    DateTimeTypeEnum(String value, String reasonPhrase) {
        this.value = value;
        this.reasonPhrase = reasonPhrase;
    }

    /**
     * 转换时间单位
     *
     * @return {@code TemporalUnit }
     * @since 1.3.0
     */
    public TemporalUnit convertTemporalUnit() {
        switch (this) {
            case SECOND:
                return ChronoUnit.SECONDS;
            case MINUTE:
                return ChronoUnit.MINUTES;
            case HOUR:
                return ChronoUnit.HOURS;
            case DAY:
                return ChronoUnit.DAYS;
            case MONTH:
                return ChronoUnit.MONTHS;
            case YEAR:
                return ChronoUnit.YEARS;
            default:
                throw BaseEnum.DEFAULT_ANALYZE_EXCEPTION.apply(this.getClass().getSimpleName(), this);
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
            case DAY:
                return ChronoField.DAY_OF_MONTH;
            case MONTH:
                return ChronoField.MONTH_OF_YEAR;
            case YEAR:
                return ChronoField.YEAR;
            default:
                throw BaseEnum.DEFAULT_ANALYZE_EXCEPTION.apply(this.getClass().getSimpleName(), this);
        }
    }

    /**
     * 格式化时间
     *
     * @param source 数据源
     * @return 格式化后的时间
     * @since 1.3.0
     */
    public LocalDateTime truncate(LocalDateTime source) {
        switch (this) {
            case SECOND:
            case MINUTE:
            case HOUR:
            case DAY:
                return source.truncatedTo(convertTemporalUnit());
            case MONTH:
                return source.truncatedTo(ChronoUnit.DAYS).withDayOfMonth(1);
            case YEAR:
                return source.truncatedTo(ChronoUnit.DAYS).withMonth(1).withDayOfMonth(1);
            default:
                throw BaseEnum.DEFAULT_ANALYZE_EXCEPTION.apply(DateTimeTypeEnum.class.getSimpleName(), this);
        }
    }

    /**
     * 是否为日期
     *
     * @return 是否为日期
     * @since 1.3.1
     */
    public boolean isDate() {
        switch (this) {
            case DAY:
            case MONTH:
            case YEAR:
                return true;
            default:
                return false;
        }
    }

    /**
     * 是否为时间
     *
     * @return 是否为时间
     * @since 1.3.1
     */
    public boolean isTime() {
        switch (this) {
            case SECOND:
            case MINUTE:
            case HOUR:
                return true;
            default:
                return false;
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
    public static DateTimeTypeEnum resolve(String value) {
        return BaseEnum.analyze(value, DateTimeTypeEnum.class);
    }
}
