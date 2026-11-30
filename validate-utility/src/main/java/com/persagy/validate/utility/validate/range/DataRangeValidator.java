package com.persagy.validate.utility.validate.range;

import com.persagy.validate.utility.validate.range.date.DateRangeValidator;
import com.persagy.validate.utility.validate.range.number.NumberRangeValidator;

/**
 * 数据范围检查器
 *
 * <p>当前支持的检查器为:
 * <ul>
 *     <li><b>{@link DateRangeValidator} - </b>时间范围检查器</li>
 *     <li><b>{@link NumberRangeValidator} - </b>数值范围检查器</li>
 * </ul>
 * <p>具体使用方法可参照对应检查器的注释文档
 *
 * @author JiYinchuan
 * @see DateRangeValidator
 * @see NumberRangeValidator
 * @since 1.2.0
 */
public class DataRangeValidator {

    /**
     * 获取当前类的实例
     *
     * @return 当前类的实例
     * @since 1.2.0
     */
    public static DateRangeValidator date() {
        return new DateRangeValidator();
    }

    /**
     * 获取数值范围验证器
     *
     * @return 数值范围验证器
     * @since 1.2.0
     */
    public static NumberRangeValidator number() {
        return new NumberRangeValidator();
    }
}
