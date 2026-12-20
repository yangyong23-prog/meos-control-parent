package com.persagy.validate.utility.enumeration;

import com.baomidou.mybatisplus.annotation.EnumValue;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.persagy.framework.common.i18n.I18nUtil;
import com.persagy.validate.utility.enumeration.base.BaseEnum;

import java.time.LocalDate;
import java.time.temporal.ChronoField;
import java.time.temporal.ChronoUnit;
import java.time.temporal.TemporalField;
import java.time.temporal.TemporalUnit;

/**
 * 日期类型枚举
 *
 * @author JiYinchuan
 * @since 1.3.1
 */
public enum DateTypeEnum implements BaseEnum<String> {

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
     * @since 1.3.1
     */
    DateTypeEnum(String value, String reasonPhrase) {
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
            case DAY:
                return DateTimeTypeEnum.DAY;
            case MONTH:
                return DateTimeTypeEnum.MONTH;
            case YEAR:
                return DateTimeTypeEnum.YEAR;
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
     * 转换日期
     *
     * @return {@code TemporalUnit }
     * @since 1.3.1
     */
    public TemporalUnit convertTemporalUnit() {
        switch (this) {
            case DAY:
                return ChronoUnit.DAYS;
            case MONTH:
                return ChronoUnit.MONTHS;
            case YEAR:
                return ChronoUnit.YEARS;
            default:
                throw BaseEnum.DEFAULT_ANALYZE_EXCEPTION.apply(DateTypeEnum.class.getSimpleName(), this);
        }
    }

    /**
     * 格式化时间
     *
     * @param source 数据源
     * @return 格式化后的时间
     * @since 1.3.1
     */
    public LocalDate truncate(LocalDate source) {
        switch (this) {
            case DAY:
                return source;
            case MONTH:
                return source.withDayOfMonth(1);
            case YEAR:
                return source.withMonth(1).withDayOfMonth(1);
            default:
                throw BaseEnum.DEFAULT_ANALYZE_EXCEPTION.apply(DateTypeEnum.class.getSimpleName(), this);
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
    public static DateTypeEnum resolve(String value) {
        return BaseEnum.analyze(value, DateTypeEnum.class);
    }
}
