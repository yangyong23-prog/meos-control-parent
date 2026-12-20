package com.persagy.validate.utility.framework.converter;

import com.persagy.validate.utility.pattern.DatePattern;
import org.springframework.core.convert.converter.Converter;
import org.jspecify.annotations.NonNull;

import java.time.YearMonth;

/**
 * {@code YearMonth} 自定义转换器
 *
 * @author JiYinchuan
 * @since 1.5.0
 */
public class YearMonthConverter implements Converter<String, YearMonth> {

    @Override
    public YearMonth convert(@NonNull String source) {
        return YearMonth.parse(source, DatePattern.NORM_YEARMONTH_FORMATTER);
    }
}
