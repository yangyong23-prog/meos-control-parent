package com.persagy.validate.utility.framework.jackson.serializer;

import com.persagy.validate.utility.annotation.NumberToScaleString;
import org.apache.commons.lang3.math.NumberUtils;
import tools.jackson.core.JacksonException;
import tools.jackson.core.JsonGenerator;
import tools.jackson.databind.BeanProperty;
import tools.jackson.databind.SerializationContext;
import tools.jackson.databind.ValueSerializer;
import tools.jackson.databind.ser.std.StdSerializer;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Objects;
import java.util.function.Function;

/**
 * 自定义数字转带小数位字符串序列化器（Jackson 3 版）。
 *
 * <p>原实现基于 Jackson 2 的 {@code JsonSerializer}/{@code ContextualSerializer}；
 * Jackson 3 移除 {@code ContextualSerializer}，上下文处理改为覆盖
 * {@code ValueSerializer#createContextual(SerializationContext, BeanProperty)}。</p>
 *
 * @author JiYinchuan
 * @see NumberToScaleString @NumberToScaleString
 * @since 1.5.0
 */
public class NumberToScaleStringSerializer extends StdSerializer<Object> implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 未知异常错误信息
     */
    private static final String UNKNOWN_ERROR_MESSAGE = "自定义数字转带小数位字符串未知异常";

    /**
     * 数字类型转为带小数位的字符串注解
     */
    private NumberToScaleString toScaleStringAnno;

    public NumberToScaleStringSerializer() {
        super(Object.class, false);
    }

    @Override
    public void serialize(Object object, JsonGenerator jsonGenerator, SerializationContext ctxt) throws JacksonException {
        if (object instanceof Number) {
            Number number = (Number) object;
            if (object instanceof BigDecimal) {
                jsonGenerator.writeString(toScaleString((BigDecimal) number));
            } else if (object instanceof BigInteger) {
                jsonGenerator.writeString(toScaleString(new BigDecimal((BigInteger) number)));
            } else if (object instanceof Long) {
                jsonGenerator.writeString(toScaleString(BigDecimal.valueOf(number.longValue())));
            } else if (object instanceof Double) {
                jsonGenerator.writeString(toScaleString(BigDecimal.valueOf(number.doubleValue())));
            } else if (object instanceof Float) {
                jsonGenerator.writeString(toScaleString(BigDecimal.valueOf(number.floatValue())));
            } else if (object instanceof Integer || object instanceof Byte || number instanceof Short) {
                jsonGenerator.writeString(toScaleString(BigDecimal.valueOf(number.intValue())));
            } else {
                jsonGenerator.writeString(toScaleString(new BigDecimal(number.toString())));
            }
        } else if (object instanceof String) {
            String string = (String) object;
            if (!NumberUtils.isParsable(string)) {
                throw new RuntimeException(String.format("[%s] 不是一个有效的数字", object));
            }
            jsonGenerator.writeString(toScaleString(new BigDecimal(string)));
        } else {
            throw new RuntimeException(String.format("[%s] 不可标记在非数字类型上", "@NumberToStringScale"));
        }
    }

    @Override
    public ValueSerializer<?> createContextual(SerializationContext ctxt, BeanProperty property) {
        // 从字段注解读取小数位配置，供 serialize 阶段使用
        NumberToScaleString numberToScaleStringAnno = property.getAnnotation(NumberToScaleString.class);
        if (Objects.nonNull(numberToScaleStringAnno)) {
            this.toScaleStringAnno = numberToScaleStringAnno;
        } else {
            throw new RuntimeException(UNKNOWN_ERROR_MESSAGE);
        }
        return this;
    }

    /**
     * 格式化输出字符串
     *
     * @param originalValue 原始值
     * @return 格式化后的字符串
     * @since 1.5.0
     */
    private String toScaleString(BigDecimal originalValue) {
        return executeNutNullNumberToScaleStringAnno(anno ->
                originalValue.setScale(anno.scale(), anno.roundingMode()).toPlainString());
    }

    /**
     * 执行 {@link NumberToScaleString} 注解非空函数式接口
     *
     * @param predicate 函数式接口
     * @since 1.5.0
     */
    private String executeNutNullNumberToScaleStringAnno(Function<NumberToScaleString, String> predicate) {
        if (Objects.nonNull(toScaleStringAnno)) {
            return predicate.apply(toScaleStringAnno);
        } else {
            throw new RuntimeException(UNKNOWN_ERROR_MESSAGE);
        }
    }
}
