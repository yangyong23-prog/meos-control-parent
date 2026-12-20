package com.persagy.validate.utility.framework.jackson.serializer;

import tools.jackson.core.JsonGenerator;
import tools.jackson.databind.SerializationContext;
import tools.jackson.databind.ser.std.StdSerializer;
import com.persagy.validate.utility.enumeration.base.BaseEnum;

import tools.jackson.core.JacksonException;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Objects;

/**
 * 自定义数字转带小数位字符串序列化器
 *
 * @author JiYinchuan
 * @since 1.5.0
 */
public class BaseEnumSerializer extends StdSerializer<BaseEnum<Object>> implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 构造器
     *
     * @since 1.5.0
     */
    public BaseEnumSerializer() {
        super(BaseEnum.class, false);
    }

    @Override
    public void serialize(
            BaseEnum<Object> object, JsonGenerator jsonGenerator,
            SerializationContext serializationContext) throws JacksonException {
        if (Objects.isNull(object.value())) {
            jsonGenerator.writeNull();
            return;
        }
        Object value = object.value();
        if (value instanceof String) {
            jsonGenerator.writeString((String) value);
            return;
        }
        if (value instanceof Integer) {
            jsonGenerator.writeNumber((Integer) value);
            return;
        }
        if (value instanceof Long) {
            jsonGenerator.writeNumber((Long) value);
            return;
        }
        if (value instanceof Boolean) {
            jsonGenerator.writeBoolean((Boolean) value);
            return;
        }
        if (value instanceof BigDecimal) {
            jsonGenerator.writeNumber((BigDecimal) value);
            return;
        }
        if (value instanceof BigInteger) {
            jsonGenerator.writeNumber((BigInteger) value);
            return;
        }
        if (value instanceof Double) {
            jsonGenerator.writeNumber((Double) value);
            return;
        }
        if (value instanceof Float) {
            jsonGenerator.writeNumber((Float) value);
            return;
        }
        if (value instanceof Short) {
            jsonGenerator.writeNumber((Short) value);
            return;
        }
        jsonGenerator.writeString(object.toString());
    }
}
