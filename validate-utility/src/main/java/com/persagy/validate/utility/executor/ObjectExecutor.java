package com.persagy.validate.utility.executor;

import com.persagy.validate.utility.util.BooleanUtils;
import com.persagy.validate.utility.util.CollectionUtils;
import com.persagy.validate.utility.util.MapUtils;
import com.persagy.validate.utility.util.StringUtils;
import org.springframework.lang.NonNull;
import org.springframework.lang.Nullable;

import java.util.Collection;
import java.util.Map;
import java.util.Objects;
import java.util.function.Supplier;

/**
 * 对象执行器
 *
 * @author JiYinchuan
 * @since 1.3.0
 */
public class ObjectExecutor {

    /**
     * 执行器
     *
     * @param condition 执行条件
     * @param callback  执行回调
     * @since 1.3.0
     */
    public static void execute(@Nullable Boolean condition, @NonNull SimpleConsumer callback) {
        baseExecute(BooleanUtils.isTrue(condition), callback, null);
    }

    /**
     * 执行器
     *
     * @param condition 执行条件
     * @param callback  执行回调
     * @since 1.3.0
     */
    public static void execute(@Nullable Supplier<Boolean> condition, @NonNull SimpleConsumer callback) {
        baseExecute(Objects.nonNull(condition) && BooleanUtils.isTrue(condition.get()), callback, null);
    }

    /**
     * 执行器
     *
     * @param condition    执行条件
     * @param callback     执行回调
     * @param failCallback 失败回调
     * @since 1.3.0
     */
    public static void execute(@Nullable Boolean condition, @NonNull SimpleConsumer callback,
                               @NonNull SimpleConsumer failCallback) {
        baseExecute(BooleanUtils.isTrue(condition), callback, failCallback);
    }

    /**
     * 执行器
     *
     * @param condition    执行条件
     * @param callback     执行回调
     * @param failCallback 失败回调
     * @since 1.3.0
     */
    public static void execute(@Nullable Supplier<Boolean> condition, @NonNull SimpleConsumer callback,
                               @NonNull SimpleConsumer failCallback) {
        baseExecute(Objects.nonNull(condition) && BooleanUtils.isTrue(condition.get()), callback, failCallback);
    }

    /**
     * 执行器
     *
     * @param condition {@code null} 时执行
     * @param callback  执行回调
     * @since 1.3.0
     */
    public static void nullExecute(@Nullable Object condition, @NonNull SimpleConsumer callback) {
        baseExecute(Objects.isNull(condition), callback, null);
    }

    /**
     * 执行器
     *
     * @param condition    {@code null} 时执行
     * @param callback     执行回调
     * @param failCallback 失败回调
     * @since 1.3.0
     */
    public static void nullExecute(@Nullable Object condition, @NonNull SimpleConsumer callback,
                                   @NonNull SimpleConsumer failCallback) {
        baseExecute(Objects.isNull(condition), callback, failCallback);
    }

    /**
     * 执行器
     *
     * @param condition 非 {@code null} 时执行
     * @param callback  执行回调
     * @since 1.3.0
     */
    public static void notNullExecute(@Nullable Object condition, @NonNull SimpleConsumer callback) {
        baseExecute(Objects.nonNull(condition), callback, null);
    }

    /**
     * 执行器
     *
     * @param condition    非 {@code null} 时执行
     * @param callback     执行回调
     * @param failCallback 失败回调
     * @since 1.3.0
     */
    public static void notNullExecute(@Nullable Object condition, @NonNull SimpleConsumer callback,
                                      @NonNull SimpleConsumer failCallback) {
        baseExecute(Objects.nonNull(condition), callback, failCallback);
    }

    /**
     * 执行器
     *
     * @param condition {@code null} 且非空时执行
     * @param callback  执行回调
     * @since 1.3.0
     */
    public static void blankExecute(@Nullable String condition, @NonNull SimpleConsumer callback) {
        baseExecute(StringUtils.isBlank(condition), callback, null);
    }

    /**
     * 执行器
     *
     * @param condition    {@code null} 且非空时执行
     * @param callback     执行回调
     * @param failCallback 失败回调
     * @since 1.3.0
     */
    public static void blankExecute(@Nullable String condition, @NonNull SimpleConsumer callback,
                                    @NonNull SimpleConsumer failCallback) {
        baseExecute(StringUtils.isBlank(condition), callback, failCallback);
    }

    /**
     * 执行器
     *
     * @param condition 非 {@code null} 且非空时执行
     * @param callback  执行回调
     * @since 1.3.0
     */
    public static void notBlankExecute(@Nullable String condition, @NonNull SimpleConsumer callback) {
        baseExecute(StringUtils.isNotBlank(condition), callback, null);
    }

    /**
     * 执行器
     *
     * @param condition    非 {@code null} 且非空时执行
     * @param callback     执行回调
     * @param failCallback 失败回调
     * @since 1.3.0
     */
    public static void notBlankExecute(@Nullable String condition, @NonNull SimpleConsumer callback,
                                       @NonNull SimpleConsumer failCallback) {
        baseExecute(StringUtils.isNotBlank(condition), callback, failCallback);
    }

    /**
     * 执行器
     *
     * @param condition 非 {@code null} 且非空时执行
     * @param callback  执行回调
     * @since 1.3.0
     */
    public static void emptyExecute(@Nullable Collection<?> condition, @NonNull SimpleConsumer callback) {
        baseExecute(CollectionUtils.isEmpty(condition), callback, null);
    }

    /**
     * 执行器
     *
     * @param condition    非 {@code null} 且非空时执行
     * @param callback     执行回调
     * @param failCallback 失败回调
     * @since 1.3.0
     */
    public static void emptyExecute(@Nullable Collection<?> condition, @NonNull SimpleConsumer callback,
                                    @NonNull SimpleConsumer failCallback) {
        baseExecute(CollectionUtils.isEmpty(condition), callback, failCallback);
    }

    /**
     * 执行器
     *
     * @param condition 非 {@code null} 且非空时执行
     * @param callback  执行回调
     * @since 1.3.0
     */
    public static void emptyExecute(@Nullable Map<?, ?> condition, @NonNull SimpleConsumer callback) {
        baseExecute(MapUtils.isEmpty(condition), callback, null);
    }

    /**
     * 执行器
     *
     * @param condition    非 {@code null} 且非空时执行
     * @param callback     执行回调
     * @param failCallback 失败回调
     * @since 1.3.0
     */
    public static void emptyExecute(@Nullable Map<?, ?> condition, @NonNull SimpleConsumer callback,
                                    @NonNull SimpleConsumer failCallback) {
        baseExecute(MapUtils.isEmpty(condition), callback, failCallback);
    }

    /**
     * 执行器
     *
     * @param condition 非 {@code null} 且非空时执行
     * @param callback  执行回调
     * @since 1.3.0
     */
    public static void notEmptyExecute(@Nullable Collection<?> condition, @NonNull SimpleConsumer callback) {
        baseExecute(CollectionUtils.isNotEmpty(condition), callback, null);
    }

    /**
     * 执行器
     *
     * @param condition    非 {@code null} 且非空时执行
     * @param callback     执行回调
     * @param failCallback 失败回调
     * @since 1.3.0
     */
    public static void notEmptyExecute(@Nullable Collection<?> condition, @NonNull SimpleConsumer callback,
                                       @NonNull SimpleConsumer failCallback) {
        baseExecute(CollectionUtils.isNotEmpty(condition), callback, failCallback);
    }

    /**
     * 执行器
     *
     * @param condition 非 {@code null} 且非空时执行
     * @param callback  执行回调
     * @since 1.3.0
     */
    public static void notEmptyExecute(@Nullable Map<?, ?> condition, @NonNull SimpleConsumer callback) {
        baseExecute(MapUtils.isNotEmpty(condition), callback, null);
    }

    /**
     * 执行器
     *
     * @param condition    非 {@code null} 且非空时执行
     * @param callback     执行回调
     * @param failCallback 失败回调
     * @since 1.3.0
     */
    public static void notEmptyExecute(@Nullable Map<?, ?> condition, @NonNull SimpleConsumer callback,
                                       @NonNull SimpleConsumer failCallback) {
        baseExecute(MapUtils.isNotEmpty(condition), callback, failCallback);
    }

    /**
     * 核心执行器
     *
     * @param condition    执行条件
     * @param callback     执行回调
     * @param failCallback 执行条件失败执行回调
     * @since 1.3.0
     */
    private static void baseExecute(@NonNull Boolean condition, @NonNull SimpleConsumer callback,
                                    @Nullable SimpleConsumer failCallback) {
        if (BooleanUtils.isTrue(condition)) {
            callback.accept();
        } else if (Objects.nonNull(failCallback)) {
            failCallback.accept();
        }
    }

    /**
     * 简单Consumer函数式接口
     *
     * @author JiYinchuan
     * @since 1.3.0
     */
    @FunctionalInterface
    public interface SimpleConsumer {

        /**
         * 执行方法
         *
         * @since 1.3.0
         */
        void accept();

    }
}
