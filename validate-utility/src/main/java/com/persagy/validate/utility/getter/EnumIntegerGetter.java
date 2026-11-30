package com.persagy.validate.utility.getter;

import com.persagy.validate.utility.Condition;
import com.persagy.validate.utility.annotation.jsr.NonNull;
import com.persagy.validate.utility.annotation.jsr.Nullable;
import com.persagy.validate.utility.exception.client.RequestParamException;
import com.persagy.validate.utility.parser.BaseParser;
import com.persagy.validate.utility.parser.EnumIntegerParser;

import java.util.Map;
import java.util.function.Function;

/**
 * {@link Integer} 类型的 {@link Enum} 值获取
 *
 * @param <E> 解析结果对象类型
 * @author JiYinchuan
 * @since 1.1.0
 */
@SuppressWarnings("rawtypes")
public class EnumIntegerGetter<E extends Enum<E>> implements GetterProvider<E> {

    /**
     * 解析方法
     */
    private final Function<Integer, E> parseFunction;

    /**
     * 构造器
     *
     * @param parseFunction 解析方法
     * @since 1.1.0
     */
    public EnumIntegerGetter(@NonNull final Function<Integer, E> parseFunction) {
        this.parseFunction = parseFunction;
    }

    @Override
    @SafeVarargs
    public final E get(@NonNull final Map source, @NonNull final String key,
                       @Nullable final Condition<E>... conditions) throws RequestParamException {
        BaseParser<Object, E, RequestParamException> parser = new EnumIntegerParser<>(parseFunction);
        E value = parser.parse(source.get(key), DEFAULT_PARSE_EXCEPTION_FUNCTION.apply(key));
        return checkAndGet(key, value, conditions);
    }
}
