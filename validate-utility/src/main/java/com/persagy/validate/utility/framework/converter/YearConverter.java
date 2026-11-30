package com.persagy.validate.utility.framework.converter;

import com.persagy.validate.utility.pattern.DatePattern;
import org.springframework.core.convert.converter.Converter;
import org.springframework.lang.NonNull;

import java.time.Year;

/**
 * {@code Year} 自定义转换器
 *
 * @author JiYinchuan
 * @since 1.5.0
 */
public class YearConverter implements Converter<String, Year> {

    @Override
    public Year convert(@NonNull String source) {
        return Year.parse(source, DatePattern.NORM_YEAR_FORMATTER);
    }
}
