package com.persagy.validate.utility.validate.range.date;

import com.persagy.validate.utility.annotation.jsr.NonNull;
import com.persagy.validate.utility.annotation.jsr.Nullable;
import com.persagy.validate.utility.enumeration.error.client.RequestParamErrorEnum;
import com.persagy.validate.utility.exception.client.RequestParamException;
import com.persagy.validate.utility.util.StringUtils;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Objects;

/**
 * 时间范围执行类
 *
 * @author JiYinchuan
 * @since 1.2.0
 */
public class LocalDateDateRangeValidateImpl implements DateRangeValidateProvider<LocalDate> {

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
    public LocalDateDateRangeValidateImpl(@NonNull DateRangeCondition condition) {
        this.condition = condition;
    }

    @Override
    public void checkRangeThrow(@Nullable LocalDate beginDate, @Nullable LocalDate endDate,
                                @Nullable String nullErrorUserTip, @Nullable String rangeErrorUserTip)
            throws RequestParamException {
        checkNullThrow(this.condition.isAllowAllNull(), beginDate, endDate, nullErrorUserTip);

        if (Objects.nonNull(beginDate) && Objects.nonNull(endDate)) {
            boolean isError = beginDate.isAfter(endDate);
            if (!isError && !this.condition.isAllowFutureTime()) {
                LocalDateTime now = LocalDateTime.now();
                if (condition.getFaultToleranceSecond() > 0) {
                    int faultToleranceSecond = condition.getFaultToleranceSecond();
                    now = now.plusSeconds(faultToleranceSecond);
                }
                LocalDate nowDate = now.toLocalDate();
                if (beginDate.isAfter(nowDate) || endDate.isAfter(nowDate)) {
                    isError = true;
                }
            }
            if (isError) {
                rangeErrorUserTip = StringUtils.defaultString(rangeErrorUserTip, DEFAULT_RANGE_ERROR_USER_TIP);
                throw new RequestParamException(RequestParamErrorEnum.PARAMETER_EXCEEDS_RANGE, rangeErrorUserTip);
            }
        }
    }
}
