package com.persagy.validate.utility.getter;

import com.persagy.validate.utility.Condition;
import com.persagy.validate.utility.annotation.jsr.NonNull;
import com.persagy.validate.utility.annotation.jsr.Nullable;
import com.persagy.validate.utility.exception.client.RequestParamException;
import com.persagy.validate.utility.parser.BaseParser;
import com.persagy.validate.utility.parser.LocalDateTimeParser;

import java.time.LocalDateTime;
import java.util.Map;

/**
 * {@link LocalDateTime} 值获取
 *
 * @author JiYinchuan
 * @since 1.1.0
 */
@SuppressWarnings("rawtypes")
public class LocalDateTimeGetter implements GetterProvider<LocalDateTime> {

    /**
     * 时间格式
     */
    private final String pattern;

    /**
     * 构造器
     *
     * @param pattern 时间格式
     * @since 1.1.0
     */
    public LocalDateTimeGetter(@NonNull final String pattern) {
        this.pattern = pattern;
    }

    @Override
    @SafeVarargs
    public final LocalDateTime get(@NonNull final Map source, @NonNull final String key,
                                   @Nullable final Condition<LocalDateTime>... conditions) throws RequestParamException {
        BaseParser<Object, LocalDateTime, RequestParamException> parser = new LocalDateTimeParser<>(pattern);
        LocalDateTime value = parser.parse(source.get(key), DEFAULT_PARSE_EXCEPTION_FUNCTION.apply(key));
        return checkAndGet(key, value, conditions);
    }
}
