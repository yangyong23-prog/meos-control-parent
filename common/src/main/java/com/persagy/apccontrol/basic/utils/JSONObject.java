package com.persagy.apccontrol.basic.utils;

import cn.hutool.core.date.DateUtil;
import org.jspecify.annotations.Nullable;

import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Collection;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.Function;

/**
 * fastjson {@code JSONObject} 兼容实现（底层 Jackson 3，见 {@link JSON}）
 *
 * <p>按 fastjson 1.2.83 TypeUtils 的取值规则实现常用 getter。
 *
 * @author meos-control
 * @since 2026-11-30
 */
public class JSONObject extends JSON implements Map<String, Object>, Cloneable, java.io.Serializable {

    private static final long serialVersionUID = 1L;

    private final Map<String, Object> map;

    public JSONObject() {
        this.map = new LinkedHashMap<>();
    }

    public JSONObject(int initialCapacity) {
        this.map = new LinkedHashMap<>(Math.max(initialCapacity, 16));
    }

    public JSONObject(boolean ordered) {
        this.map = new LinkedHashMap<>();
    }

    public JSONObject(Map<String, Object> map) {
        this.map = map == null ? new LinkedHashMap<>() : map;
    }

    // ------------------------------------------------------------------ getter

    @Nullable
    public JSONObject getJSONObject(String key) {
        Object value = map.get(key);
        if (value instanceof JSONObject jsonObject) {
            return jsonObject;
        }
        if (value instanceof Map<?, ?>) {
            JSONObject wrapped = (JSONObject) wrap(value);
            map.put(key, wrapped);
            return wrapped;
        }
        if (value instanceof String text) {
            return parseObject(text);
        }
        return value == null ? null : (JSONObject) toJSON(value);
    }

    @Nullable
    public JSONArray getJSONArray(String key) {
        Object value = map.get(key);
        if (value instanceof JSONArray array) {
            return array;
        }
        if (value instanceof List<?> || value instanceof Collection<?>) {
            JSONArray wrapped = (JSONArray) wrap(value);
            map.put(key, wrapped);
            return wrapped;
        }
        if (value instanceof String text) {
            return parseArray(text);
        }
        return value == null ? null : (JSONArray) toJSON(value);
    }

    @Nullable
    public <T> T getObject(String key, Class<T> clazz) {
        return castTo(map.get(key), clazz);
    }

    @Nullable
    public <T> T getObject(String key, Type type) {
        return castTo(map.get(key), type);
    }

    @Nullable
    public String getString(String key) {
        Object value = map.get(key);
        return value == null ? null : value.toString();
    }

    @Nullable
    public Boolean getBoolean(String key) {
        return TypeCast.toBoolean(map.get(key));
    }

    public boolean getBooleanValue(String key) {
        Boolean value = getBoolean(key);
        return value != null && value;
    }

    @Nullable
    public Integer getInteger(String key) {
        Number number = TypeCast.toNumber(map.get(key));
        return number == null ? null : number.intValue();
    }

    public int getIntValue(String key) {
        Integer value = getInteger(key);
        return value == null ? 0 : value;
    }

    @Nullable
    public Long getLong(String key) {
        Number number = TypeCast.toNumber(map.get(key));
        return number == null ? null : number.longValue();
    }

    public long getLongValue(String key) {
        Long value = getLong(key);
        return value == null ? 0L : value;
    }

    @Nullable
    public Double getDouble(String key) {
        Number number = TypeCast.toNumber(map.get(key));
        return number == null ? null : number.doubleValue();
    }

    public double getDoubleValue(String key) {
        Double value = getDouble(key);
        return value == null ? 0D : value;
    }

    @Nullable
    public Float getFloat(String key) {
        Number number = TypeCast.toNumber(map.get(key));
        return number == null ? null : number.floatValue();
    }

    @Nullable
    public BigDecimal getBigDecimal(String key) {
        return TypeCast.toBigDecimal(map.get(key));
    }

    @Nullable
    public BigInteger getBigInteger(String key) {
        BigDecimal value = getBigDecimal(key);
        return value == null ? null : value.toBigInteger();
    }

    @Nullable
    public Date getDate(String key) {
        return TypeCast.toDate(map.get(key));
    }

    public JSONObject fluentPut(String key, Object value) {
        map.put(key, value);
        return this;
    }

    public JSONObject fluentPutAll(Map<? extends String, ?> m) {
        map.putAll(m);
        return this;
    }

    public JSONObject fluentRemove(Object key) {
        map.remove(key);
        return this;
    }

    @Nullable
    public <T> T toJavaObject(Class<T> clazz) {
        return castTo(this, clazz);
    }

    @Nullable
    public <T> T toJavaObject(Type type) {
        return castTo(this, type);
    }

    public Map<String, Object> getInnerMap() {
        return map;
    }

    // ------------------------------------------------------------------ Map 委托

    @Override
    public int size() {
        return map.size();
    }

    @Override
    public boolean isEmpty() {
        return map.isEmpty();
    }

    @Override
    public boolean containsKey(Object key) {
        return map.containsKey(key);
    }

    @Override
    public boolean containsValue(Object value) {
        return map.containsValue(value);
    }

    @Override
    public Object get(Object key) {
        return map.get(key);
    }

    @Override
    public Object put(String key, Object value) {
        return map.put(key, value);
    }

    @Override
    public Object remove(Object key) {
        return map.remove(key);
    }

    @Override
    public void putAll(Map<? extends String, ?> m) {
        map.putAll(m);
    }

    @Override
    public void clear() {
        map.clear();
    }

    @Override
    public Set<String> keySet() {
        return map.keySet();
    }

    @Override
    public Collection<Object> values() {
        return map.values();
    }

    @Override
    public Set<Entry<String, Object>> entrySet() {
        return map.entrySet();
    }

    @Override
    public Object getOrDefault(Object key, Object defaultValue) {
        return map.getOrDefault(key, defaultValue);
    }

    @Override
    public void forEach(BiConsumer<? super String, ? super Object> action) {
        map.forEach(action);
    }

    @Override
    public Object putIfAbsent(String key, Object value) {
        return map.putIfAbsent(key, value);
    }

    @Override
    public Object computeIfAbsent(String key, Function<? super String, ?> mappingFunction) {
        return map.computeIfAbsent(key, mappingFunction);
    }

    @Override
    public Object merge(String key, Object value, BiFunction<? super Object, ? super Object, ?> remappingFunction) {
        return map.merge(key, value, remappingFunction);
    }

    @Override
    public JSONObject clone() {
        return new JSONObject(new LinkedHashMap<>(map));
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof JSONObject other) {
            return map.equals(other.map);
        }
        return map.equals(obj);
    }

    @Override
    public int hashCode() {
        return map.hashCode();
    }

    /**
     * fastjson TypeUtils 的取值转换规则（只保留本服务用到的部分）
     */
    static final class TypeCast {

        private TypeCast() {
        }

        @Nullable
        static Number toNumber(@Nullable Object value) {
            if (value == null) {
                return null;
            }
            if (value instanceof Number number) {
                return number;
            }
            if (value instanceof Boolean bool) {
                return bool ? 1 : 0;
            }
            String text = value.toString().trim();
            if (text.isEmpty() || "null".equalsIgnoreCase(text) || "NULL".equals(text)) {
                return null;
            }
            if (text.indexOf(',') >= 0) {
                text = text.replace(",", "");
            }
            return new BigDecimal(text);
        }

        @Nullable
        static BigDecimal toBigDecimal(@Nullable Object value) {
            if (value == null) {
                return null;
            }
            if (value instanceof BigDecimal decimal) {
                return decimal;
            }
            if (value instanceof BigInteger integer) {
                return new BigDecimal(integer);
            }
            Number number = toNumber(value);
            return number == null ? null : new BigDecimal(number.toString());
        }

        @Nullable
        static Boolean toBoolean(@Nullable Object value) {
            if (value == null) {
                return null;
            }
            if (value instanceof Boolean bool) {
                return bool;
            }
            if (value instanceof Number number) {
                return number.intValue() == 1;
            }
            String text = value.toString().trim();
            if (text.isEmpty() || "null".equalsIgnoreCase(text)) {
                return null;
            }
            if ("true".equalsIgnoreCase(text) || "1".equals(text) || "Y".equalsIgnoreCase(text) || "T".equals(text)) {
                return Boolean.TRUE;
            }
            if ("false".equalsIgnoreCase(text) || "0".equals(text) || "N".equalsIgnoreCase(text) || "F".equals(text)) {
                return Boolean.FALSE;
            }
            throw new JSONException("can not cast to boolean, value : " + text);
        }

        @Nullable
        static Date toDate(@Nullable Object value) {
            if (value == null) {
                return null;
            }
            if (value instanceof Date date) {
                return date;
            }
            if (value instanceof Number number) {
                return new Date(number.longValue());
            }
            String text = value.toString().trim();
            if (text.isEmpty() || "null".equalsIgnoreCase(text)) {
                return null;
            }
            if (text.chars().allMatch(Character::isDigit)) {
                return new Date(Long.parseLong(text));
            }
            return DateUtil.parse(text);
        }
    }
}
