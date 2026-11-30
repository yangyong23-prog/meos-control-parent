package com.persagy.validate.utility.validate.range.number.condition;

import com.persagy.validate.utility.annotation.jsr.Nullable;
import com.persagy.validate.utility.exception.client.RequestParamException;
import com.persagy.validate.utility.validate.range.date.DateRangeValidateProvider;
import com.persagy.validate.utility.validate.range.number.LongRangeValidateImpl;
import com.persagy.validate.utility.validate.range.number.NumberRangeCondition;

/**
 * {@link Long} 类型条件构造
 *
 * @author JiYinchuan
 * @since 1.2.0
 */
public class LongCondition extends NumberRangeCondition<Long> {

    /**
     * 设置允许的最小值
     *
     * <p>设置的值为开区间
     *
     * @param min 允许的最小值
     * @return 当前实例
     * @since 1.2.0
     */
    public LongCondition min(Long min) {
        super.min(min);
        return this;
    }

    /**
     * 设置允许的最大值
     *
     * <p>设置的值为闭区间
     *
     * @param max 允许的最大值
     * @return 当前实例
     * @since 1.2.0
     */
    public LongCondition max(Long max) {
        super.max(max);
        return this;
    }

    /**
     * 设置允许的范围
     *
     * <p>设置的值为开区间
     *
     * @param min 允许的最小值
     * @param max 允许的最大值
     * @return 当前实例
     * @since 1.2.0
     */
    public LongCondition range(Long min, Long max) {
        return this.min(min).max(max);
    }

    /**
     * 校验数值
     *
     * @param value 需要校验的值
     * @throws RequestParamException 检查异常
     * @since 1.2.0
     */
    public void validate(@Nullable final Long value) throws RequestParamException {
        checkAndExecute(super.create(), condition -> new LongRangeValidateImpl(condition).checkRangeThrow(value));
    }

    /**
     * 校验数值
     *
     * @param value             需要校验的值
     * @param nullErrorUserTip  为空时的用户提示信息, 默认值为 {@link DateRangeValidateProvider#DEFAULT_NULL_ERROR_USER_TIP}
     * @param rangeErrorUserTip 范围错误时的用户提示信息, 默认值为 {@link DateRangeValidateProvider#DEFAULT_RANGE_ERROR_USER_TIP}
     * @throws RequestParamException 检查异常
     * @since 1.2.0
     */
    public void validate(@Nullable final Long value, @Nullable String nullErrorUserTip,
                         @Nullable String rangeErrorUserTip) throws RequestParamException {
        checkAndExecute(super.create(), condition -> new LongRangeValidateImpl(condition)
                .checkRangeThrow(value, nullErrorUserTip, rangeErrorUserTip));
    }
}
