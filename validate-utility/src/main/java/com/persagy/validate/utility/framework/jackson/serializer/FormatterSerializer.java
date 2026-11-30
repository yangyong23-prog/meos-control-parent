package com.persagy.validate.utility.framework.jackson.serializer;

import com.persagy.validate.utility.annotation.jsr.NonNull;
import tools.jackson.core.JacksonException;
import tools.jackson.core.JsonGenerator;
import tools.jackson.databind.SerializationContext;
import tools.jackson.databind.ser.std.StdSerializer;

import java.time.format.DateTimeFormatter;
import java.time.temporal.TemporalAccessor;

/**
 * 按固定 {@link DateTimeFormatter} 输出字符串的时间序列化器（Jackson 3）
 *
 * <p>替代原 Jackson 2 版本的 CustomOffsetDateTimeSerializer / CustomOffsetTimeSerializer 等。
 *
 * @param <T> 时间类型
 * @author JiYinchuan
 * @since 1.6.2
 */
public class FormatterSerializer<T extends TemporalAccessor> extends StdSerializer<T> {

    private final DateTimeFormatter formatter;

    public FormatterSerializer(@NonNull Class<T> type, @NonNull DateTimeFormatter formatter) {
        super(type);
        this.formatter = formatter;
    }

    @Override
    public void serialize(T value, JsonGenerator gen, SerializationContext ctxt) throws JacksonException {
        gen.writeString(formatter.format(value));
    }
}
