package com.persagy.validate.utility.framework.converter;

import com.persagy.validate.utility.pattern.DatePattern;
import org.springframework.core.convert.converter.Converter;
import org.springframework.lang.NonNull;

import java.time.MonthDay;

/**
 * {@code MonthDay} 自定义转换器
 *
 * @author JiYinchuan
 * @since 1.5.0
 */
public class MonthDayConverter implements Converter<String, MonthDay> {

    @Override
    public MonthDay convert(@NonNull String source) {
        return MonthDay.parse(source, DatePattern.NORM_MONTHDAY_FORMATTER);
    }
}
