package com.persagy.validate.utility.parser;

import com.persagy.validate.utility.annotation.jsr.NonNull;
import com.persagy.validate.utility.annotation.jsr.Nullable;
import com.persagy.validate.utility.exception.client.RequestParamException;
import com.persagy.validate.utility.util.StringUtils;

import java.util.Objects;
import java.util.function.Supplier;

/**
 * {@link String} 解析实现
 *
 * @param <CE> 解析失败时抛出的的异常类型
 * @author JiYinchuan
 * @since 1.0.0
 */
public class StringParser<CE extends RequestParamException> implements BaseParser<Object, String, CE> {

    /**
     * 是否清空前后空字符, 默认为 [true]
     */
    private final boolean isTrim;

    /**
     * 构造器
     *
     * @since 1.1.0
     */
    public StringParser() {
        this.isTrim = true;
    }

    /**
     * 构造器
     *
     * @param isTrim 是否清空前后空字符
     * @since 1.1.0
     */
    public StringParser(boolean isTrim) {
        this.isTrim = isTrim;
    }

    @Override
    @Nullable
    public String parse(@Nullable final Object source, @NonNull final Supplier<CE> exceptionSupplier) throws CE {
        String value = null;
        if (Objects.nonNull(source)) {
            try {
                if (source instanceof String) {
                    value = (String) source;
                    value = isTrim ? StringUtils.trimToNull(value) : value;
                } else {
                    value = source.toString();
                }
            } catch (ClassCastException e) {
                throw exceptionSupplier.get();
            }
        }
        return value;
    }
}
