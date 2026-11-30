package com.persagy.validate.utility.getter;

import com.persagy.validate.utility.Condition;
import com.persagy.validate.utility.annotation.jsr.NonNull;
import com.persagy.validate.utility.annotation.jsr.Nullable;
import com.persagy.validate.utility.enumeration.error.client.RequestParamErrorEnum;
import com.persagy.validate.utility.exception.client.RequestParamException;
import com.persagy.validate.utility.validate.ConditionValidator;

import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.function.Function;
import java.util.function.Supplier;

/**
 * {@link Map} 数据获取统一抽象类
 *
 * @param <R> 解析结果对象类型
 * @author JiYinchuan
 * @since 1.1.0
 */
@SuppressWarnings({"rawtypes", "unchecked"})
public interface GetterProvider<R> extends ConditionValidator<R> {

    /**
     * 默认判空异常函数式接口
     */
    Function<String, Supplier<RequestParamException>> DEFAULT_PARSE_EXCEPTION_FUNCTION = key ->
            () -> new RequestParamException(RequestParamErrorEnum.INVALID_INPUT, String.format("[ %s ] 参数解析失败", key));

    /**
     * 获取数据
     *
     * @param source 数据源键值对
     * @param key    数据源的键
     * @return 从数据源中解析的数据值
     * @throws RequestParamException 数据获取失败
     * @since 1.1.0
     */
    default R get(@NonNull final Map source, @NonNull final String key) throws RequestParamException {
        return get(source, key, (Condition<R>) null);
    }

    /**
     * 获取非 {@code null} 数据
     *
     * @param source 数据源键值对
     * @param key    数据源的键
     * @return 从数据源中解析的数据值
     * @throws RequestParamException 数据获取失败
     * @since 1.1.0
     */
    default R getNotNull(@NonNull final Map source, @NonNull final String key) throws RequestParamException {
        return get(source, key, Condition.of(defaultNullErrorUserTip(key), Objects::nonNull));
    }

    /**
     * 获取非空数据
     *
     * <p><b>Note: </b>类似于 {@link String} 或 {@link java.util.List} 等对象需要单独实现非空判断,
     * 普通对象则直接引用 {@link #getNotNull(Map, String)} 即可</p>
     *
     * @param source 数据源键值对
     * @param key    数据源的键
     * @return 从数据源中解析的数据值
     * @throws RequestParamException 数据获取失败
     * @since 1.1.0
     */
    default R getNotEmpty(@NonNull final Map source, @NonNull final String key) throws RequestParamException {
        return getNotNull(source, key);
    }

    /**
     * 获取带条件的数据
     *
     * @param source     数据源键值对
     * @param key        数据源的键
     * @param conditions 检查条件, 判定失败时抛出异常
     * @return 从数据源中根据条件解析的数据值
     * @throws RequestParamException 请求参数异常
     * @since 1.1.0
     */
    R get(@NonNull final Map source, @NonNull final String key,
          @Nullable final Condition<R>... conditions) throws RequestParamException;

    /**
     * 获取带条件的非 {@code null} 数据
     *
     * @param source     数据源键值对
     * @param key        数据源的键
     * @param conditions 检查条件, 判定失败时抛出异常
     * @return 从数据源中根据条件解析的数据值
     * @throws RequestParamException 请求参数异常
     * @since 1.1.0
     */
    default R getNotNull(@NonNull final Map source, @NonNull final String key,
                         @Nullable final Condition<R>... conditions) throws RequestParamException {
        return checkAndGet(key, getNotNull(source, key), conditions);
    }

    /**
     * 获取带条件的非空数据
     *
     * @param source     数据源键值对
     * @param key        数据源的键
     * @param conditions 检查条件, 判定失败时抛出异常
     * @return 从数据源中根据条件解析的数据值
     * @throws RequestParamException 请求参数异常
     * @since 1.1.0
     */
    default R getNotEmpty(@NonNull final Map source, @NonNull final String key,
                          @Nullable final Condition<R>... conditions) throws RequestParamException {
        return checkAndGet(key, getNotEmpty(source, key), conditions);
    }

    /**
     * 获取 {@link Optional} 封装后的数据
     *
     * @param source 数据源键值对
     * @param key    数据源的键
     * @return 从数据源中解析的数据值
     * @throws RequestParamException 数据获取失败
     * @since 1.1.0
     */
    default Optional<R> getOpt(@NonNull final Map source, @NonNull final String key) throws RequestParamException {
        return Optional.ofNullable(get(source, key, (Condition<R>) null));
    }

    /**
     * 获取 {@link Optional} 封装后的数据
     *
     * @param source     数据源键值对
     * @param key        数据源的键
     * @param conditions 检查条件, 判定失败时抛出异常
     * @return 从数据源中解析的数据值
     * @throws RequestParamException 数据获取失败
     * @since 1.1.0
     */
    default Optional<R> getOpt(@NonNull final Map source, @NonNull final String key,
                               @Nullable final Condition<R>... conditions) throws RequestParamException {
        return Optional.ofNullable(get(source, key, conditions));
    }
}
