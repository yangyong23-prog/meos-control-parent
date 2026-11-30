package com.persagy.validate.utility.parser;

import com.persagy.validate.utility.annotation.jsr.NonNull;
import com.persagy.validate.utility.annotation.jsr.Nullable;
import com.persagy.validate.utility.exception.client.RequestParamException;

import java.util.Objects;
import java.util.function.Supplier;

/**
 * {@link Boolean} 解析实现
 *
 * @param <CE> 解析失败时抛出的的异常类型
 * @author JiYinchuan
 * @since 1.0.0
 */
public class BooleanParser<CE extends RequestParamException> implements BaseParser<Object, Boolean, CE> {

    @Override
    @Nullable
    public Boolean parse(@Nullable final Object source, @NonNull final Supplier<CE> exceptionSupplier) throws CE {
        Boolean value = null;
        if (Objects.nonNull(source)) {
            try {
                if (source instanceof Integer) {
                    Integer integerValueNullable = (Integer) source;
                    switch (integerValueNullable) {
                        case 0:
                            value = false;
                            break;
                        case 1:
                            value = true;
                            break;
                        default:
                            throw exceptionSupplier.get();
                    }
                } else {
                    value = (Boolean) source;
                }
            } catch (ClassCastException e) {
                throw exceptionSupplier.get();
            }
        }
        return value;
    }
}
