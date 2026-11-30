package com.persagy.validate.utility;

import com.persagy.validate.utility.annotation.jsr.NonNull;
import com.persagy.validate.utility.annotation.jsr.Nullable;

import java.util.Arrays;
import java.util.Iterator;
import java.util.Objects;
import java.util.function.Predicate;

/**
 * 自定义检查条件
 *
 * @author JiYinchuan
 * @see #of(Predicate[])
 * @see #of(String, Predicate[])
 * @since 1.0.0
 */
public class Condition<T> {

    /**
     * 用户提示信息
     */
    private String userTip;

    /**
     * 自定义检查条件
     */
    private Predicate<T>[] predicates;

    /**
     * 构造器
     *
     * @since 1.0.0
     */
    private Condition() {
    }

    /**
     * 构造器
     *
     * @param userTip    异常信息
     * @param predicates 自定义检查条件
     * @since 1.0.0
     */
    @SafeVarargs
    private Condition(@Nullable String userTip, @NonNull Predicate<T>... predicates) {
        this.userTip = userTip;
        this.predicates = predicates;
    }

    /**
     * 静态方法, 使用该方法初始化此类
     *
     * @param userTip    异常信息
     * @param predicates 自定义检查条件
     * @param <T>        验证的对象
     * @return 条件类
     * @since 1.0.0
     */
    @NonNull
    @SafeVarargs
    public static <T> Condition<T> of(@Nullable String userTip, @NonNull Predicate<T>... predicates) {
        return new Condition<>(userTip, predicates);
    }

    /**
     * 静态方法, 使用该方法初始化此类
     *
     * @param predicates 自定义检查条件
     * @param <T>        检查的参数类型
     * @return 条件类
     * @since 1.0.0
     */
    @NonNull
    @SafeVarargs
    public static <T> Condition<T> of(@NonNull Predicate<T>... predicates) {
        return new Condition<>(null, predicates);
    }

    /**
     * 将检查条件合并并返回
     *
     * @return 合并后的检查条件
     * @since 1.0.0
     */
    @Nullable
    public Predicate<T> allPredicates() {
        Predicate<T> result = null;
        if (Objects.nonNull(predicates) && predicates.length > 0) {
            Iterator<Predicate<T>> iterator = Arrays.stream(predicates).iterator();
            while (iterator.hasNext()) {
                Predicate<T> next = iterator.next();
                if (Objects.isNull(result)) {
                    result = next;
                } else {
                    result = result.and(next);
                }
            }
        }
        return result;
    }

    @Nullable
    public String getUserTip() {
        return userTip;
    }

    @NonNull
    public Predicate<T>[] getPredicates() {
        return predicates;
    }
}
