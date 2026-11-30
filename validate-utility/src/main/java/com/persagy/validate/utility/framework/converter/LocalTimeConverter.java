package com.persagy.validate.utility.framework.converter;

import com.persagy.validate.utility.pattern.DatePattern;
import org.springframework.core.convert.converter.Converter;
import org.springframework.lang.NonNull;

import java.time.LocalTime;

/**
 * {@code LocalTime} 自定义转换器
 *
 * @author JiYinchuan
 * @since 1.5.0
 */
public class LocalTimeConverter implements Converter<String, LocalTime> {

    @Override
    public LocalTime convert(@NonNull String source) {
        return LocalTime.parse(source, DatePattern.NORM_TIME_FORMATTER);
    }
}
