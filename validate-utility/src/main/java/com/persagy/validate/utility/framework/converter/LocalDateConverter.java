package com.persagy.validate.utility.framework.converter;

import com.persagy.validate.utility.pattern.DatePattern;
import org.springframework.core.convert.converter.Converter;
import org.springframework.lang.NonNull;

import java.time.LocalDate;

/**
 * {@code LocalDate} 自定义转换器
 *
 * @author JiYinchuan
 * @since 1.5.0
 */
public class LocalDateConverter implements Converter<String, LocalDate> {

    @Override
    public LocalDate convert(@NonNull String source) {
        return LocalDate.parse(source, DatePattern.NORM_DATE_FORMATTER);
    }
}
