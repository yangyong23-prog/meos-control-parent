package com.persagy.validate.utility.validate;

import com.persagy.validate.utility.Condition;
import com.persagy.validate.utility.annotation.jsr.NonNull;
import com.persagy.validate.utility.annotation.jsr.Nullable;
import com.persagy.validate.utility.enumeration.error.client.RequestParamErrorEnum;
import com.persagy.validate.utility.exception.client.RequestParamException;
import com.persagy.validate.utility.util.StringUtils;

import java.util.LinkedList;
import java.util.List;
import java.util.Objects;
import java.util.function.Predicate;

/**
 * 条件验证器
 *
 * @param <T> 检查的数据类型
 * @author JiYinchuan
 * @since 1.1.0
 */
public interface ConditionValidator<T> {

    /**
     * 检查数据, 成功时返回, 失败则抛出异常
     *
     * @param key        检查的数据值Key
     * @param value      检查的数据值
     * @param conditions 自定义检查条件
     * @return 检查成功的数据值
     * @throws RequestParamException 请求参数异常
     * @since 1.1.0
     */
    default T checkAndGet(@NonNull final String key, @Nullable final T value,
                          @Nullable Condition<T>[] conditions)
            throws RequestParamException {
        List<Condition<T>> conditionList = null;
        if (Objects.nonNull(conditions) && conditions.length > 0) {
            conditionList = new LinkedList<>();
            for (Condition<T> condition : conditions) {
                if (Objects.nonNull(condition)) {
                    conditionList.add(condition);
                }
            }
        }
        // 先检查附件条件, 再检查自定义检查条件
        return executeCondition(key, value, conditionList);
    }

    /**
     * 执行条件判断
     *
     * @param key        检查的数据值Key
     * @param value      检查的数据值
     * @param conditions 检查条件
     * @return 成功时返回 {@code value}, 失败时抛出异常
     * @throws RequestParamException 请求参数异常
     * @since 1.1.0
     */
    @Nullable
    default T executeCondition(@NonNull final String key, @Nullable final T value,
                               @Nullable final List<Condition<T>> conditions)
            throws RequestParamException {
        if (Objects.nonNull(conditions) && !conditions.isEmpty()) {
            for (Condition<T> condition : conditions) {
                String userTip = StringUtils.isNotBlank(condition.getUserTip())
                        ? condition.getUserTip() : defaultCheckErrorUserTip(key);
                Predicate<T> allPredicates = condition.allPredicates();
                if (Objects.nonNull(allPredicates)) {
                    if (!allPredicates.test(value)) {
                        throw new RequestParamException(RequestParamErrorEnum.INVALID_INPUT, userTip);
                    }
                }
            }
        }
        return value;
    }

    /**
     * 默认空异常用户提示信息
     *
     * @param key 产生异常的 Key
     * @return 拼接后的用户提示信息
     * @since 1.1.0
     */
    @NonNull
    default String defaultNullErrorUserTip(@NonNull final String key) {
        return "[ " + key + " ] 参数不能为空";
    }

    /**
     * 默认检查异常用户提示信息
     *
     * @param key 产生异常的 Key
     * @return 拼接后的用户提示信息
     * @since 1.1.0
     */
    @NonNull
    default String defaultCheckErrorUserTip(@NonNull final String key) {
        return "[ " + key + " ] 参数校验失败";
    }
}
