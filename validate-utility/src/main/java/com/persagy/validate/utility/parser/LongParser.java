package com.persagy.validate.utility.parser;

import com.persagy.validate.utility.annotation.jsr.NonNull;
import com.persagy.validate.utility.annotation.jsr.Nullable;
import com.persagy.validate.utility.exception.client.RequestParamException;
import com.persagy.validate.utility.util.StringUtils;

import java.util.Objects;
import java.util.function.Supplier;

/**
 * {@link Long} 解析实现
 *
 * @param <CE> 解析失败时抛出的的异常类型
 * @author JiYinchuan
 * @since 1.0.0
 */
public class LongParser<CE extends RequestParamException> implements BaseParser<Object, Long, CE> {

    @Override
    @Nullable
    public Long parse(@Nullable final Object source, @NonNull final Supplier<CE> exceptionSupplier) throws CE {
        Long value = null;
        if (Objects.nonNull(source)) {
            try {
                if (source instanceof String) {
                    String stringNullable = StringUtils.trimToNull((String) source);
                    if (StringUtils.isNotBlank(stringNullable)) {
                        value = Long.parseLong(Objects.requireNonNull(stringNullable));
                    }
                } else if (source instanceof Integer) {
                    value = ((Integer) source).longValue();
                } else {
                    value = (Long) source;
                }
            } catch (ClassCastException | NumberFormatException e) {
                throw exceptionSupplier.get();
            }
        }
        return value;
    }
}
