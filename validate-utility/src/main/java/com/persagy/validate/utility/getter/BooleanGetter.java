package com.persagy.validate.utility.getter;

import com.persagy.validate.utility.Condition;
import com.persagy.validate.utility.annotation.jsr.NonNull;
import com.persagy.validate.utility.annotation.jsr.Nullable;
import com.persagy.validate.utility.exception.client.RequestParamException;
import com.persagy.validate.utility.parser.BaseParser;
import com.persagy.validate.utility.parser.BooleanParser;

import java.util.Map;

/**
 * {@link Boolean} 值获取
 *
 * @author JiYinchuan
 * @since 1.1.0
 */
@SuppressWarnings("rawtypes")
public class BooleanGetter implements GetterProvider<Boolean> {

    @Override
    @SafeVarargs
    public final Boolean get(@NonNull final Map source, @NonNull final String key,
                             @Nullable final Condition<Boolean>... conditions) throws RequestParamException {
        BaseParser<Object, Boolean, RequestParamException> parser = new BooleanParser<>();
        Boolean value = parser.parse(source.get(key), DEFAULT_PARSE_EXCEPTION_FUNCTION.apply(key));
        return checkAndGet(key, value, conditions);
    }
}
