package com.persagy.validate.utility.framework.converter;

import org.jspecify.annotations.NonNull;
import com.persagy.validate.utility.pattern.DatePattern;
import org.apache.commons.lang3.math.NumberUtils;
import org.springframework.core.convert.converter.Converter;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * {@code Date} 自定义转换器
 *
 * @author JiYinchuan
 * @since 1.5.0
 */
public class DateConverter implements Converter<String, Date> {

    @Override
    public Date convert(@NonNull String s) {
        try {
            return new SimpleDateFormat(DatePattern.NORM_DATETIME_PATTERN).parse(s);
        } catch (ParseException e) {
            if (NumberUtils.isParsable(s)) {
                return new Date((Long.parseLong(s)));
            }
            throw new RuntimeException(e);
        }
    }
}
