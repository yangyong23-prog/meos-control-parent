package com.persagy.validate.utility.validate.range.date;

import com.persagy.validate.utility.annotation.jsr.Nullable;
import com.persagy.validate.utility.exception.client.RequestParamException;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.Date;

/**
 * 时间范围检查器
 *
 * <p>使用介绍: 该类继承 {@link DateRangeCondition} 时间范围条件类, 实现了链式设置条件的功能,
 * 通过生成当前类的实例来调用 {@link DateRangeValidateProvider} 的相关实现类方法
 * <hr>
 * <p>检查范围:
 * <ul>
 *     <li>开始时间与结束时间是否为空</li>
 *     <li>开始时间与结束时间范围是否有效</li>
 * </ul>
 * <hr>
 * <p>代码说明 (以 {@code LocalDateTime} 类型为例):</p>
 * <pre>
 *     LocalDateTime beginDateTime = LocalDateTime.of(2022, 7, 21, 9, 0, 0);
 *     LocalDateTime endDateTime = LocalDateTime.of(2022, 7, 21, 8, 0, 0);
 *
 *     // 验证开始时间与结束时间是否都不为 [null]
 *     // 验证开始时间是否大于结束时间
 *     // 验证开始时间与结束时间是否大于当前时间
 *     DataRangeValidator.date().validate(beginDateTime, endDateTime);
 *
 *     // 允许开始时间与结束时间同时为 [null]
 *     DataRangeValidator.date().allowAllNull().validate(beginDateTime, endDateTime);
 *
 *     // 允许开始时间与结束时间同时为 [null]
 *     // 允许开始时间与结束时间大于当前时间
 *     DataRangeValidator.date().allowAllNull().allowFutureTime().validate(beginDateTime, endDateTime);
 * </pre>
 * <hr>
 * <p><b>Note: </b>具体实现见 {@link DateRangeValidateProvider} 的相关实现类</p>
 *
 * @author JiYinchuan
 * @see DateRangeValidateProvider
 * @see com.persagy.validate.utility.validate.range.DataRangeValidator
 * @since 1.2.0
 */
public class DateRangeValidator extends DateRangeCondition {

    /**
     * 允许开始时间与结束时间同时为 {@code null}
     *
     * @return 当前对象
     * @since 1.2.0
     */
    public DateRangeValidator allowAllNull() {
        super.isAllowAllNull = true;
        return this;
    }

    /**
     * 允许开始时间与结束时间为未来时间
     *
     * @return 当前对象
     * @since 1.2.0
     */
    public DateRangeValidator allowFutureTime() {
        super.isAllowFutureTime = true;
        return this;
    }

    /**
     * 禁用时间容错
     *
     * @return 时间容错
     * @since 1.2.2
     */
    public DateRangeValidator disableFaultTolerance() {
        super.faultToleranceSecond = -1;
        return this;
    }

    /**
     * 校验时间
     *
     * @param beginDate 开始时间
     * @param endDate   结束时间
     * @throws RequestParamException 检查异常
     * @since 1.2.0
     */
    public void validate(@Nullable Date beginDate, @Nullable Date endDate) throws RequestParamException {
        new DateRangeValidateImpl(super.create()).checkRangeThrow(beginDate, endDate);
    }

    /**
     * 校验时间
     *
     * @param beginDate         开始时间
     * @param endDate           结束时间
     * @param nullErrorUserTip  为空时的用户提示信息, 默认值为 {@link DateRangeValidateProvider#DEFAULT_NULL_ERROR_USER_TIP}
     * @param rangeErrorUserTip 范围错误时的用户提示信息, 默认值为 {@link DateRangeValidateProvider#DEFAULT_RANGE_ERROR_USER_TIP}
     * @throws RequestParamException 检查异常
     * @since 1.2.0
     */
    public void validate(@Nullable Date beginDate, @Nullable Date endDate,
                         @Nullable String nullErrorUserTip, @Nullable String rangeErrorUserTip)
            throws RequestParamException {
        new DateRangeValidateImpl(super.create())
                .checkRangeThrow(beginDate, endDate, nullErrorUserTip, rangeErrorUserTip);
    }

    /**
     * 校验时间
     *
     * @param beginDate 开始时间
     * @param endDate   结束时间
     * @throws RequestParamException 检查异常
     * @since 1.2.0
     */
    public void validate(@Nullable LocalDateTime beginDate, @Nullable LocalDateTime endDate) throws RequestParamException {
        new LocalDateTimeDateRangeValidateImpl(super.create()).checkRangeThrow(beginDate, endDate);
    }

    /**
     * 校验时间
     *
     * @param beginDate         开始时间
     * @param endDate           结束时间
     * @param nullErrorUserTip  为空时的用户提示信息, 默认值为 {@link DateRangeValidateProvider#DEFAULT_NULL_ERROR_USER_TIP}
     * @param rangeErrorUserTip 范围错误时的用户提示信息, 默认值为 {@link DateRangeValidateProvider#DEFAULT_RANGE_ERROR_USER_TIP}
     * @throws RequestParamException 检查异常
     * @since 1.2.0
     */
    public void validate(@Nullable LocalDateTime beginDate, @Nullable LocalDateTime endDate,
                         @Nullable String nullErrorUserTip, @Nullable String rangeErrorUserTip)
            throws RequestParamException {
        new LocalDateTimeDateRangeValidateImpl(super.create())
                .checkRangeThrow(beginDate, endDate, nullErrorUserTip, rangeErrorUserTip);
    }

    /**
     * 校验时间
     *
     * @param beginDate 开始时间
     * @param endDate   结束时间
     * @throws RequestParamException 检查异常
     * @since 1.2.0
     */
    public void validate(@Nullable LocalDate beginDate, @Nullable LocalDate endDate) throws RequestParamException {
        new LocalDateDateRangeValidateImpl(super.create()).checkRangeThrow(beginDate, endDate);
    }

    /**
     * 校验时间
     *
     * @param beginDate         开始时间
     * @param endDate           结束时间
     * @param nullErrorUserTip  为空时的用户提示信息, 默认值为 {@link DateRangeValidateProvider#DEFAULT_NULL_ERROR_USER_TIP}
     * @param rangeErrorUserTip 范围错误时的用户提示信息, 默认值为 {@link DateRangeValidateProvider#DEFAULT_RANGE_ERROR_USER_TIP}
     * @throws RequestParamException 检查异常
     * @since 1.2.0
     */
    public void validate(@Nullable LocalDate beginDate, @Nullable LocalDate endDate,
                         @Nullable String nullErrorUserTip, @Nullable String rangeErrorUserTip
    ) throws RequestParamException {
        new LocalDateDateRangeValidateImpl(super.create())
                .checkRangeThrow(beginDate, endDate, nullErrorUserTip, rangeErrorUserTip);
    }

    /**
     * 校验时间
     *
     * @param beginDate 开始时间
     * @param endDate   结束时间
     * @throws RequestParamException 检查异常
     * @since 1.2.0
     */
    public void validate(@Nullable LocalTime beginDate, @Nullable LocalTime endDate) throws RequestParamException {
        new LocalTimeDateRangeValidateImpl(super.create()).checkRangeThrow(beginDate, endDate);
    }

    /**
     * 校验时间
     *
     * @param beginDate         开始时间
     * @param endDate           结束时间
     * @param nullErrorUserTip  为空时的用户提示信息, 默认值为 {@link DateRangeValidateProvider#DEFAULT_NULL_ERROR_USER_TIP}
     * @param rangeErrorUserTip 范围错误时的用户提示信息, 默认值为 {@link DateRangeValidateProvider#DEFAULT_RANGE_ERROR_USER_TIP}
     * @throws RequestParamException 检查异常
     * @since 1.2.0
     */
    public void validate(@Nullable LocalTime beginDate, @Nullable LocalTime endDate,
                         @Nullable String nullErrorUserTip, @Nullable String rangeErrorUserTip)
            throws RequestParamException {
        new LocalTimeDateRangeValidateImpl(super.create())
                .checkRangeThrow(beginDate, endDate, nullErrorUserTip, rangeErrorUserTip);
    }
}
