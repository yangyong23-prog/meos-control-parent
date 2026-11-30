package com.persagy.validate.utility.framework.converter;

import com.persagy.validate.utility.pattern.DatePattern;
import org.springframework.core.convert.converter.Converter;
import org.springframework.lang.NonNull;

import java.time.LocalDateTime;

/**
 * {@code LocalDateTime} 自定义转换器
 *
 * @author JiYinchuan
 * @since 1.5.0
 */
public class LocalDateTimeConverter implements Converter<String, LocalDateTime> {

    @Override
    public LocalDateTime convert(@NonNull String source) {
        return LocalDateTime.parse(source, DatePattern.NORM_DATETIME_FORMATTER);
    }
}
