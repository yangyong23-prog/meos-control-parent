package com.persagy.validate.utility.getter;

import com.persagy.validate.utility.Condition;
import com.persagy.validate.utility.annotation.jsr.NonNull;
import com.persagy.validate.utility.annotation.jsr.Nullable;
import com.persagy.validate.utility.exception.client.RequestParamException;
import com.persagy.validate.utility.parser.BaseParser;
import com.persagy.validate.utility.parser.IntegerParser;

import java.util.Map;

/**
 * {@link Integer} 值获取
 *
 * @author JiYinchuan
 * @since 1.1.0
 */
@SuppressWarnings("rawtypes")
public class IntegerGetter implements GetterProvider<Integer> {

    @Override
    @SafeVarargs
    public final Integer get(@NonNull final Map source, @NonNull final String key,
                             @Nullable final Condition<Integer>... conditions) throws RequestParamException {
        BaseParser<Object, Integer, RequestParamException> parser = new IntegerParser<>();
        Integer value = parser.parse(source.get(key), DEFAULT_PARSE_EXCEPTION_FUNCTION.apply(key));
        return checkAndGet(key, value, conditions);
    }
}
