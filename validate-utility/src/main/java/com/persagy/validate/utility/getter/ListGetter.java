package com.persagy.validate.utility.getter;

import com.persagy.validate.utility.Condition;
import com.persagy.validate.utility.annotation.jsr.NonNull;
import com.persagy.validate.utility.annotation.jsr.Nullable;
import com.persagy.validate.utility.exception.client.RequestParamException;
import com.persagy.validate.utility.parser.BaseParser;
import com.persagy.validate.utility.parser.ListParser;
import com.persagy.validate.utility.util.CollectionUtils;
import com.persagy.validate.utility.util.StringUtils;

import java.util.List;
import java.util.Map;

/**
 * {@code List} 值获取
 *
 * @param <E> 解析的集合内部元素类型
 * @author JiYinchuan
 * @since 1.1.0
 */
@SuppressWarnings("rawtypes")
public class ListGetter<E> implements GetterProvider<List<E>> {

    /**
     * 默认参数分隔符
     */
    public static final String DEFAULT_SPLIT_STRING = ",";

    /**
     * 集合内部元素类
     */
    private final Class<E> itemClass;

    /**
     * 是否过滤空值, 默认为 [true]
     */
    private final boolean isFilterEmpty;

    /**
     * 源对象是否为单个字符串分割
     */
    private final boolean isSplit;

    /**
     * 分割字符串, 默认值为 {@link #DEFAULT_SPLIT_STRING}
     */
    private final String splitString;

    /**
     * 构造器
     *
     * <p><b>Note: </b>默认将会过滤掉空值</p>
     *
     * @param itemClass 集合内部元素类
     * @since 1.1.0
     */
    public ListGetter(@NonNull Class<E> itemClass) {
        this.itemClass = itemClass;
        this.isFilterEmpty = true;
        this.isSplit = false;
        this.splitString = DEFAULT_SPLIT_STRING;
    }

    /**
     * 构造器
     *
     * <p><b>Note: </b>默认将会过滤掉空值</p>
     *
     * @param itemClass 集合内部元素类
     * @param isSplit   源对象是否为单个字符串分割, 默认分割字符串为 {@link #DEFAULT_SPLIT_STRING}
     * @since 1.1.0
     */
    public ListGetter(@NonNull final Class<E> itemClass, final boolean isSplit) {
        this.itemClass = itemClass;
        this.isFilterEmpty = true;
        this.isSplit = isSplit;
        this.splitString = DEFAULT_SPLIT_STRING;
    }

    /**
     * 构造器
     *
     * <p><b>Note: </b>默认将会过滤掉空值</p>
     *
     * @param itemClass   集合内部元素类
     * @param isSplit     源对象是否为单个字符串分割
     * @param splitString 分割字符串, 默认值为 {@link #DEFAULT_SPLIT_STRING}
     * @since 1.1.0
     */
    public ListGetter(@NonNull final Class<E> itemClass, final boolean isSplit, @Nullable final String splitString) {
        this.itemClass = itemClass;
        this.isFilterEmpty = true;
        this.isSplit = isSplit;
        this.splitString = StringUtils.defaultString(splitString, DEFAULT_SPLIT_STRING);
    }

    /**
     * 构造器
     *
     * @param isFilterEmpty 是否过滤空值
     * @param itemClass     集合内部元素类
     * @since 1.1.0
     */
    public ListGetter(final boolean isFilterEmpty, @NonNull Class<E> itemClass) {
        this.itemClass = itemClass;
        this.isFilterEmpty = isFilterEmpty;
        this.isSplit = false;
        this.splitString = DEFAULT_SPLIT_STRING;
    }

    /**
     * 构造器
     *
     * @param isFilterEmpty 是否过滤空值
     * @param itemClass     集合内部元素类
     * @param isSplit       源对象是否为单个字符串分割, 默认分割字符串为 {@link #DEFAULT_SPLIT_STRING}
     * @since 1.1.0
     */
    public ListGetter(final boolean isFilterEmpty, @NonNull final Class<E> itemClass, final boolean isSplit) {
        this.itemClass = itemClass;
        this.isFilterEmpty = isFilterEmpty;
        this.isSplit = isSplit;
        this.splitString = DEFAULT_SPLIT_STRING;
    }

    /**
     * 构造器
     *
     * @param isFilterEmpty 是否过滤空值
     * @param itemClass     集合内部元素类
     * @param isSplit       源对象是否为单个字符串分割
     * @param splitString   分割字符串, 默认值为 {@link #DEFAULT_SPLIT_STRING}
     * @since 1.1.0
     */
    public ListGetter(final boolean isFilterEmpty, @NonNull final Class<E> itemClass,
                      final boolean isSplit, @Nullable final String splitString) {
        this.itemClass = itemClass;
        this.isFilterEmpty = isFilterEmpty;
        this.isSplit = isSplit;
        this.splitString = StringUtils.defaultString(splitString, DEFAULT_SPLIT_STRING);
    }

    @Override
    public List<E> getNotEmpty(@NonNull final Map source, @NonNull final String key) throws RequestParamException {
        return get(source, key, Condition.of(defaultNullErrorUserTip(key), CollectionUtils::isNotEmpty));
    }

    @Override
    @SafeVarargs
    public final List<E> get(@NonNull final Map source, @NonNull final String key,
                             @Nullable final Condition<List<E>>... conditions) throws RequestParamException {
        BaseParser<Object, List<E>, RequestParamException> parser = new ListParser<>(isFilterEmpty, itemClass, isSplit, splitString);
        List<E> value = parser.parse(source.get(key), DEFAULT_PARSE_EXCEPTION_FUNCTION.apply(key));
        return checkAndGet(key, value, conditions);
    }
}
