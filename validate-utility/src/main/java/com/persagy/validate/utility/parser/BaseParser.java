package com.persagy.validate.utility.parser;

import com.persagy.validate.utility.annotation.jsr.NonNull;
import com.persagy.validate.utility.annotation.jsr.Nullable;
import com.persagy.validate.utility.exception.client.RequestParamException;

import java.util.function.Supplier;

/**
 * 基础解析接口
 *
 * @param <T>  源对象类型
 * @param <R>  解析结果对象类型
 * @param <CE> 解析失败异常对象类型
 * @author JiYinchuan
 * @since 1.0.0
 */
public interface BaseParser<T, R, CE extends RequestParamException> {

    /**
     * 解析方法
     *
     * @param source            需要解析的值
     * @param exceptionSupplier 解析失败时抛出的异常
     * @return 解析后的值
     * @throws CE 解析失败
     * @since 1.0.0
     */
    @Nullable
    R parse(@Nullable final T source, @NonNull final Supplier<CE> exceptionSupplier) throws CE;

}
