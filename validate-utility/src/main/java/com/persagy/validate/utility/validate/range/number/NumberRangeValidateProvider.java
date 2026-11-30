package com.persagy.validate.utility.validate.range.number;

import com.persagy.validate.utility.annotation.jsr.Nullable;
import com.persagy.validate.utility.enumeration.error.client.RequestParamErrorEnum;
import com.persagy.validate.utility.exception.client.RequestParamException;
import com.persagy.validate.utility.util.StringUtils;

import java.util.Objects;

/**
 * 数值范围执行接口
 *
 * @param <T> 数值类型
 * @author JiYinchuan
 * @see NumberRangeValidator
 * @since 1.0.0
 */
public interface NumberRangeValidateProvider<T extends Number> {

    /**
     * 默认为空时的用户提示信息
     */
    String DEFAULT_NULL_ERROR_USER_TIP = "参数值不能为空";

    /**
     * 默认范围错误时的用户提示信息
     */
    String DEFAULT_RANGE_ERROR_USER_TIP = "参数值范围校验失败";

    /**
     * 检查数据范围并抛出接口
     *
     * @param value 检查的值, 可以为空
     * @throws RequestParamException 检查异常
     * @since 1.2.0
     */
    default void checkRangeThrow(@Nullable final T value) throws RequestParamException {
        checkRangeThrow(value, DEFAULT_NULL_ERROR_USER_TIP, DEFAULT_RANGE_ERROR_USER_TIP);
    }

    /**
     * 检查数据范围并抛出接口
     *
     * @param value             检查的值, 可以为空
     * @param nullErrorUserTip  为空时的用户提示信息, 默认值为 {@value DEFAULT_NULL_ERROR_USER_TIP}
     * @param rangeErrorUserTip 范围错误时的用户提示信息, 默认值为 {@value DEFAULT_RANGE_ERROR_USER_TIP}
     * @throws RequestParamException 检查异常
     * @since 1.2.0
     */
    void checkRangeThrow(@Nullable final T value,
                         @Nullable String nullErrorUserTip, @Nullable String rangeErrorUserTip)
            throws RequestParamException;

    /**
     * 检查时间是否为空, 失败时抛出异常
     *
     * @param value            检查的值, 可以为空
     * @param nullErrorUserTip 为空时的用户提示信息, 不能为空
     * @throws RequestParamException 检查异常
     * @since 1.2.0
     */
    default void checkNullThrow(@Nullable final T value, @Nullable String nullErrorUserTip) throws RequestParamException {
        if (Objects.isNull(value)) {
            nullErrorUserTip = StringUtils.defaultString(nullErrorUserTip, DEFAULT_NULL_ERROR_USER_TIP);
            throw new RequestParamException(RequestParamErrorEnum.PARAMETER_EMPTY, nullErrorUserTip);
        }
    }

    /**
     * 解析范围错误时的用户提示信息, 当 {@code rangeErrorUserTip} 参数为空时返回 {@value DEFAULT_RANGE_ERROR_USER_TIP}
     *
     * @param rangeErrorUserTip 范围错误时的用户提示信息
     * @return 返回解析后的范围错误时的用户提示信息,
     * 当 {@code rangeErrorUserTip} 参数为空时返回 {@value DEFAULT_RANGE_ERROR_USER_TIP}, 否则返回 {@code rangeErrorUserTip}
     * @since 1.2.0
     */
    default String parseRangeErrorUserTip(@Nullable String rangeErrorUserTip) {
        return StringUtils.defaultString(rangeErrorUserTip, DEFAULT_RANGE_ERROR_USER_TIP);
    }
}
