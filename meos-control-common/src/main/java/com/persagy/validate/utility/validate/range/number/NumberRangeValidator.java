package com.persagy.validate.utility.validate.range.number;

import com.persagy.validate.utility.exception.client.RequestParamException;
import com.persagy.validate.utility.exception.client.RequestServerException;
import com.persagy.validate.utility.validate.range.number.condition.BigDecimalCondition;
import com.persagy.validate.utility.validate.range.number.condition.IntegerCondition;
import com.persagy.validate.utility.validate.range.number.condition.LongCondition;

import java.math.BigDecimal;

/**
 * 数值范围检查器
 *
 * <p>使用介绍: 该类通过生成当前子类的实例来调用 {@link NumberRangeValidateProvider} 的相关实现类方法
 * <hr>
 * <p>检查范围:
 * <ul>
 *     <li>最小值</li>
 *     <li>最大值</li>
 *     <li>范围值</li>
 * </ul>
 * <p>使用须知:
 * <p><b>Tip: </b>在进行数值范围验证时必须先指定条件再调用 {@code validate()} 方法, 不可直接调用 {@code validate()} 方法,
 * 否则会抛出 {@link RequestServerException} 异常</p>
 * <p>代码说明 (以 {@code BigDecimal} 类型为例):</p>
 * <pre>
 *     BigDecimal value = new BigDecimal("10");
 *
 *     // 验证最小值
 *     DataRangeValidator.number().min(BigDecimal.valueOf(5)).validate(value);
 *
 *     // 验证最大值
 *     DataRangeValidator.number().max(BigDecimal.valueOf(20)).validate(value);
 *
 *     // 验证范围值
 *     DataRangeValidator.number().range(BigDecimal.valueOf(10), BigDecimal.valueOf(20)).validate(beginDateTime, endDateTime);
 * </pre>
 * <hr>
 * <p><b>Note: </b>具体实现见 {@link NumberRangeValidateProvider} 的相关实现类</p>
 *
 * @author JiYinchuan
 * @see NumberRangeValidateProvider
 * @see com.persagy.validate.utility.validate.range.DataRangeValidator
 * @since 1.2.0
 */
public class NumberRangeValidator {

    /**
     * 获取 {@link Integer} 条件实例
     *
     * @return {@link Integer} 条件实例
     * @throws RequestParamException 检查异常
     * @since 1.2.0
     */
    public IntegerCondition integerValue() throws RequestParamException {
        return new IntegerCondition();
    }

    /**
     * 获取 {@link Long} 条件实例
     *
     * @return {@link Long} 条件实例
     * @throws RequestParamException 检查异常
     * @since 1.2.0
     */
    public LongCondition longValue() throws RequestParamException {
        return new LongCondition();
    }

    /**
     * 获取 {@link BigDecimal} 条件实例
     *
     * @return {@link BigDecimal} 条件实例
     * @throws RequestParamException 检查异常
     * @since 1.2.0
     */
    public BigDecimalCondition bigDecimalValue() throws RequestParamException {
        return new BigDecimalCondition();
    }
}
