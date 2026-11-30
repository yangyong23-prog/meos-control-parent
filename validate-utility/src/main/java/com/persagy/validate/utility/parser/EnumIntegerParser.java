package com.persagy.validate.utility.parser;

import com.persagy.validate.utility.annotation.jsr.NonNull;
import com.persagy.validate.utility.annotation.jsr.Nullable;
import com.persagy.validate.utility.exception.client.RequestParamException;

import java.util.Objects;
import java.util.function.Function;
import java.util.function.Supplier;

/**
 * {@link Integer} 类型的 {@link Enum} 解析实现
 *
 * @param <E>  解析结果对象类型
 * @param <CE> 解析失败时抛出的的异常类型
 * @author JiYinchuan
 * @since 1.0.0
 */
public class EnumIntegerParser<E extends Enum<E>, CE extends RequestParamException> implements BaseParser<Object, E, CE> {

    /**
     * 解析方法
     */
    private final Function<Integer, E> parseFunction;

    /**
     * 构造器
     *
     * @param parseFunction 解析方法
     * @since 1.0.0
     */
    public EnumIntegerParser(@NonNull final Function<Integer, E> parseFunction) {
        this.parseFunction = parseFunction;
    }

    @Override
    @Nullable
    public E parse(@Nullable final Object source, @NonNull final Supplier<CE> exceptionSupplier) throws CE {
        E value = null;
        if (Objects.nonNull(source)) {
            BaseParser<Object, Integer, CE> parser = new IntegerParser<>();
            Integer stringValue = parser.parse(source, exceptionSupplier);
            try {
                value = parseFunction.apply(stringValue);
            } catch (Exception e) {
                throw exceptionSupplier.get();
            }
        }
        return value;
    }
}
