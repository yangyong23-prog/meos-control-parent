package com.persagy.validate.utility.getter;

import com.persagy.validate.utility.Condition;
import com.persagy.validate.utility.annotation.jsr.NonNull;
import com.persagy.validate.utility.annotation.jsr.Nullable;
import com.persagy.validate.utility.exception.client.RequestParamException;
import com.persagy.validate.utility.parser.BaseParser;
import com.persagy.validate.utility.parser.LongParser;

import java.util.Map;

/**
 * {@link Long} 值获取
 *
 * @author JiYinchuan
 * @since 1.1.0
 */
@SuppressWarnings("rawtypes")
public class LongGetter implements GetterProvider<Long> {

    @Override
    @SafeVarargs
    public final Long get(@NonNull final Map source, @NonNull final String key,
                          @Nullable final Condition<Long>... conditions) throws RequestParamException {
        BaseParser<Object, Long, RequestParamException> parser = new LongParser<>();
        Long value = parser.parse(source.get(key), DEFAULT_PARSE_EXCEPTION_FUNCTION.apply(key));
        return checkAndGet(key, value, conditions);
    }
}
