package com.persagy.validate.utility.parser;

import com.persagy.validate.utility.annotation.jsr.NonNull;
import com.persagy.validate.utility.annotation.jsr.Nullable;
import com.persagy.validate.utility.exception.client.RequestParamException;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.function.Supplier;

/**
 * {@link Map} 解析实现
 *
 * @param <V>  键值对中的值类型
 * @param <CE> 解析失败时抛出的的异常类型
 * @author JiYinchuan
 * @since 1.1.0
 */
public class MapParser<V, CE extends RequestParamException> implements BaseParser<Object, Map<String, V>, CE> {

    /**
     * 键值对中的值类
     */
    private final Class<V> valueClass;

    /**
     * 构造器
     *
     * @param valueClass 键值对中的值类
     * @since 1.1.0
     */
    public MapParser(@NonNull final Class<V> valueClass) {
        this.valueClass = valueClass;
    }

    @Override
    @NonNull
    @SuppressWarnings("unchecked")
    public Map<String, V> parse(@Nullable final Object source, @NonNull final Supplier<CE> exceptionSupplier) throws CE {
        Map<String, V> value;
        if (Objects.nonNull(source)) {
            try {
                Map<String, Object> tempMap = (Map<String, Object>) source;
                value = new HashMap<>(tempMap.size());
                for (Map.Entry<String, Object> next : tempMap.entrySet()) {
                    value.put(next.getKey(), valueClass.cast(next.getValue()));
                }
            } catch (Exception e) {
                throw exceptionSupplier.get();
            }
        } else {
            value = new HashMap<>(16);
        }
        return value;
    }
}
