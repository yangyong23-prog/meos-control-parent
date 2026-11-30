package com.persagy.validate.utility.getter;

import com.persagy.validate.utility.Condition;
import com.persagy.validate.utility.annotation.jsr.NonNull;
import com.persagy.validate.utility.annotation.jsr.Nullable;
import com.persagy.validate.utility.exception.client.RequestParamException;
import com.persagy.validate.utility.parser.BaseParser;
import com.persagy.validate.utility.parser.ObjectParser;

import java.util.Map;

/**
 * {@link Object} 值获取
 *
 * @param <R> 解析的对象类型
 * @author JiYinchuan
 * @since 1.1.0
 */
@SuppressWarnings("rawtypes")
public class ObjectGetter<R> implements GetterProvider<R> {

    /**
     * 对象类
     */
    private final Class<R> objectClass;

    /**
     * 构造器
     *
     * @param objectClass 对象类
     * @since 1.1.0
     */
    public ObjectGetter(@NonNull final Class<R> objectClass) {
        this.objectClass = objectClass;
    }

    @Override
    @SafeVarargs
    public final R get(@NonNull final Map source, @NonNull final String key,
                       @Nullable final Condition<R>... conditions) throws RequestParamException {
        BaseParser<Object, R, RequestParamException> parser = new ObjectParser<>(objectClass);
        R value = parser.parse(source.get(key), DEFAULT_PARSE_EXCEPTION_FUNCTION.apply(key));
        return checkAndGet(key, value, conditions);
    }
}
