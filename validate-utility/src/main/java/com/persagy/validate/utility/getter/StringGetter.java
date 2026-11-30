package com.persagy.validate.utility.getter;

import com.persagy.validate.utility.Condition;
import com.persagy.validate.utility.annotation.jsr.NonNull;
import com.persagy.validate.utility.annotation.jsr.Nullable;
import com.persagy.validate.utility.exception.client.RequestParamException;
import com.persagy.validate.utility.parser.BaseParser;
import com.persagy.validate.utility.parser.StringParser;
import com.persagy.validate.utility.util.StringUtils;

import java.util.Map;

/**
 * {@link String} 值获取
 *
 * @author JiYinchuan
 * @since 1.1.0
 */
@SuppressWarnings("rawtypes")
public class StringGetter implements GetterProvider<String> {

    /**
     * 是否清空前后空字符, 默认为 [true]
     */
    private final boolean isTrim;

    /**
     * 构造器
     *
     * @since 1.1.0
     */
    public StringGetter() {
        this.isTrim = true;
    }

    /**
     * 构造器
     *
     * @param isTrim 是否清空前后空字符
     * @since 1.1.0
     */
    public StringGetter(boolean isTrim) {
        this.isTrim = isTrim;
    }

    @Override
    public String getNotEmpty(@NonNull final Map source, @NonNull final String key) throws RequestParamException {
        return get(source, key, Condition.of(defaultNullErrorUserTip(key), StringUtils::isNotBlank));
    }

    @Override
    @SafeVarargs
    public final String get(@NonNull final Map source, @NonNull final String key,
                            @Nullable final Condition<String>... conditions) throws RequestParamException {
        BaseParser<Object, String, RequestParamException> parser = new StringParser<>(this.isTrim);
        String value = parser.parse(source.get(key), DEFAULT_PARSE_EXCEPTION_FUNCTION.apply(key));
        return checkAndGet(key, value, conditions);
    }
}
