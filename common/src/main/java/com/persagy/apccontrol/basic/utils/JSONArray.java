package com.persagy.apccontrol.basic.utils;

import org.jspecify.annotations.Nullable;

import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.RandomAccess;

/**
 * fastjson {@code JSONArray} 兼容实现（底层 Jackson 3，见 {@link JSON}）
 *
 * @author meos-control
 * @since 2026-11-30
 */
public class JSONArray extends JSON implements List<Object>, Cloneable, RandomAccess, java.io.Serializable {

    private static final long serialVersionUID = 1L;

    private final List<Object> list;

    public JSONArray() {
        this.list = new ArrayList<>();
    }

    public JSONArray(int initialCapacity) {
        this.list = new ArrayList<>(initialCapacity);
    }

    public JSONArray(List<Object> list) {
        this.list = list == null ? new ArrayList<>() : list;
    }

    // ------------------------------------------------------------------ getter

    @Nullable
    public JSONObject getJSONObject(int index) {
        Object value = list.get(index);
        if (value instanceof JSONObject jsonObject) {
            return jsonObject;
        }
        if (value instanceof Map<?, ?>) {
            JSONObject wrapped = (JSONObject) wrap(value);
            list.set(index, wrapped);
            return wrapped;
        }
        if (value instanceof String text) {
            return parseObject(text);
        }
        return value == null ? null : (JSONObject) toJSON(value);
    }

    @Nullable
    public JSONArray getJSONArray(int index) {
        Object value = list.get(index);
        if (value instanceof JSONArray array) {
            return array;
        }
        if (value instanceof Collection<?>) {
            JSONArray wrapped = (JSONArray) wrap(value);
            list.set(index, wrapped);
            return wrapped;
        }
        if (value instanceof String text) {
            return parseArray(text);
        }
        return value == null ? null : (JSONArray) toJSON(value);
    }

    @Nullable
    public <T> T getObject(int index, Class<T> clazz) {
        return castTo(list.get(index), clazz);
    }

    @Nullable
    public String getString(int index) {
        Object value = list.get(index);
        return value == null ? null : value.toString();
    }

    @Nullable
    public Integer getInteger(int index) {
        Number number = JSONObject.TypeCast.toNumber(list.get(index));
        return number == null ? null : number.intValue();
    }

    public int getIntValue(int index) {
        Integer value = getInteger(index);
        return value == null ? 0 : value;
    }

    @Nullable
    public Long getLong(int index) {
        Number number = JSONObject.TypeCast.toNumber(list.get(index));
        return number == null ? null : number.longValue();
    }

    @Nullable
    public Double getDouble(int index) {
        Number number = JSONObject.TypeCast.toNumber(list.get(index));
        return number == null ? null : number.doubleValue();
    }

    @Nullable
    public BigDecimal getBigDecimal(int index) {
        return JSONObject.TypeCast.toBigDecimal(list.get(index));
    }

    @Nullable
    public Boolean getBoolean(int index) {
        return JSONObject.TypeCast.toBoolean(list.get(index));
    }

    @Nullable
    public Date getDate(int index) {
        return JSONObject.TypeCast.toDate(list.get(index));
    }

    /**
     * 转换为指定元素类型的列表
     */
    public <T> List<T> toJavaList(Class<T> clazz) {
        List<T> result = new ArrayList<>(list.size());
        for (Object item : list) {
            result.add(castTo(item, clazz));
        }
        return result;
    }

    @Nullable
    public <T> T toJavaObject(Type type) {
        return castTo(this, type);
    }

    public JSONArray fluentAdd(Object e) {
        list.add(e);
        return this;
    }

    // ------------------------------------------------------------------ List 委托

    @Override
    public int size() {
        return list.size();
    }

    @Override
    public boolean isEmpty() {
        return list.isEmpty();
    }

    @Override
    public boolean contains(Object o) {
        return list.contains(o);
    }

    @Override
    public Iterator<Object> iterator() {
        return list.iterator();
    }

    @Override
    public Object[] toArray() {
        return list.toArray();
    }

    @Override
    public <T> T[] toArray(T[] a) {
        return list.toArray(a);
    }

    @Override
    public boolean add(Object e) {
        return list.add(e);
    }

    @Override
    public boolean remove(Object o) {
        return list.remove(o);
    }

    @Override
    public boolean containsAll(Collection<?> c) {
        return list.containsAll(c);
    }

    @Override
    public boolean addAll(Collection<?> c) {
        return list.addAll(c);
    }

    @Override
    public boolean addAll(int index, Collection<?> c) {
        return list.addAll(index, c);
    }

    @Override
    public boolean removeAll(Collection<?> c) {
        return list.removeAll(c);
    }

    @Override
    public boolean retainAll(Collection<?> c) {
        return list.retainAll(c);
    }

    @Override
    public void clear() {
        list.clear();
    }

    @Override
    public Object get(int index) {
        return list.get(index);
    }

    @Override
    public Object set(int index, Object element) {
        return list.set(index, element);
    }

    @Override
    public void add(int index, Object element) {
        list.add(index, element);
    }

    @Override
    public Object remove(int index) {
        return list.remove(index);
    }

    @Override
    public int indexOf(Object o) {
        return list.indexOf(o);
    }

    @Override
    public int lastIndexOf(Object o) {
        return list.lastIndexOf(o);
    }

    @Override
    public ListIterator<Object> listIterator() {
        return list.listIterator();
    }

    @Override
    public ListIterator<Object> listIterator(int index) {
        return list.listIterator(index);
    }

    @Override
    public List<Object> subList(int fromIndex, int toIndex) {
        return list.subList(fromIndex, toIndex);
    }

    @Override
    public JSONArray clone() {
        return new JSONArray(new ArrayList<>(list));
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof JSONArray other) {
            return list.equals(other.list);
        }
        return list.equals(obj);
    }

    @Override
    public int hashCode() {
        return list.hashCode();
    }
}
