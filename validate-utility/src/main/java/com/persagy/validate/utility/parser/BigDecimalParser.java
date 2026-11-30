package com.persagy.validate.utility.parser;

import com.persagy.validate.utility.annotation.jsr.NonNull;
import com.persagy.validate.utility.annotation.jsr.Nullable;
import com.persagy.validate.utility.exception.client.RequestParamException;
import com.persagy.validate.utility.util.StringUtils;

import java.math.BigDecimal;
import java.util.Objects;
import java.util.function.Supplier;

/**
 * {@link BigDecimal} 解析实现
 *
 * @param <CE> 解析失败时抛出的的异常类型
 * @author JiYinchuan
 * @since 1.0.0
 */
public class BigDecimalParser<CE extends RequestParamException> implements BaseParser<Object, BigDecimal, CE> {

    @Override
    @Nullable
    public BigDecimal parse(@Nullable final Object source, @NonNull final Supplier<CE> exceptionSupplier) throws CE {
        BigDecimal value = null;
        if (Objects.nonNull(source)) {
            try {
                if (source instanceof String) {
                    String stringValue = StringUtils.trimToNull((String) source);
                    value = Objects.nonNull(stringValue) ? new BigDecimal(stringValue) : null;
                } else if (source instanceof Number) {
                    value = new BigDecimal(String.valueOf(source));
                } else {
                    throw exceptionSupplier.get();
                }
            } catch (ClassCastException | NumberFormatException e) {
                throw exceptionSupplier.get();
            }
        }
        return value;
    }
}
