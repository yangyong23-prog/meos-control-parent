package com.persagy.validate.utility.parser;

import com.persagy.validate.utility.annotation.jsr.NonNull;
import com.persagy.validate.utility.annotation.jsr.Nullable;
import com.persagy.validate.utility.exception.client.RequestParamException;
import com.persagy.validate.utility.util.StringUtils;

import java.util.Objects;
import java.util.function.Supplier;

/**
 * {@link Integer} 解析实现
 *
 * @param <CE> 解析失败时抛出的的异常类型
 * @author JiYinchuan
 * @since 1.0.0
 */
public class IntegerParser<CE extends RequestParamException> implements BaseParser<Object, Integer, CE> {

    @Override
    @Nullable
    public Integer parse(@Nullable final Object source, @NonNull final Supplier<CE> exceptionSupplier) throws CE {
        Integer value = null;
        if (Objects.nonNull(source)) {
            try {
                if (source instanceof String) {
                    String stringValueNullable = StringUtils.trimToNull((String) source);
                    if (StringUtils.isNotBlank(stringValueNullable)) {
                        value = Integer.parseInt(Objects.requireNonNull(stringValueNullable));
                    }
                } else {
                    value = (Integer) source;
                }
            } catch (ClassCastException | NumberFormatException e) {
                throw exceptionSupplier.get();
            }
        }
        return value;
    }
}
