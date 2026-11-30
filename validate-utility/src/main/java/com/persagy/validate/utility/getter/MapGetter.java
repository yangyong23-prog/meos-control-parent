package com.persagy.validate.utility.getter;

import com.persagy.validate.utility.Condition;
import com.persagy.validate.utility.annotation.jsr.NonNull;
import com.persagy.validate.utility.annotation.jsr.Nullable;
import com.persagy.validate.utility.exception.client.RequestParamException;
import com.persagy.validate.utility.parser.BaseParser;
import com.persagy.validate.utility.parser.MapParser;

import java.util.Map;

/**
 * {@link Map} 值获取
 *
 * @param <V> 键值对中的值类型
 * @author JiYinchuan
 * @since 1.1.0
 */
@SuppressWarnings("rawtypes")
public class MapGetter<V> implements GetterProvider<Map<String, V>> {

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
    public MapGetter(@NonNull final Class<V> valueClass) {
        this.valueClass = valueClass;
    }

    @Override
    @SafeVarargs
    public final Map<String, V> get(@NonNull final Map source, @NonNull final String key,
                                    @Nullable final Condition<Map<String, V>>... conditions) throws RequestParamException {
        BaseParser<Object, Map<String, V>, RequestParamException> parser = new MapParser<>(valueClass);
        Map<String, V> value = parser.parse(source.get(key), DEFAULT_PARSE_EXCEPTION_FUNCTION.apply(key));
        return checkAndGet(key, value, conditions);
    }
}
