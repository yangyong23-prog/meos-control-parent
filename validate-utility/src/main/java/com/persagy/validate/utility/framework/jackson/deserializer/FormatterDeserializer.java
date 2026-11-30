package com.persagy.validate.utility.framework.jackson.deserializer;

import com.persagy.validate.utility.annotation.jsr.NonNull;
import tools.jackson.core.JacksonException;
import tools.jackson.core.JsonParser;
import tools.jackson.core.JsonToken;
import tools.jackson.databind.DeserializationContext;
import tools.jackson.databind.deser.std.StdDeserializer;

import java.time.DateTimeException;
import java.time.format.DateTimeFormatter;
import java.time.temporal.TemporalQuery;

/**
 * 按固定 {@link DateTimeFormatter} 解析字符串的时间反序列化器（Jackson 3）
 *
 * <p>替代原 Jackson 2 版本的 CustomOffsetDateTimeDeserializer / CustomZonedDateTimeDeserializer 等。
 * 空字符串返回 {@code null}，与原实现在宽松模式下的行为一致。
 *
 * @param <T> 时间类型
 * @author JiYinchuan
 * @since 1.6.2
 */
public class FormatterDeserializer<T> extends StdDeserializer<T> {

    private final DateTimeFormatter formatter;

    private final TemporalQuery<T> query;

    public FormatterDeserializer(@NonNull Class<T> type, @NonNull DateTimeFormatter formatter,
                                 @NonNull TemporalQuery<T> query) {
        super(type);
        this.formatter = formatter;
        this.query = query;
    }

    @Override
    @SuppressWarnings("unchecked")
    public T deserialize(JsonParser p, DeserializationContext ctxt) throws JacksonException {
        if (p.hasToken(JsonToken.VALUE_STRING)) {
            String text = p.getString().trim();
            if (text.isEmpty()) {
                return null;
            }
            try {
                return formatter.parse(text, query);
            } catch (DateTimeException e) {
                return (T) ctxt.handleWeirdStringValue(handledType(), text, e.getMessage());
            }
        }
        if (p.hasToken(JsonToken.VALUE_EMBEDDED_OBJECT)) {
            return (T) p.getEmbeddedObject();
        }
        return (T) ctxt.handleUnexpectedToken(getValueType(ctxt), p);
    }
}
