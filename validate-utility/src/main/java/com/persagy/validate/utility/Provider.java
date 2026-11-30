package com.persagy.validate.utility;

import com.persagy.validate.utility.annotation.jsr.NonNull;
import com.persagy.validate.utility.annotation.jsr.Nullable;
import com.persagy.validate.utility.exception.client.RequestParamException;
import com.persagy.validate.utility.getter.GetterProvider;
import com.persagy.validate.utility.validate.HibernateValidator;

import java.util.Objects;
import java.util.Optional;

/**
 * 数据获取提供类
 *
 * @param <R> 解析结果对象类型
 * @author JiYinchuan
 * @since 1.1.0
 */
public class Provider<R> implements HibernateValidator {

    /**
     * 数据源
     */
    private final DataSource dataSource;

    /**
     * Getter提供者
     */
    private final GetterProvider<R> provider;

    /**
     * 是否进行 HibernateValidate 校验
     */
    private boolean isValidate = false;

    /**
     * 使用到的分组
     */
    private Class<?>[] groups;

    /**
     * 构造器
     *
     * @param dataSource 数据源
     * @param provider   Getter提供者
     * @since 1.1.0
     */
    protected Provider(@NonNull final DataSource dataSource,
                       @NonNull final GetterProvider<R> provider) {
        this.dataSource = dataSource;
        this.provider = provider;
    }

    /**
     * 开启 Validate 验证
     *
     * <p><b>Tip: </b>当前方法放到获取数据方法前面时会在获取数据后进行校验, 放到获取数据方法后面时会立即进行校验</p>
     *
     * @param groups 使用到的分组
     * @return 当前实例
     * @since 1.1.0
     */
    public Provider<R> validate(@Nullable Class<?>... groups) {
        this.isValidate = true;
        this.groups = groups;
        return this;
    }

    /**
     * 获取数据
     *
     * @return 从数据源中解析的数据值
     * @throws RequestParamException 数据获取失败
     * @since 1.1.0
     */
    public R get() throws RequestParamException {
        return conditionValidate(provider.get(dataSource.getSource(), dataSource.getKey()));
    }

    /**
     * 获取非 {@code null} 数据
     *
     * @return 从数据源中解析的数据值
     * @throws RequestParamException 数据获取失败
     * @since 1.1.0
     */
    public R getNotNull() throws RequestParamException {
        return conditionValidate(provider.getNotNull(dataSource.getSource(), dataSource.getKey()));
    }

    /**
     * 获取非空数据
     *
     * <p><b>Note: </b>类似于 {@link String} 或 {@link java.util.List} 等对象需要单独实现非空判断,
     * 普通对象则直接引用 {@link #getNotNull()} 即可</p>
     *
     * @return 从数据源中解析的数据值
     * @throws RequestParamException 数据获取失败
     * @since 1.1.0
     */
    public R getNotEmpty() throws RequestParamException {
        return conditionValidate(provider.getNotEmpty(dataSource.getSource(), dataSource.getKey()));
    }

    /**
     * 获取带条件的数据
     *
     * @param conditions 检查条件, 判定失败时抛出异常
     * @return 从数据源中根据条件解析的数据值
     * @throws RequestParamException 请求参数异常
     * @since 1.1.0
     */
    @SafeVarargs
    public final R get(@Nullable final Condition<R>... conditions) throws RequestParamException {
        return conditionValidate(provider.get(dataSource.getSource(), dataSource.getKey(), conditions));
    }

    /**
     * 获取带条件的非 {@code null} 数据
     *
     * @param conditions 检查条件, 判定失败时抛出异常
     * @return 从数据源中根据条件解析的数据值
     * @throws RequestParamException 请求参数异常
     * @since 1.1.0
     */
    @SafeVarargs
    public final R getNotNull(@Nullable final Condition<R>... conditions) throws RequestParamException {
        return conditionValidate(provider.getNotNull(dataSource.getSource(), dataSource.getKey(), conditions));
    }

    /**
     * 获取带条件的非空数据
     *
     * @param conditions 检查条件, 判定失败时抛出异常
     * @return 从数据源中根据条件解析的数据值
     * @throws RequestParamException 请求参数异常
     * @since 1.1.0
     */
    @SafeVarargs
    public final R getNotEmpty(@Nullable final Condition<R>... conditions) throws RequestParamException {
        return conditionValidate(provider.getNotEmpty(dataSource.getSource(), dataSource.getKey(), conditions));
    }

    /**
     * 获取 {@link Optional} 封装后的数据
     *
     * @return 从数据源中解析的数据值
     * @throws RequestParamException 数据获取失败
     * @since 1.1.0
     */
    public Optional<R> getOpt() throws RequestParamException {
        return Optional.ofNullable(conditionValidate(provider.get(dataSource.getSource(), dataSource.getKey())));
    }

    /**
     * 获取 {@link Optional} 封装后的数据
     *
     * @param conditions 检查条件, 判定失败时抛出异常
     * @return 从数据源中解析的数据值
     * @throws RequestParamException 数据获取失败
     * @since 1.1.0
     */
    @SafeVarargs
    public final Optional<R> getOpt(@Nullable final Condition<R>... conditions) throws RequestParamException {
        return Optional.ofNullable(conditionValidate(provider.get(dataSource.getSource(), dataSource.getKey(), conditions)));
    }

    /**
     * 根据条件使用 HibernateValidate 验证数据
     *
     * @param value 需要验证的值
     * @return 验证后的值
     * @since 1.1.0
     */
    private R conditionValidate(R value) {
        return this.isValidate && Objects.nonNull(value) ? validate(value, this.groups) : value;
    }
}
