package com.persagy.validate.utility.util;

import com.persagy.validate.utility.enumeration.error.client.RequestParamErrorEnum;
import com.persagy.validate.utility.exception.ApplicationException;
import org.jspecify.annotations.Nullable;
import org.apache.commons.lang3.math.NumberUtils;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;
import java.util.function.Supplier;

/**
 * {@link BigDecimal} 工具类
 *
 * @author JiYinchuan
 * @since 1.4.0
 */
public class BigDecimalUtils {

    /**
     * 默认保存小数点位数
     */
    public static final int DEFAULT_SCALE = 2;

    /**
     * 默认四舍五入模式
     */
    public static final RoundingMode DEFAULT_ROUNDING_MODE = RoundingMode.HALF_UP;

    /**
     * 默认判断数字错误信息
     */
    public static final String DEFAULT_NUMBER_ERROR_MESSAGE = "参数不是一个有效的数字";

    // ------------------------- ToString -------------------------

    /**
     * 将 {@link BigDecimal} 转为 {@link String}
     *
     * <p>该方法会去除所有多余的 [0]
     * <p>example:
     * <pre>
     *     BigDecimal value = new BigDecimal("1.01000");
     *     // value = 1.01
     *     BigDecimalUtils.toString(value);
     *
     *     BigDecimal value2 = new BigDecimal("0.00000");
     *     // value2 = 0
     *     BigDecimalUtils.toString(value2);
     * </pre>
     *
     * @param value value
     * @return String
     * @since v4.0.0
     */
    public static String toString(BigDecimal value) {
        return Execute.string(value, () -> value.stripTrailingZeros().toPlainString());
    }

    /**
     * 将 {@link BigDecimal} 转为保留固定小数位数的 {@link String}
     *
     * @param value value
     * @return String
     * @see #toScaleString(BigDecimal, int, RoundingMode)
     * @since v4.0.0
     */
    public static String toDefaultScaleString(BigDecimal value) {
        return Execute.string(value, () -> toScaleString(value, DEFAULT_SCALE, DEFAULT_ROUNDING_MODE));
    }

    /**
     * 将 {@link BigDecimal} 转为保留固定小数位数的 {@link String}
     *
     * @param value        value
     * @param scale        保留小数位数
     * @param roundingMode 保留小数位数模式
     * @return String
     * @see #scale(BigDecimal, int, RoundingMode)
     * @see #toString(BigDecimal)
     * @since v4.0.0
     */
    public static String toScaleString(BigDecimal value,
                                       int scale, RoundingMode roundingMode) {
        return Execute.string(value, () -> toString(scale(value, scale, roundingMode)));
    }

    /**
     * 将 {@link String} 转为保留固定小数位数的 {@link String}
     *
     * @param value value
     * @return String
     * @see #toScaleString(String, int, RoundingMode)
     * @since v4.0.0
     */
    public static String toDefaultScaleString(String value) {
        return Execute.string(value, () -> toScaleString(value, DEFAULT_SCALE, DEFAULT_ROUNDING_MODE));
    }

    /**
     * 将 {@link String} 转为保留固定小数位数的 {@link String}
     *
     * @param value        value
     * @param scale        保留小数位数
     * @param roundingMode 保留小数位数模式
     * @return String
     * @see #scale(BigDecimal, int, RoundingMode)
     * @see #toString(BigDecimal)
     * @since v4.0.0
     */
    public static String toScaleString(String value,
                                       int scale, RoundingMode roundingMode) {
        return Execute.string(value, () -> toString(scale(new BigDecimal(value), scale, roundingMode)));
    }

    // ------------------------- FormatScale-BigDecimal -------------------------

    /**
     * 保留默认小数位数
     *
     * @param value value
     * @return BigDecimal
     * @see #scale(BigDecimal, int, RoundingMode)
     * @since v4.0.0
     */
    public static BigDecimal defaultScale(BigDecimal value) {
        return Execute.decimal(value, () -> scale(value, DEFAULT_SCALE, DEFAULT_ROUNDING_MODE));
    }

    /**
     * 保留默认小数位数
     *
     * @param value        value
     * @param scale        保留小数位数
     * @param roundingMode 保留小数位数模式
     * @return BigDecimal
     * @since v4.0.0
     */
    public static BigDecimal scale(BigDecimal value,
                                   int scale, RoundingMode roundingMode) {
        return Execute.decimal(value, () -> value.setScale(scale, roundingMode));
    }

    /**
     * 将百分数转为小数
     *
     * @param value value
     * @return 小数
     * @see #percentageToDecimalScale(BigDecimal, int, RoundingMode)
     * @since v4.0.0
     */
    public static BigDecimal percentageToDecimalDefaultScale(BigDecimal value) {
        return Execute.decimal(value, () -> percentageToDecimalScale(value, DEFAULT_SCALE, DEFAULT_ROUNDING_MODE));
    }

    /**
     * 将百分数转为小数
     *
     * @param value        value
     * @param scale        保留小数位数
     * @param roundingMode 保留小数位数模式
     * @return 小数
     * @since v4.0.0
     */
    public static BigDecimal percentageToDecimalScale(BigDecimal value, int scale, RoundingMode roundingMode) {
        return Execute.decimal(value, () -> value.divide(BigDecimal.valueOf(100), scale, roundingMode));
    }

    /**
     * 将小数转为百分数
     *
     * @param value value
     * @return 百分数
     * @see #decimalToPercentageScale(BigDecimal, int, RoundingMode)
     * @since v4.0.0
     */
    public static BigDecimal decimalToPercentageDefaultScale(BigDecimal value) {
        return Execute.decimal(value, () -> decimalToPercentageScale(value, DEFAULT_SCALE, DEFAULT_ROUNDING_MODE));
    }

    /**
     * 将小数转为百分数
     *
     * @param value        value
     * @param scale        保留小数位数
     * @param roundingMode 保留小数位数模式
     * @return 百分数
     * @see #decimalToPercentage(BigDecimal)
     * @since v4.0.0
     */
    public static BigDecimal decimalToPercentageScale(BigDecimal value, int scale, RoundingMode roundingMode) {
        return Execute.decimal(value, () -> decimalToPercentage(value).setScale(scale, roundingMode));
    }

    /**
     * 将小数转为百分数
     *
     * @param value value
     * @return 百分数
     * @since v4.0.0
     */
    public static BigDecimal decimalToPercentage(BigDecimal value) {
        return Execute.decimal(value, () -> value.multiply(BigDecimal.valueOf(100)));
    }

    // ------------------------- FormatScale-String -------------------------

    /**
     * {@link String} 转换 {@link BigDecimal}
     *
     * @param value value
     * @return BigDecimal
     * @since v4.0.0
     */
    public static BigDecimal decimal(String value) {
        return Execute.decimal(value, () -> new BigDecimal(value));
    }

    /**
     * 保留默认小数位数
     *
     * @param value value
     * @return BigDecimal
     * @since v4.0.0
     */
    public static BigDecimal defaultScale(String value) {
        return Execute.decimal(value, () -> scale(new BigDecimal(value), DEFAULT_SCALE, DEFAULT_ROUNDING_MODE));
    }

    /**
     * 保留默认小数位数
     *
     * @param value        value
     * @param scale        保留小数
     * @param roundingMode 保留小数模式
     * @return BigDecimal
     * @see #scale(BigDecimal, int, RoundingMode)
     * @since v4.0.0
     */
    public static BigDecimal scale(
            String value, int scale, RoundingMode roundingMode) {
        return Execute.decimal(value, () -> scale(new BigDecimal(value), scale, roundingMode));
    }

    /**
     * 将百分数转为小数
     *
     * @param value value
     * @return 小数
     * @see #percentageToDecimalScale(String, int, RoundingMode)
     * @since v4.0.0
     */
    public static BigDecimal percentageToDecimalDefaultScale(String value) {
        return Execute.decimal(value, () -> percentageToDecimalScale(value, DEFAULT_SCALE, DEFAULT_ROUNDING_MODE));
    }

    /**
     * 将百分数转为小数
     *
     * @param value        value
     * @param scale        保留小数位数
     * @param roundingMode 保留小数位数模式
     * @return 小数
     * @see #percentageToDecimalScale(BigDecimal, int, RoundingMode)
     * @since v4.0.0
     */
    public static BigDecimal percentageToDecimalScale(String value, int scale, RoundingMode roundingMode) {
        return Execute.decimal(value, () -> percentageToDecimalScale(new BigDecimal(value), scale, roundingMode));
    }

    /**
     * 将小数转为百分数
     *
     * @param value value
     * @return 百分数
     * @see #decimalToPercentageScale(String, int, RoundingMode)
     * @since v4.0.0
     */
    public static BigDecimal decimalToPercentageDefaultScale(String value) {
        return Execute.decimal(value, () -> decimalToPercentageScale(value, DEFAULT_SCALE, DEFAULT_ROUNDING_MODE));
    }

    /**
     * 将小数转为百分数
     *
     * @param value        value
     * @param scale        保留小数位数
     * @param roundingMode 保留小数位数模式
     * @return 百分数
     * @see #decimalToPercentageScale(BigDecimal, int, RoundingMode)
     * @since v4.0.0
     */
    public static BigDecimal decimalToPercentageScale(String value, int scale, RoundingMode roundingMode) {
        return Execute.decimal(value, () -> decimalToPercentageScale(new BigDecimal(value), scale, roundingMode));
    }

    /**
     * 将小数转为百分数
     *
     * @param value value
     * @return 百分数
     * @see #decimalToPercentage(BigDecimal)
     * @since v4.0.0
     */
    public static BigDecimal decimalToPercentage(String value) {
        return Execute.decimal(value, () -> decimalToPercentage(new BigDecimal(value)));
    }

    // ------------------------- Compute -------------------------

    /**
     * 动态进行数字累加汇总
     *
     * @param result 原始值
     * @param value  累加值
     * @return 累加后的值, 如果 {@code result} 为 {@code null} 则返回 {@link BigDecimal#ZERO}
     * @since v5.0.0
     */
    public static BigDecimal accumulateNumberByAdd(
            @Nullable BigDecimal result, @Nullable Double value) {
        return accumulateNumberByAdd(result, value, null);
    }

    /**
     * 动态进行数字累加汇总
     *
     * @param result 原始值
     * @param value  累加值
     * @return 累加后的值, 如果 {@code result} 为 {@code null} 则返回 {@link BigDecimal#ZERO}
     * @since v5.0.0
     */
    public static BigDecimal accumulateNumberByAdd(
            @Nullable BigDecimal result, @Nullable BigDecimal value) {
        return accumulateNumberByAdd(result, value, null);
    }

    /**
     * 动态进行数字累加汇总
     *
     * @param result       原始值
     * @param value        累加值
     * @param defaultValue 当原始值为 {@code null} 时的默认值
     * @return 累加后的值, 如果 {@code result} 为 {@code null} 则返回 {@link BigDecimal#ZERO}
     * @since v5.0.0
     */
    public static BigDecimal accumulateNumberByAdd(
            @Nullable BigDecimal result, @Nullable Double value, @Nullable BigDecimal defaultValue) {
        return accumulateNumberByAdd(result, Objects.nonNull(value) ? BigDecimal.valueOf(value) : null, defaultValue);
    }

    /**
     * 动态进行数字累加汇总
     *
     * @param result       原始值
     * @param value        累加值
     * @param defaultValue 当原始值为 {@code null} 时的默认值
     * @return 累加后的值, 如果 {@code result} 为 {@code null} 则返回 {@link BigDecimal#ZERO}
     * @since v5.0.0
     */
    public static BigDecimal accumulateNumberByAdd(
            @Nullable BigDecimal result, @Nullable BigDecimal value, @Nullable BigDecimal defaultValue) {
        result = defaultIfNull(result, defaultValue);
        if (Objects.nonNull(value)) {
            result = Objects.nonNull(result) ? result.add(value) : value;
        }
        return result;
    }

    /**
     * 如果为空, 则为默认值
     *
     * @param value        原始值
     * @param defaultValue 默认值
     * @return 如果 {@code value} 为 {@code null}, 则返回 {@code defaultValue}, 否则返回 {@code value} 值
     * @since v5.0.0
     */
    public static BigDecimal defaultIfNull(@Nullable BigDecimal value, @Nullable BigDecimal defaultValue) {
        return Objects.isNull(value) ? defaultValue : value;
    }

    // ------------------------- Util -------------------------

    /**
     * 判断是否不是正确的数字(包含小数)
     *
     * @param value value
     * @return 是否不是正确的数字(包含小数)
     * @since v5.0.0
     */
    public static boolean isNotParsable(String value) {
        return isEmpty(value) || !NumberUtils.isParsable(value);
    }

    /**
     * {@link BigDecimal} 是否为空
     *
     * @param value value
     * @return 是否为空
     * @since v5.0.0
     */
    private static boolean isEmpty(BigDecimal value) {
        return Objects.isNull(value);
    }

    /**
     * {@link String} 是否为空
     *
     * @param value value
     * @return 是否为空
     * @since v5.0.0
     */
    private static boolean isEmpty(String value) {
        return Objects.isNull(value) || value.isEmpty() || value.trim().isEmpty();
    }

    /**
     * 执行方法类
     */
    static class Execute {

        /**
         * 处理函数式接口
         *
         * @param value    value
         * @param function function
         * @return BigDecimal
         * @since v5.0.0
         */
        static BigDecimal decimal(BigDecimal value, Supplier<BigDecimal> function) {
            if (isEmpty(value)) {
                return null;
            }
            return function.get();
        }

        /**
         * 处理函数式接口
         *
         * @param value    value
         * @param function function
         * @return BigDecimal
         * @since v5.0.0
         */
        static BigDecimal decimal(String value, Supplier<BigDecimal> function) {
            if (isEmpty(value)) {
                return null;
            }
            if (isNotParsable(value)) {
                throw new ApplicationException(RequestParamErrorEnum.PARAMETER_FORMAT_NOT_MATCH,
                        String.format("[%s] ", value) + DEFAULT_NUMBER_ERROR_MESSAGE);
            }
            return function.get();
        }

        /**
         * 处理函数式接口
         *
         * @param value    value
         * @param function function
         * @return BigDecimal
         * @since v5.0.0
         */
        static String string(BigDecimal value, Supplier<String> function) {
            if (isEmpty(value)) {
                return null;
            }
            return function.get();
        }

        /**
         * 处理函数式接口
         *
         * @param value    value
         * @param function function
         * @return BigDecimal
         * @since v5.0.0
         */
        static String string(String value, Supplier<String> function) {
            if (isEmpty(value)) {
                return null;
            }
            if (isNotParsable(value)) {
                throw new ApplicationException(RequestParamErrorEnum.PARAMETER_FORMAT_NOT_MATCH,
                        String.format("[%s] ", value) + DEFAULT_NUMBER_ERROR_MESSAGE);
            }
            return function.get();
        }
    }
}
