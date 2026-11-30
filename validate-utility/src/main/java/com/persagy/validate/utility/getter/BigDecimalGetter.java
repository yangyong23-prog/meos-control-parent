package com.persagy.validate.utility.getter;

import com.persagy.validate.utility.Condition;
import com.persagy.validate.utility.annotation.jsr.NonNull;
import com.persagy.validate.utility.annotation.jsr.Nullable;
import com.persagy.validate.utility.exception.client.RequestParamException;
import com.persagy.validate.utility.parser.BaseParser;
import com.persagy.validate.utility.parser.BigDecimalParser;

import java.math.BigDecimal;
import java.util.Map;

/**
 * {@link BigDecimal} 值获取
 *
 * @author JiYinchuan
 * @since 1.1.0
 */
@SuppressWarnings("rawtypes")
public class BigDecimalGetter implements GetterProvider<BigDecimal> {

    @Override
    @SafeVarargs
    public final BigDecimal get(@NonNull final Map source, @NonNull final String key,
                                @Nullable final Condition<BigDecimal>... conditions) throws RequestParamException {
        BaseParser<Object, BigDecimal, RequestParamException> parser = new BigDecimalParser<>();
        BigDecimal value = parser.parse(source.get(key), DEFAULT_PARSE_EXCEPTION_FUNCTION.apply(key));
        return checkAndGet(key, value, conditions);
    }
}
