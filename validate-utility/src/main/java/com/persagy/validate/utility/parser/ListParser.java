package com.persagy.validate.utility.parser;

import com.persagy.validate.utility.annotation.jsr.NonNull;
import com.persagy.validate.utility.annotation.jsr.Nullable;
import com.persagy.validate.utility.exception.client.RequestParamException;
import com.persagy.validate.utility.util.CollectionUtils;
import com.persagy.validate.utility.util.StringUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Supplier;

/**
 * {@link List} 解析实现
 *
 * @param <E>  解析的集合内部元素类型
 * @param <CE> 解析失败时抛出的的异常类型
 * @author JiYinchuan
 * @since 1.0.0
 */
public class ListParser<E, CE extends RequestParamException> implements BaseParser<Object, List<E>, CE> {

    /**
     * 默认字符串分割字符串
     */
    private static final String DEFAULT_SPLIT_STRING = ",";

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
     * 分割字符串, 默认值为 {@value DEFAULT_SPLIT_STRING}
     */
    private final String splitString;

    /**
     * 构造器
     *
     * <p><b>Note: </b>默认将会过滤掉空值</p>
     *
     * @param itemClass 集合内部元素类
     * @since 1.0.0
     */
    public ListParser(@NonNull final Class<E> itemClass) {
        this.itemClass = itemClass;
        this.isFilterEmpty = true;
        this.isSplit = false;
        this.splitString = DEFAULT_SPLIT_STRING;
    }

    /**
     * 构造器
     *
     * @param isFilterEmpty 是否过滤空值
     * @param itemClass     集合内部元素类
     * @since 1.0.0
     */
    public ListParser(final boolean isFilterEmpty, @NonNull final Class<E> itemClass) {
        this.itemClass = itemClass;
        this.isFilterEmpty = isFilterEmpty;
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
     * @since 1.0.0
     */
    public ListParser(@NonNull final Class<E> itemClass, final boolean isSplit) {
        this.itemClass = itemClass;
        this.isFilterEmpty = true;
        this.isSplit = isSplit;
        this.splitString = DEFAULT_SPLIT_STRING;
    }

    /**
     * 构造器
     *
     * @param isFilterEmpty 是否过滤空值
     * @param itemClass     集合内部元素类
     * @param isSplit       源对象是否为单个字符串分割, 默认分割字符串为 {@link #DEFAULT_SPLIT_STRING}
     * @since 1.0.0
     */
    public ListParser(final boolean isFilterEmpty, @NonNull final Class<E> itemClass, final boolean isSplit) {
        this.itemClass = itemClass;
        this.isFilterEmpty = isFilterEmpty;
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
     * @since 1.0.0
     */
    public ListParser(@NonNull final Class<E> itemClass, final boolean isSplit, @Nullable final String splitString) {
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
     * @param isSplit       源对象是否为单个字符串分割
     * @param splitString   分割字符串, 默认值为 {@link #DEFAULT_SPLIT_STRING}
     * @since 1.0.0
     */
    public ListParser(final boolean isFilterEmpty, @NonNull final Class<E> itemClass,
                      final boolean isSplit, @Nullable final String splitString) {
        this.itemClass = itemClass;
        this.isFilterEmpty = isFilterEmpty;
        this.isSplit = isSplit;
        this.splitString = StringUtils.defaultString(splitString, DEFAULT_SPLIT_STRING);
    }

    @Override
    @NonNull
    public List<E> parse(@Nullable final Object source, @NonNull final Supplier<CE> exceptionSupplier) throws CE {
        List<E> value = new ArrayList<>();
        if (Objects.nonNull(source)) {
            try {
                if (isSplit && source instanceof String) {
                    String tmpValue = (String) source;
                    tmpValue = isFilterEmpty ? StringUtils.trimToNull(tmpValue) : tmpValue;
                    if (Objects.nonNull(tmpValue)) {
                        for (String item : tmpValue.split(splitString)) {
                            value.add(itemClass.cast(item));
                        }
                    }
                } else if (source instanceof List) {
                    // noinspection unchecked
                    List<Object> tmpValue = (List<Object>) source;
                    if (CollectionUtils.isNotEmpty(tmpValue)) {
                        JsonParser<E, CE> jsonParser = new JsonParser<>(itemClass);
                        for (Object item : tmpValue) {
                            if (isFilterEmpty && item instanceof String) {
                                item = StringUtils.trimToNull((String) item);
                            }
                            if (Objects.nonNull(item)) {
                                value.add(jsonParser.parse(item, exceptionSupplier));
                            }
                        }
                    }
                }
            } catch (Exception e) {
                throw exceptionSupplier.get();
            }
        }
        return value;
    }
}
