package com.persagy.validate.utility.getter;

import com.persagy.validate.utility.Condition;
import com.persagy.validate.utility.annotation.jsr.NonNull;
import com.persagy.validate.utility.annotation.jsr.Nullable;
import com.persagy.validate.utility.enumeration.base.BaseEnum;
import com.persagy.validate.utility.exception.client.RequestParamException;
import com.persagy.validate.utility.parser.BaseEnumParser;
import com.persagy.validate.utility.parser.BaseParser;

import java.util.Map;

/**
 * {@link BaseEnum} 值获取
 *
 * @param <T> {@link BaseEnum} 中的值类型
 * @param <R> {@link BaseEnum} 枚举实现类型
 * @author JiYinchuan
 * @since 1.1.0
 */
@SuppressWarnings("rawtypes")
public class BaseEnumGetter<T, R extends BaseEnum<T>> implements GetterProvider<R> {

    /**
     * 枚举类
     */
    private final Class<R> enumClass;

    /**
     * 构造器
     *
     * @param enumClass 枚举类
     * @since 1.1.0
     */
    public BaseEnumGetter(@NonNull final Class<R> enumClass) {
        this.enumClass = enumClass;
    }

    @Override
    @SafeVarargs
    @SuppressWarnings("unchecked")
    public final R get(@NonNull final Map source, @NonNull final String key,
                       @Nullable final Condition<R>... conditions) throws RequestParamException {
        BaseParser<T, R, RequestParamException> parser = new BaseEnumParser<>(enumClass);
        R value = parser.parse((T) source.get(key), DEFAULT_PARSE_EXCEPTION_FUNCTION.apply(key));
        return checkAndGet(key, value, conditions);
    }
}
