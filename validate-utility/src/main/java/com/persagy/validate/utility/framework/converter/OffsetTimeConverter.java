package com.persagy.validate.utility.framework.converter;

import com.persagy.validate.utility.pattern.DatePattern;
import org.springframework.core.convert.converter.Converter;
import org.springframework.lang.NonNull;

import java.time.OffsetTime;

/**
 * {@code OffsetTime} 自定义转换器
 *
 * @author JiYinchuan
 * @since 1.5.0
 */
public class OffsetTimeConverter implements Converter<String, OffsetTime> {

    @Override
    public OffsetTime convert(@NonNull String source) {
        return OffsetTime.parse(source, DatePattern.NORM_OFFSET_TIME_FORMATTER);
    }
}
