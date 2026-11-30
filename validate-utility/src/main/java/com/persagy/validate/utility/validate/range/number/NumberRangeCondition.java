package com.persagy.validate.utility.validate.range.number;

import com.persagy.validate.utility.annotation.jsr.NonNull;
import com.persagy.validate.utility.annotation.jsr.Nullable;
import com.persagy.validate.utility.exception.client.RequestParamException;

import java.util.Objects;
import java.util.function.Consumer;

/**
 * 数值范围条件类
 *
 * @author JiYinchuan
 * @since 1.2.0
 */
public class NumberRangeCondition<T extends Number> {

    /**
     * 允许的最小值, 开区间
     */
    private T min;

    /**
     * 允许的最大值, 开区间
     */
    private T max;

    /**
     * 构造器
     *
     * @since 1.2.0
     */
    protected NumberRangeCondition() {
    }

    /**
     * 构造器
     *
     * @param min 允许的最小值, 可以为空
     * @param max 允许的最大值, 可以为空
     * @since 1.2.0
     */
    protected NumberRangeCondition(@Nullable T min, @Nullable T max) {
        this.min = min;
        this.max = max;
    }

    /**
     * 获取当前类的实例
     *
     * @return 当前类的实例
     * @since 1.2.0
     */
    protected NumberRangeCondition<T> create() {
        return new NumberRangeCondition<>(this.min, this.max);
    }

    /**
     * 设置允许的最小值
     *
     * <p>设置的值为开区间
     *
     * @param min 允许的最小值
     * @return 当前实例
     * @since 1.2.0
     */
    protected NumberRangeCondition<T> min(T min) {
        this.min = min;
        return this;
    }

    /**
     * 设置允许的最大值
     *
     * <p>设置的值为开区间
     *
     * @param max 允许的最大值
     * @return 当前实例
     * @since 1.2.0
     */
    protected NumberRangeCondition<T> max(T max) {
        this.max = max;
        return this;
    }

    /**
     * 获取允许的最小值
     *
     * @return 允许的最小值
     * @since 1.2.0
     */
    protected T getMin() {
        return min;
    }

    /**
     * 获取允许的最大值
     *
     * @return 允许的最大值
     * @since 1.2.0
     */
    protected T getMax() {
        return max;
    }

    /**
     * 检查参数并执行
     *
     * @param condition 检查的参数
     * @param consumer  执行的函数式接口
     * @param <T>       数值类型
     * @throws RequestParamException 检查异常
     * @since 1.2.0
     */
    protected static <T extends Number> void checkAndExecute(@NonNull final NumberRangeCondition<T> condition,
                                                             @NonNull final Consumer<NumberRangeCondition<T>> consumer)
            throws RequestParamException {
        if (Objects.isNull(condition.getMin()) && Objects.isNull(condition.getMax())) {
            throw new AssertionError("NumberRangeCondition parameter is empty, please set the condition first.");
        }
        consumer.accept(condition);
    }
}
