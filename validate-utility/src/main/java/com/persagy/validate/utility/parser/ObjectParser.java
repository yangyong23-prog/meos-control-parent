package com.persagy.validate.utility.parser;

import com.persagy.validate.utility.annotation.jsr.NonNull;
import com.persagy.validate.utility.annotation.jsr.Nullable;
import com.persagy.validate.utility.exception.client.RequestParamException;

import java.time.LocalTime;
import java.util.Objects;
import java.util.function.Supplier;

/**
 * {@link LocalTime} 解析实现
 *
 * @param <R>  解析的对象类型
 * @param <CE> 解析失败时抛出的的异常类型
 * @author JiYinchuan
 * @since 1.0.0
 */
public class ObjectParser<R, CE extends RequestParamException> implements BaseParser<Object, R, CE> {

    /**
     * 对象类
     */
    private final Class<R> objectClass;

    /**
     * 构造器
     *
     * @param objectClass 对象类
     * @since 1.0.0
     */
    public ObjectParser(@NonNull final Class<R> objectClass) {
        this.objectClass = objectClass;
    }

    @Override
    @Nullable
    public R parse(@Nullable final Object source, @NonNull final Supplier<CE> exceptionSupplier) throws CE {
        R value = null;
        if (Objects.nonNull(source)) {
            try {
                value = new JsonParser<R, CE>(objectClass).parse(source, exceptionSupplier);
            } catch (Exception e) {
                throw exceptionSupplier.get();
            }
        }
        return value;
    }
}
