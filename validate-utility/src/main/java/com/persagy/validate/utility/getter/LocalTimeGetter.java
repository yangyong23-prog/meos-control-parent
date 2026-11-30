package com.persagy.validate.utility.getter;

import com.persagy.validate.utility.Condition;
import com.persagy.validate.utility.annotation.jsr.NonNull;
import com.persagy.validate.utility.annotation.jsr.Nullable;
import com.persagy.validate.utility.exception.client.RequestParamException;
import com.persagy.validate.utility.parser.BaseParser;
import com.persagy.validate.utility.parser.LocalTimeParser;

import java.time.LocalTime;
import java.util.Map;

/**
 * {@link LocalTime} 值获取
 *
 * @author JiYinchuan
 * @since 1.1.0
 */
@SuppressWarnings("rawtypes")
public class LocalTimeGetter implements GetterProvider<LocalTime> {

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
    public LocalTimeGetter(@NonNull final String pattern) {
        this.pattern = pattern;
    }

    @Override
    @SafeVarargs
    public final LocalTime get(@NonNull final Map source, @NonNull final String key,
                               @Nullable final Condition<LocalTime>... conditions) throws RequestParamException {
        BaseParser<Object, LocalTime, RequestParamException> parser = new LocalTimeParser<>(pattern);
        LocalTime value = parser.parse(source.get(key), DEFAULT_PARSE_EXCEPTION_FUNCTION.apply(key));
        return checkAndGet(key, value, conditions);
    }
}
