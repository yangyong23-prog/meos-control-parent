package com.persagy.validate.utility.validate.range.date;

import com.persagy.validate.utility.annotation.jsr.NonNull;
import com.persagy.validate.utility.annotation.jsr.Nullable;
import com.persagy.validate.utility.enumeration.error.client.RequestParamErrorEnum;
import com.persagy.validate.utility.exception.client.RequestParamException;
import com.persagy.validate.utility.util.StringUtils;

import java.util.Calendar;
import java.util.Date;
import java.util.Objects;

/**
 * 时间范围执行类
 *
 * @author JiYinchuan
 * @since 1.2.0
 */
public class DateRangeValidateImpl implements DateRangeValidateProvider<Date> {

    /**
     * 数据范围校验条件
     */
    private final DateRangeCondition condition;

    /**
     * 构造器
     *
     * @param condition 数据范围校验条件
     * @since 1.2.0
     */
    public DateRangeValidateImpl(@NonNull DateRangeCondition condition) {
        this.condition = condition;
    }

    @Override
    @SuppressWarnings("DuplicatedCode")
    public void checkRangeThrow(@Nullable Date beginDate, @Nullable Date endDate,
                                @Nullable String nullErrorUserTip, @Nullable String rangeErrorUserTip)
            throws RequestParamException {
        checkNullThrow(this.condition.isAllowAllNull(), beginDate, endDate, nullErrorUserTip);
        if (Objects.nonNull(beginDate) && Objects.nonNull(endDate)) {
            if (isError(beginDate, endDate)) {
                rangeErrorUserTip = StringUtils.defaultString(rangeErrorUserTip, DEFAULT_RANGE_ERROR_USER_TIP);
                throw new RequestParamException(RequestParamErrorEnum.PARAMETER_EXCEEDS_RANGE, rangeErrorUserTip);
            }
        }
    }

    /**
     * 是否校验异常
     *
     * @param beginDate 开始时间
     * @param endDate   结束时间
     * @return 是否校验异常
     * @since 1.4.1
     */
    private boolean isError(Date beginDate, Date endDate) {
        boolean isError = beginDate.after(endDate);
        if (!isError && !this.condition.isAllowFutureTime()) {
            Date now = new Date();
            if (condition.getFaultToleranceSecond() > 0) {
                int faultToleranceSecond = condition.getFaultToleranceSecond();
                Calendar calendar = Calendar.getInstance();
                calendar.setTime(now);
                calendar.add(Calendar.SECOND, faultToleranceSecond);
                now = calendar.getTime();
            }
            if (beginDate.after(now) || endDate.after(now)) {
                isError = true;
            }
        }
        return isError;
    }
}
