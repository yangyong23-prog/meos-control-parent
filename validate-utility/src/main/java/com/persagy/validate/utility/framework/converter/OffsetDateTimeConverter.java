package com.persagy.validate.utility.framework.converter;

import com.persagy.validate.utility.pattern.DatePattern;
import org.springframework.core.convert.converter.Converter;
import org.springframework.lang.NonNull;

import java.time.OffsetDateTime;

/**
 * {@code OffsetDateTime} 自定义转换器
 *
 * @author JiYinchuan
 * @since 1.5.0
 */
public class OffsetDateTimeConverter implements Converter<String, OffsetDateTime> {

    @Override
    public OffsetDateTime convert(@NonNull String source) {
        return OffsetDateTime.parse(source, DatePattern.NORM_OFFSET_DATETIME_FORMATTER);
    }
}
