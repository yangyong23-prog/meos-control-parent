package com.persagy.validate.utility.framework.converter;

import com.persagy.validate.utility.pattern.DatePattern;
import org.springframework.core.convert.converter.Converter;
import org.springframework.lang.NonNull;

import java.time.ZonedDateTime;

/**
 * {@code ZonedDateTime} 自定义转换器
 *
 * @author JiYinchuan
 * @since 1.5.0
 */
public class ZonedDateTimeConverter implements Converter<String, ZonedDateTime> {

    @Override
    public ZonedDateTime convert(@NonNull String source) {
        return ZonedDateTime.parse(source, DatePattern.NORM_ZONED_DATETIME_FORMATTER);
    }
}
