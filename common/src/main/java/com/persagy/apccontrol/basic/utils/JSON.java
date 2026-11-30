package com.persagy.apccontrol.basic.utils;

import cn.hutool.core.date.DateUtil;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.persagy.validate.utility.pattern.DatePattern;
import org.jspecify.annotations.Nullable;
import tools.jackson.core.JacksonException;
import tools.jackson.core.JsonGenerator;
import tools.jackson.core.JsonParser;
import tools.jackson.core.JsonToken;
import tools.jackson.core.json.JsonReadFeature;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.DeserializationContext;
import tools.jackson.databind.DeserializationFeature;
import tools.jackson.databind.JavaType;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.MapperFeature;
import tools.jackson.databind.SerializationContext;
import tools.jackson.databind.cfg.DateTimeFeature;
import tools.jackson.databind.deser.std.StdDeserializer;
import tools.jackson.databind.json.JsonMapper;
import tools.jackson.databind.module.SimpleModule;
import tools.jackson.databind.node.ArrayNode;
import tools.jackson.databind.node.ObjectNode;
import tools.jackson.databind.ser.std.StdSerializer;
import tools.jackson.databind.ser.std.ToStringSerializer;

import java.lang.reflect.Type;
import java.math.BigInteger;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.time.temporal.TemporalAccessor;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;
import java.util.function.Function;

/**
 * fastjson 1.x 兼容层（底层为 Jackson 3）
 *
 * <p>ys-cloud 禁止 fastjson。为了把 200 多处 {@code JSON / JSONObject / JSONArray} 用法平移到 Jackson 3，
 * 这里按 fastjson 1.2.83 在本服务中的实际行为提供同名 API：
 * <ul>
 *     <li>序列化：忽略 null 字段；{@code Long}/{@code BigInteger} 输出为字符串（原 validate-utility 全局注册的规则）；
 *     {@code LocalDateTime} 等按 {@link DatePattern} 输出；{@code Date} 输出毫秒时间戳。</li>
 *     <li>反序列化：忽略未知字段、字段名大小写不敏感、允许单引号与不带引号的字段名、空字符串视为 null；
 *     时间类型同时接受毫秒数与常见字符串格式。</li>
 *     <li>解析出的嵌套对象 / 数组分别是 {@link JSONObject} / {@link JSONArray}，与 fastjson 一致。</li>
 * </ul>
 * <p>不再兼容的部分：fastjson 的下划线 / 驼峰模糊匹配、{@code @JSONField}（已改为 Jackson 注解）。
 * 新代码请直接使用 Jackson 3 或框架的 {@code JsonUtils}。
 *
 * @author meos-control
 * @since 2026-11-30
 */
public abstract class JSON {

    /**
     * 兼容层专用 JsonMapper
     */
    static final JsonMapper MAPPER = buildMapper();

    protected JSON() {
    }

    private static JsonMapper buildMapper() {
        SimpleModule module = new SimpleModule("fastjson-compat");
        module.addSerializer(Long.class, ToStringSerializer.instance);
        module.addSerializer(BigInteger.class, ToStringSerializer.instance);
        module.addSerializer(LocalDateTime.class, new PatternSerializer<>(LocalDateTime.class, DatePattern.NORM_DATETIME_FORMATTER));
        module.addSerializer(LocalDate.class, new PatternSerializer<>(LocalDate.class, DatePattern.NORM_DATE_FORMATTER));
        module.addSerializer(LocalTime.class, new PatternSerializer<>(LocalTime.class, DatePattern.NORM_TIME_FORMATTER));
        module.addSerializer(JSONSerializable.class, new StdSerializer<JSONSerializable>(JSONSerializable.class) {
            @Override
            public void serialize(JSONSerializable value, JsonGenerator gen, SerializationContext ctxt) throws JacksonException {
                ctxt.writeValue(gen, value.toJSONValue());
            }
        });
        module.addDeserializer(Date.class, new LenientDeserializer<>(Date.class, ms -> new Date(ms), text -> DateUtil.parse(text)));
        module.addDeserializer(LocalDateTime.class, new LenientDeserializer<>(LocalDateTime.class,
                ms -> LocalDateTime.ofInstant(Instant.ofEpochMilli(ms), ZoneId.systemDefault()),
                text -> DateUtil.parse(text).toLocalDateTime()));
        module.addDeserializer(LocalDate.class, new LenientDeserializer<>(LocalDate.class,
                ms -> LocalDateTime.ofInstant(Instant.ofEpochMilli(ms), ZoneId.systemDefault()).toLocalDate(),
                text -> DateUtil.parse(text).toLocalDateTime().toLocalDate()));
        module.addDeserializer(JSONObject.class, new StdDeserializer<JSONObject>(JSONObject.class) {
            @Override
            public JSONObject deserialize(JsonParser p, DeserializationContext ctxt) throws JacksonException {
                JsonNode node = ctxt.readTree(p);
                return node.isObject() ? (JSONObject) fromNode(node) : null;
            }
        });
        module.addDeserializer(JSONArray.class, new StdDeserializer<JSONArray>(JSONArray.class) {
            @Override
            public JSONArray deserialize(JsonParser p, DeserializationContext ctxt) throws JacksonException {
                JsonNode node = ctxt.readTree(p);
                return node.isArray() ? (JSONArray) fromNode(node) : null;
            }
        });
        // Jackson 3 默认值（不剥离 BigDecimal 尾零等）更接近 fastjson，这里不用 builderWithJackson2Defaults
        return JsonMapper.builder()
                .disable(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES)
                .disable(DeserializationFeature.FAIL_ON_NULL_FOR_PRIMITIVES)
                .enable(DeserializationFeature.ACCEPT_EMPTY_STRING_AS_NULL_OBJECT)
                .enable(DeserializationFeature.ACCEPT_SINGLE_VALUE_AS_ARRAY)
                .enable(MapperFeature.ACCEPT_CASE_INSENSITIVE_PROPERTIES)
                .enable(JsonReadFeature.ALLOW_SINGLE_QUOTES)
                .enable(JsonReadFeature.ALLOW_UNQUOTED_PROPERTY_NAMES)
                .enable(JsonReadFeature.ALLOW_TRAILING_COMMA)
                .enable(DateTimeFeature.WRITE_DATES_AS_TIMESTAMPS)
                .defaultTimeZone(TimeZone.getDefault())
                .changeDefaultPropertyInclusion(v -> JsonInclude.Value.construct(JsonInclude.Include.NON_NULL, JsonInclude.Include.NON_NULL))
                .addModule(module)
                .build();
    }

    // ------------------------------------------------------------------ 序列化

    /**
     * 对象转 JSON 字符串（null 返回 "null"，与 fastjson 一致）
     */
    public static String toJSONString(@Nullable Object object) {
        if (object instanceof String s) {
            return MAPPER.writeValueAsString(s);
        }
        return MAPPER.writeValueAsString(object);
    }

    /**
     * 对象转 JSON 字节（UTF-8）
     */
    public static byte[] toJSONBytes(@Nullable Object object) {
        return toJSONString(object).getBytes(StandardCharsets.UTF_8);
    }

    /**
     * 对象转 {@link JSONObject} / {@link JSONArray}；简单类型原样返回
     */
    @Nullable
    public static Object toJSON(@Nullable Object object) {
        if (object == null || object instanceof JSON) {
            return object;
        }
        JsonNode node = MAPPER.valueToTree(object);
        return node.isContainer() ? fromNode(node) : object;
    }

    // ------------------------------------------------------------------ 解析

    /**
     * 解析为任意 JSON 值：对象得 {@link JSONObject}，数组得 {@link JSONArray}
     */
    @Nullable
    public static Object parse(@Nullable String text) {
        if (isBlank(text)) {
            return null;
        }
        return fromNode(MAPPER.readTree(text));
    }

    /**
     * 解析为 {@link JSONObject}
     */
    @Nullable
    public static JSONObject parseObject(@Nullable String text) {
        if (isBlank(text)) {
            return null;
        }
        JsonNode node = MAPPER.readTree(text);
        Object value = fromNode(node);
        if (value instanceof JSONObject jsonObject) {
            return jsonObject;
        }
        throw new JSONException("can not cast to JSONObject: " + text);
    }

    /**
     * 解析为指定类型
     */
    @Nullable
    public static <T> T parseObject(@Nullable String text, Class<T> clazz) {
        if (isBlank(text)) {
            return null;
        }
        if (clazz == JSONObject.class || clazz == JSONArray.class || clazz == Object.class) {
            return clazz.cast(fromNode(MAPPER.readTree(text)));
        }
        return MAPPER.readValue(text, clazz);
    }

    /**
     * 解析为泛型类型
     */
    @Nullable
    public static <T> T parseObject(@Nullable String text, Type type) {
        if (isBlank(text)) {
            return null;
        }
        JavaType javaType = MAPPER.getTypeFactory().constructType(type);
        return MAPPER.readValue(text, javaType);
    }

    /**
     * 解析为泛型类型
     */
    @Nullable
    public static <T> T parseObject(@Nullable String text, TypeReference<T> typeReference) {
        if (isBlank(text)) {
            return null;
        }
        return MAPPER.readValue(text, typeReference);
    }

    /**
     * 解析为 {@link JSONArray}
     */
    @Nullable
    public static JSONArray parseArray(@Nullable String text) {
        if (isBlank(text)) {
            return null;
        }
        Object value = fromNode(MAPPER.readTree(text));
        if (value instanceof JSONArray array) {
            return array;
        }
        throw new JSONException("can not cast to JSONArray: " + text);
    }

    /**
     * 解析为指定元素类型的列表
     */
    @Nullable
    public static <T> List<T> parseArray(@Nullable String text, Class<T> clazz) {
        if (isBlank(text)) {
            return null;
        }
        JavaType listType = MAPPER.getTypeFactory().constructCollectionType(ArrayList.class, clazz);
        return MAPPER.readValue(text, listType);
    }

    /**
     * 将 JSON 结构（Map / List / JSONObject）转换为 Java 对象
     */
    @Nullable
    public static <T> T toJavaObject(@Nullable Object json, Class<T> clazz) {
        return castTo(json, clazz);
    }

    /**
     * 当前对象转 JSON 字符串
     */
    public String toJSONString() {
        return toJSONString(this);
    }

    @Override
    public String toString() {
        return toJSONString();
    }

    // ------------------------------------------------------------------ 内部工具

    static boolean isBlank(@Nullable String text) {
        return text == null || text.isBlank();
    }

    /**
     * 任意值转换为目标类型（已是目标类型则直接返回）
     */
    @Nullable
    @SuppressWarnings("unchecked")
    static <T> T castTo(@Nullable Object value, Class<T> clazz) {
        if (value == null) {
            return null;
        }
        if (clazz.isInstance(value)) {
            return (T) value;
        }
        if (value instanceof String text) {
            if (clazz == JSONObject.class) {
                return (T) parseObject(text);
            }
            if (clazz == JSONArray.class) {
                return (T) parseArray(text);
            }
            String trimmed = text.trim();
            if (!trimmed.startsWith("{") && !trimmed.startsWith("[") && !trimmed.startsWith("\"")) {
                return MAPPER.convertValue(text, clazz);
            }
            return MAPPER.readValue(text, clazz);
        }
        if (clazz == JSONObject.class || clazz == JSONArray.class) {
            return (T) toJSON(value);
        }
        return MAPPER.convertValue(value, clazz);
    }

    /**
     * 任意值转换为目标泛型类型
     */
    @Nullable
    static <T> T castTo(@Nullable Object value, Type type) {
        if (value == null) {
            return null;
        }
        JavaType javaType = MAPPER.getTypeFactory().constructType(type);
        if (value instanceof String text) {
            return MAPPER.readValue(text, javaType);
        }
        return MAPPER.convertValue(value, javaType);
    }

    /**
     * JsonNode 递归转为 JSONObject / JSONArray / Java 基本值
     */
    @Nullable
    static Object fromNode(@Nullable JsonNode node) {
        if (node == null || node.isNull() || node.isMissingNode()) {
            return null;
        }
        if (node instanceof ObjectNode objectNode) {
            JSONObject object = new JSONObject(objectNode.size());
            for (Map.Entry<String, JsonNode> entry : objectNode.properties()) {
                object.put(entry.getKey(), fromNode(entry.getValue()));
            }
            return object;
        }
        if (node instanceof ArrayNode arrayNode) {
            JSONArray array = new JSONArray(arrayNode.size());
            for (JsonNode item : arrayNode) {
                array.add(fromNode(item));
            }
            return array;
        }
        if (node.isString()) {
            return node.asString();
        }
        if (node.isBoolean()) {
            return node.booleanValue();
        }
        if (node.isIntegralNumber()) {
            if (node.canConvertToInt()) {
                return node.intValue();
            }
            if (node.canConvertToLong()) {
                return node.longValue();
            }
            return node.bigIntegerValue();
        }
        if (node.isNumber()) {
            return node.decimalValue();
        }
        return MAPPER.convertValue(node, Object.class);
    }

    /**
     * 包装 Map / Collection 为 JSONObject / JSONArray（不复制已有的兼容对象）
     */
    @SuppressWarnings("unchecked")
    static Object wrap(@Nullable Object value) {
        if (value instanceof JSON || value == null) {
            return value;
        }
        if (value instanceof Map<?, ?> map) {
            return new JSONObject((Map<String, Object>) map);
        }
        if (value instanceof Collection<?> collection) {
            return new JSONArray(new ArrayList<>(collection));
        }
        return value;
    }

    /**
     * 按 DateTimeFormatter 输出的时间序列化器
     */
    static final class PatternSerializer<T extends TemporalAccessor> extends StdSerializer<T> {

        private final DateTimeFormatter formatter;

        PatternSerializer(Class<T> type, DateTimeFormatter formatter) {
            super(type);
            this.formatter = formatter;
        }

        @Override
        public void serialize(T value, JsonGenerator gen, SerializationContext ctxt) throws JacksonException {
            gen.writeString(formatter.format(value));
        }
    }

    /**
     * 宽松的时间反序列化器：接受毫秒数和常见字符串格式（与 fastjson 行为接近）
     */
    static final class LenientDeserializer<T> extends StdDeserializer<T> {

        private final Function<Long, T> fromMillis;

        private final Function<String, T> fromText;

        LenientDeserializer(Class<T> type, Function<Long, T> fromMillis, Function<String, T> fromText) {
            super(type);
            this.fromMillis = fromMillis;
            this.fromText = fromText;
        }

        @Override
        @SuppressWarnings("unchecked")
        public T deserialize(JsonParser p, DeserializationContext ctxt) throws JacksonException {
            if (p.hasToken(JsonToken.VALUE_NUMBER_INT)) {
                return fromMillis.apply(p.getLongValue());
            }
            if (p.hasToken(JsonToken.VALUE_STRING)) {
                String text = p.getString().trim();
                if (text.isEmpty()) {
                    return null;
                }
                if (text.chars().allMatch(Character::isDigit)) {
                    return fromMillis.apply(Long.parseLong(text));
                }
                try {
                    return fromText.apply(text);
                } catch (RuntimeException e) {
                    return (T) ctxt.handleWeirdStringValue(handledType(), text, e.getMessage());
                }
            }
            return (T) ctxt.handleUnexpectedToken(getValueType(ctxt), p);
        }
    }
}
