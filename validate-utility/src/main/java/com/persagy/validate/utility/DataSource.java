package com.persagy.validate.utility;

import com.persagy.validate.utility.annotation.jsr.NonNull;
import com.persagy.validate.utility.annotation.jsr.Nullable;
import com.persagy.validate.utility.enumeration.base.BaseEnum;
import com.persagy.validate.utility.getter.*;
import com.persagy.validate.utility.pattern.DatePattern;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

/**
 * 数据源
 *
 * @author JiYinchuan
 * @since 1.1.0
 */
public class DataSource {

    /**
     * 数据源键值对
     */
    @SuppressWarnings("rawtypes")
    private final Map source;

    /**
     * 数据源的键
     */
    private final String key;

    /**
     * 构造器
     *
     * @param source 数据源键值对
     * @param key    数据源的键
     * @since 1.1.0
     */
    @SuppressWarnings("rawtypes")
    protected DataSource(@NonNull final Map source, @NonNull final String key) {
        this.source = source;
        this.key = key;
    }

    // ------------------------- Object -------------------------

    /**
     * {@link Object} 值获取提供者
     *
     * @param objectClass 对象类
     * @return 数据获取提供者
     * @since 1.1.0
     */
    public Provider<Object> objectVal(@NonNull final Class<Object> objectClass) {
        return new Provider<>(instance(), new ObjectGetter<>(objectClass));
    }

    // ------------------------- Object -------------------------

    // ------------------------- Boolean -------------------------

    /**
     * {@link Boolean} 值获取提供者
     *
     * @return 数据获取提供者
     * @since 1.1.0
     */
    public Provider<Boolean> booleanValue() {
        return new Provider<>(instance(), new BooleanGetter());
    }

    // ------------------------- Boolean -------------------------

    // ------------------------- String -------------------------

    /**
     * {@link String} 值获取提供者
     *
     * <p><b>Note: </b>默认将清空前后空字符</p>
     *
     * @return 数据获取提供者
     * @since 1.1.0
     */
    public Provider<String> stringValue() {
        return new Provider<>(instance(), new StringGetter());
    }

    /**
     * {@link String} 值获取提供者
     *
     * @param isTrim 是否清空前后空字符
     * @return 数据获取提供者
     * @since 1.1.0
     */
    public Provider<String> stringValue(final boolean isTrim) {
        return new Provider<>(instance(), new StringGetter(isTrim));
    }

    // ------------------------- String -------------------------

    // ------------------------- Integer -------------------------

    /**
     * {@link Integer} 值获取提供者
     *
     * @return 数据获取提供者
     * @since 1.1.0
     */
    public Provider<Integer> integerValue() {
        return new Provider<>(instance(), new IntegerGetter());
    }

    // ------------------------- Integer -------------------------

    // ------------------------- Long -------------------------

    /**
     * {@link Long} 值获取提供者
     *
     * @return 数据获取提供者
     * @since 1.1.0
     */
    public Provider<Long> longValue() {
        return new Provider<>(instance(), new LongGetter());
    }

    // ------------------------- Long -------------------------

    // ------------------------- BigDecimal -------------------------

    /**
     * {@link BigDecimal} 值获取提供者
     *
     * @return 数据获取提供者
     * @since 1.1.0
     */
    public Provider<BigDecimal> bigDecimalValue() {
        return new Provider<>(instance(), new BigDecimalGetter());
    }

    // ------------------------- BigDecimal -------------------------

    // ------------------------- Date -------------------------

    /**
     * {@link Date} 值获取提供者
     *
     * <p>默认时间格式为 {@link DatePattern#NORM_DATETIME_PATTERN}
     *
     * @return 数据获取提供者
     * @since 1.1.0
     */
    public Provider<Date> dateValue() {
        return new Provider<>(instance(), new DateGetter(DatePattern.NORM_DATETIME_PATTERN));
    }

    /**
     * {@link Date} 值获取提供者
     *
     * @param pattern 时间格式
     * @return 数据获取提供者
     * @since 1.1.0
     */
    public Provider<Date> dateValue(@NonNull final String pattern) {
        return new Provider<>(instance(), new DateGetter(pattern));
    }

    // ------------------------- Date -------------------------

    // ------------------------- LocalDateTime -------------------------

    /**
     * {@link LocalDateTime} 值获取提供者
     *
     * <p>默认时间格式为 {@link DatePattern#NORM_DATETIME_PATTERN}
     *
     * @return 数据获取提供者
     * @since 1.1.0
     */
    public Provider<LocalDateTime> localDateTimeValue() {
        return new Provider<>(instance(), new LocalDateTimeGetter(DatePattern.NORM_DATETIME_PATTERN));
    }

    /**
     * {@link LocalDateTime} 值获取提供者
     *
     * @param pattern 时间格式
     * @return 数据获取提供者
     * @since 1.1.0
     */
    public Provider<LocalDateTime> localDateTimeValue(@NonNull final String pattern) {
        return new Provider<>(instance(), new LocalDateTimeGetter(pattern));
    }

    // ------------------------- LocalDateTime -------------------------

    // ------------------------- LocalDate -------------------------

    /**
     * {@link LocalDate} 值获取提供者
     *
     * <p>默认时间格式为 {@link DatePattern#NORM_DATE_PATTERN}
     *
     * @return 数据获取提供者
     * @since 1.1.0
     */
    public Provider<LocalDate> localDateValue() {
        return new Provider<>(instance(), new LocalDateGetter(DatePattern.NORM_DATE_PATTERN));
    }

    /**
     * {@link LocalDate} 值获取提供者
     *
     * @param pattern 时间格式
     * @return 数据获取提供者
     * @since 1.1.0
     */
    public Provider<LocalDate> localDateValue(@NonNull final String pattern) {
        return new Provider<>(instance(), new LocalDateGetter(pattern));
    }

    // ------------------------- LocalDate -------------------------

    // ------------------------- LocalTime -------------------------

    /**
     * {@link LocalTime} 值获取提供者
     *
     * <p>默认时间格式为 {@link DatePattern#NORM_TIME_PATTERN}
     *
     * @return 数据获取提供者
     * @since 1.1.0
     */
    public Provider<LocalTime> localTimeValue() {
        return new Provider<>(instance(), new LocalTimeGetter(DatePattern.NORM_TIME_PATTERN));
    }

    /**
     * {@link LocalTime} 值获取提供者
     *
     * @param pattern 时间格式
     * @return 数据获取提供者
     * @since 1.1.0
     */
    public Provider<LocalTime> localTimeValue(@NonNull final String pattern) {
        return new Provider<>(instance(), new LocalTimeGetter(pattern));
    }

    // ------------------------- LocalTime -------------------------

    // ------------------------- Enum -------------------------

    /**
     * {@link BaseEnum} 值获取提供者
     *
     * @param enumClass 枚举类
     * @param <T>       {@link BaseEnum} 中的值类型
     * @param <R>       {@link BaseEnum} 枚举实现类型
     * @return 数据获取提供者
     * @since 1.1.0
     */
    public <T, R extends BaseEnum<T>> Provider<R> enumValue(@NonNull final Class<R> enumClass) {
        return new Provider<>(instance(), new BaseEnumGetter<>(enumClass));
    }

    /**
     * {@link Integer} 类型的 {@link Enum} 值获取提供者
     *
     * @param parseFunction 解析方法
     * @param <E>           普通枚举类型
     * @return 数据获取提供者
     * @since 1.1.0
     */
    public <E extends Enum<E>> Provider<E> enumIntegerValue(@NonNull final Function<Integer, E> parseFunction) {
        return new Provider<>(instance(), new EnumIntegerGetter<>(parseFunction));
    }

    /**
     * {@link String} 类型的 {@link Enum} 值获取提供者
     *
     * @param parseFunction 解析方法
     * @param <E>           普通枚举类型
     * @return 数据获取提供者
     * @since 1.1.0
     */
    public <E extends Enum<E>> Provider<E> enumStringValue(@NonNull final Function<String, E> parseFunction) {
        return new Provider<>(instance(), new EnumStringGetter<>(parseFunction));
    }

    // ------------------------- Enum -------------------------

    // ------------------------- Json -------------------------

    /**
     * JSON 值获取提供者
     *
     * @param objectClass 对象类型
     * @param <R>         解析的结果类型
     * @return 数据获取提供者
     * @since 1.1.0
     */
    public <R> Provider<R> jsonValue(@NonNull final Class<R> objectClass) {
        return new Provider<>(instance(), new JsonGetter<>(objectClass));
    }

    // ------------------------- Json -------------------------

    // ------------------------- List -------------------------

    /**
     * {@link List} 值获取提供者
     *
     * <p><b>Note: </b>默认将会过滤掉空值</p>
     *
     * @param itemClass 集合内部元素类型
     * @param <E>       解析的集合内部元素类型
     * @return 数据获取提供者
     * @since 1.1.0
     */
    public <E> Provider<List<E>> listValue(@NonNull final Class<E> itemClass) {
        return new Provider<>(instance(), new ListGetter<>(itemClass));
    }

    /**
     * {@link List} 值获取提供者
     *
     * <p><b>Note: </b>默认将会过滤掉空值</p>
     *
     * @param itemClass 集合内部元素类
     * @param isSplit   源对象是否为单个字符串分割, 默认分割字符串为 {@link ListGetter#DEFAULT_SPLIT_STRING}
     * @param <E>       解析的集合内部元素类型
     * @return 数据获取提供者
     * @since 1.1.0
     */
    public <E> Provider<List<E>> listValue(@NonNull final Class<E> itemClass, final boolean isSplit) {
        return new Provider<>(instance(), new ListGetter<>(itemClass, isSplit));
    }

    /**
     * {@link List} 值获取提供者
     *
     * <p><b>Note: </b>默认将会过滤掉空值</p>
     *
     * @param itemClass   集合内部元素类
     * @param isSplit     源对象是否为单个字符串分割
     * @param splitString 分割字符串, 默认值为 {@link ListGetter#DEFAULT_SPLIT_STRING}
     * @param <E>         解析的集合内部元素类型
     * @return 数据获取提供者
     * @since 1.1.0
     */
    public <E> Provider<List<E>> listValue(@NonNull final Class<E> itemClass,
                                           final boolean isSplit, @Nullable final String splitString) {
        return new Provider<>(instance(), new ListGetter<>(itemClass, isSplit, splitString));
    }

    /**
     * {@link List} 值获取提供者
     *
     * @param isFilterEmpty 是否过滤空值
     * @param itemClass     集合内部元素类
     * @param <E>           解析的集合内部元素类型
     * @return 数据获取提供者
     * @since 1.1.0
     */
    public <E> Provider<List<E>> listValue(final boolean isFilterEmpty, @NonNull Class<E> itemClass) {
        return new Provider<>(instance(), new ListGetter<>(isFilterEmpty, itemClass));
    }

    /**
     * {@link List} 值获取提供者
     *
     * @param isFilterEmpty 是否过滤空值
     * @param itemClass     集合内部元素类
     * @param isSplit       源对象是否为单个字符串分割, 默认分割字符串为 {@link ListGetter#DEFAULT_SPLIT_STRING}
     * @param <E>           解析的集合内部元素类型
     * @return 数据获取提供者
     * @since 1.1.0
     */
    public <E> Provider<List<E>> listValue(final boolean isFilterEmpty, @NonNull final Class<E> itemClass,
                                           final boolean isSplit) {
        return new Provider<>(instance(), new ListGetter<>(isFilterEmpty, itemClass, isSplit));
    }

    /**
     * {@link List} 值获取提供者
     *
     * @param isFilterEmpty 是否过滤空值
     * @param itemClass     集合内部元素类
     * @param isSplit       源对象是否为单个字符串分割
     * @param splitString   分割字符串, 默认值为 {@link ListGetter#DEFAULT_SPLIT_STRING}
     * @param <E>           解析的集合内部元素类型
     * @return 数据获取提供者
     * @since 1.1.0
     */
    public <E> Provider<List<E>> listValue(final boolean isFilterEmpty, @NonNull final Class<E> itemClass,
                                           final boolean isSplit, @Nullable final String splitString) {
        return new Provider<>(instance(), new ListGetter<>(isFilterEmpty, itemClass, isSplit, splitString));
    }

    // ------------------------- List -------------------------

    /**
     * {@link Map} 值获取提供者
     *
     * @param valueClass 集合内部元素类
     * @param <V>        键值对中的值类型
     * @return 数据获取提供者
     * @since 1.1.0
     */
    public <V> Provider<Map<String, V>> mapValue(@NonNull final Class<V> valueClass) {
        return new Provider<>(instance(), new MapGetter<>(valueClass));
    }

    // ------------------------- List -------------------------

    /**
     * 获取当前类的实例
     *
     * @return 当前类的实例
     * @since 1.1.0
     */
    private DataSource instance() {
        return new DataSource(this.getSource(), this.getKey());
    }

    @SuppressWarnings("rawtypes")
    public Map getSource() {
        return source;
    }

    public String getKey() {
        return key;
    }
}
