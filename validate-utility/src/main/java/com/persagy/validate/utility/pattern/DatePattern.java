package com.persagy.validate.utility.pattern;

import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeFormatterBuilder;
import java.time.format.ResolverStyle;
import java.time.format.SignStyle;

import static java.time.temporal.ChronoField.*;

/**
 * 时间格式
 *
 * <p>Pattern:
 * <ul>
 *     <li><b>yyyy-MM-dd HH:mm:ss</b> - NORM_DATETIME_PATTERN</li>
 *     <li><b>yyyy-MM-dd</b> - NORM_DATE_PATTERN</li>
 *     <li><b>HH:mm:ss</b> - NORM_TIME_PATTERN</li>
 *     <li><b>yyyy</b> - NORM_YEAR_PATTERN</li>
 *     <li><b>yyyy-MM</b> - NORM_YEARMONTH_PATTERN</li>
 *     <li><b>MM-dd</b> - NORM_MONTHDAY_PATTERN</li>
 * </ul>
 * <p>Formatter:
 * <ul>
 *     <li><b>yyyy-MM-dd HH:mm:ss</b> - NORM_DATETIME_FORMATTER</li>
 *     <li><b>yyyy-MM-dd</b> - NORM_DATE_FORMATTER</li>
 *     <li><b>HH:mm:ss</b> - NORM_TIME_FORMATTER</li>
 *     <li><b>yyyy-MM-dd HH:mm:ss+HH:MM:ss</b> - NORM_OFFSET_DATETIME_FORMATTER</li>
 *     <li><b>yyyy-MM-dd HH:mm:ss+HH:MM:ss[ZoneRegionId()]</b> - NORM_ZONED_DATETIME_FORMATTER</li>
 *     <li><b>yyyy</b> - NORM_YEAR_FORMATTER</li>
 *     <li><b>yyyy-MM</b> - NORM_YEARMONTH_FORMATTER</li>
 *     <li><b>MM-dd</b> - NORM_MONTHDAY_FORMATTER</li>
 *     <li><b>HH:mm:ss+HH:MM:ss</b> - NORM_OFFSET_TIME_FORMATTER</li>
 * </ul>
 *
 * @author JiYinchuan
 * @since 1.0.0
 */
public class DatePattern {

    /**
     * 时间格式 [yyyy-MM-dd HH:mm:ss]
     */
    public static final String NORM_DATETIME_PATTERN = "yyyy-MM-dd HH:mm:ss";
    public static final DateTimeFormatter NORM_DATETIME_FORMATTER;

    /**
     * 时间格式 [yyyy-MM-dd HH:mm:ss+HH:MM:ss]
     */
    public static final DateTimeFormatter NORM_OFFSET_DATETIME_FORMATTER;

    /**
     * 时间格式 [yyyy-MM-dd HH:mm:ss+HH:MM:ss[ZoneRegionId()]]
     */
    public static final DateTimeFormatter NORM_ZONED_DATETIME_FORMATTER;

    /**
     * 时间格式 [yyyy-MM-dd]
     */
    public static final String NORM_DATE_PATTERN = "yyyy-MM-dd";
    public static final DateTimeFormatter NORM_DATE_FORMATTER;

    /**
     * 时间格式 [yyyy]
     */
    public static final String NORM_YEAR_PATTERN = "yyyy";
    public static final DateTimeFormatter NORM_YEAR_FORMATTER;

    /**
     * 时间格式 [yyyy-MM]
     */
    public static final String NORM_YEARMONTH_PATTERN = "yyyy-MM";
    public static final DateTimeFormatter NORM_YEARMONTH_FORMATTER;

    /**
     * 时间格式 [MM-dd]
     */
    public static final String NORM_MONTHDAY_PATTERN = "MM-dd";
    public static final DateTimeFormatter NORM_MONTHDAY_FORMATTER;

    /**
     * 时间格式 [HH:mm:ss]
     */
    public static final String NORM_TIME_PATTERN = "HH:mm:ss";
    public static final DateTimeFormatter NORM_TIME_FORMATTER;

    /**
     * 时间格式 [HH:mm:ss+HH:MM:ss]
     */
    public static final DateTimeFormatter NORM_OFFSET_TIME_FORMATTER;

    static {
        // yyyy-MM-dd
        NORM_DATE_FORMATTER = DateTimeFormatter.ISO_LOCAL_DATE;
        // HH:mm:ss
        NORM_TIME_FORMATTER = new DateTimeFormatterBuilder()
                .parseCaseInsensitive()
                .appendValue(HOUR_OF_DAY, 2)
                .appendLiteral(':')
                .appendValue(MINUTE_OF_HOUR, 2)
                .optionalStart()
                .appendLiteral(':')
                .appendValue(SECOND_OF_MINUTE, 2)
                .toFormatter()
                .withResolverStyle(ResolverStyle.STRICT);
        // yyyy-MM-dd HH:mm:ss
        NORM_DATETIME_FORMATTER = new DateTimeFormatterBuilder()
                .parseCaseInsensitive()
                .append(NORM_DATE_FORMATTER)
                .appendLiteral(' ')
                .append(NORM_TIME_FORMATTER)
                .toFormatter()
                .withResolverStyle(ResolverStyle.STRICT);
        // yyyy
        NORM_YEAR_FORMATTER = new DateTimeFormatterBuilder()
                .appendValue(YEAR, 4, 10, SignStyle.EXCEEDS_PAD)
                .toFormatter()
                .withResolverStyle(ResolverStyle.STRICT);
        // yyyy-MM
        NORM_YEARMONTH_FORMATTER = new DateTimeFormatterBuilder()
                .append(NORM_YEAR_FORMATTER)
                .appendLiteral('-')
                .appendValue(MONTH_OF_YEAR, 2)
                .toFormatter()
                .withResolverStyle(ResolverStyle.STRICT);
        // MM-dd
        NORM_MONTHDAY_FORMATTER = new DateTimeFormatterBuilder()
                .appendValue(MONTH_OF_YEAR, 2)
                .appendLiteral('-')
                .appendValue(DAY_OF_MONTH, 2)
                .toFormatter()
                .withResolverStyle(ResolverStyle.STRICT);
        // yyyy-MM-dd HH:mm:ss+HH:MM:ss
        NORM_OFFSET_DATETIME_FORMATTER = new DateTimeFormatterBuilder()
                .parseCaseInsensitive()
                .append(NORM_DATETIME_FORMATTER)
                .appendOffsetId()
                .toFormatter()
                .withResolverStyle(ResolverStyle.STRICT);
        // yyyy-MM-dd HH:mm:ss+HH:MM:ss[ZoneRegionId()]
        NORM_ZONED_DATETIME_FORMATTER = new DateTimeFormatterBuilder()
                .append(NORM_OFFSET_DATETIME_FORMATTER)
                .optionalStart()
                .appendLiteral('[')
                .parseCaseSensitive()
                .appendZoneRegionId()
                .appendLiteral(']')
                .toFormatter()
                .withResolverStyle(ResolverStyle.STRICT);
        // HH:mm:ss+HH:MM:ss
        NORM_OFFSET_TIME_FORMATTER = new DateTimeFormatterBuilder()
                .parseCaseInsensitive()
                .append(NORM_TIME_FORMATTER)
                .appendOffsetId()
                .toFormatter()
                .withResolverStyle(ResolverStyle.STRICT);
    }
}
