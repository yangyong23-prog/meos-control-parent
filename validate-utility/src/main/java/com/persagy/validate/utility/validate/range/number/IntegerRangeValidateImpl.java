package com.persagy.validate.utility.validate.range.number;

import com.persagy.validate.utility.annotation.jsr.Nullable;
import com.persagy.validate.utility.enumeration.error.client.RequestParamErrorEnum;
import com.persagy.validate.utility.exception.client.RequestParamException;

import java.util.Objects;

/**
 * 时间范围执行类
 *
 * @author JiYinchuan
 * @since 1.2.0
 */
public class IntegerRangeValidateImpl implements NumberRangeValidateProvider<Integer> {

    /**
     * 数值范围条件类
     */
    private final NumberRangeCondition<Integer> condition;

    /**
     * 构造器
     *
     * @param condition 数值范围条件类
     * @since 1.2.0
     */
    public IntegerRangeValidateImpl(NumberRangeCondition<Integer> condition) {
        this.condition = condition;
    }

    @Override
    @SuppressWarnings("DuplicatedCode")
    public void checkRangeThrow(@Nullable final Integer value, @Nullable String nullErrorUserTip,
                                @Nullable String rangeErrorUserTip) throws RequestParamException {
        checkNullThrow(value, nullErrorUserTip);

        if (Objects.nonNull(value)) {
            if (Objects.nonNull(condition.getMin()) && value.compareTo(condition.getMin()) < 0) {
                throw new RequestParamException(RequestParamErrorEnum.PARAMETER_EXCEEDS_RANGE,
                        parseRangeErrorUserTip(rangeErrorUserTip));
            }
            if (Objects.nonNull(condition.getMax()) && value.compareTo(condition.getMax()) > 0) {
                throw new RequestParamException(RequestParamErrorEnum.PARAMETER_EXCEEDS_RANGE,
                        parseRangeErrorUserTip(rangeErrorUserTip));
            }
        }
    }
}
