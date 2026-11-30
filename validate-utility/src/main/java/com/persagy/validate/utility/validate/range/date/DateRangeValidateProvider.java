package com.persagy.validate.utility.validate.range.date;

import com.persagy.validate.utility.annotation.jsr.Nullable;
import com.persagy.validate.utility.enumeration.error.client.RequestParamErrorEnum;
import com.persagy.validate.utility.exception.client.RequestParamException;
import com.persagy.validate.utility.util.StringUtils;

import java.util.Objects;

/**
 * 时间范围执行接口
 *
 * @param <T> 时间类型
 * @author JiYinchuan
 * @since 1.2.0
 */
public interface DateRangeValidateProvider<T> {

    /**
     * 默认为空时的用户提示信息
     */
    String DEFAULT_NULL_ERROR_USER_TIP = "开始时间与结束时间不能为空";

    /**
     * 默认范围错误时的用户提示信息
     */
    String DEFAULT_RANGE_ERROR_USER_TIP = "时间范围校验失败";

    /**
     * 检查数据范围并抛出接口
     *
     * @param beginDate 开始时间
     * @param endDate   结束时间
     * @throws RequestParamException 检查异常
     * @since 1.2.0
     */
    default void checkRangeThrow(@Nullable T beginDate, @Nullable T endDate) throws RequestParamException {
        checkRangeThrow(beginDate, endDate, DEFAULT_NULL_ERROR_USER_TIP, DEFAULT_RANGE_ERROR_USER_TIP);
    }

    /**
     * 检查数据范围并抛出接口
     *
     * @param beginDate         开始时间
     * @param endDate           结束时间
     * @param nullErrorUserTip  为空时的用户提示信息, 默认值为 {@link #DEFAULT_NULL_ERROR_USER_TIP}
     * @param rangeErrorUserTip 范围错误时的用户提示信息, 默认值为 {@link #DEFAULT_RANGE_ERROR_USER_TIP}
     * @throws RequestParamException 检查异常
     * @since 1.2.0
     */
    void checkRangeThrow(@Nullable T beginDate, @Nullable T endDate,
                         @Nullable String nullErrorUserTip, @Nullable String rangeErrorUserTip)
            throws RequestParamException;

    /**
     * 检查时间是否为空, 失败时抛出异常
     *
     * @param isAllowAllNull   是否允许开始时间与结束时间同时为 {@code null}
     * @param beginDate        开始时间
     * @param endDate          结束时间
     * @param nullErrorUserTip 为空时的用户提示信息, 不能为空
     * @throws RequestParamException 检查异常
     * @since 1.2.0
     */
    default void checkNullThrow(boolean isAllowAllNull,
                                @Nullable final Object beginDate, @Nullable final Object endDate,
                                @Nullable String nullErrorUserTip) throws RequestParamException {
        if (isAllowAllNull && Objects.isNull(beginDate) && Objects.isNull(endDate)) {
            return;
        }
        if (Objects.isNull(beginDate) || Objects.isNull(endDate)) {
            nullErrorUserTip = StringUtils.defaultString(nullErrorUserTip, DEFAULT_NULL_ERROR_USER_TIP);
            throw new RequestParamException(RequestParamErrorEnum.PARAMETER_EMPTY, nullErrorUserTip);
        }
    }
}
