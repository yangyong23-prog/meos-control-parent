package com.persagy.validate.utility.parser;

import com.persagy.validate.utility.annotation.jsr.NonNull;
import com.persagy.validate.utility.annotation.jsr.Nullable;
import com.persagy.validate.utility.enumeration.base.BaseEnum;
import com.persagy.validate.utility.exception.EnumIllegalArgumentException;
import com.persagy.validate.utility.exception.client.RequestParamException;

import java.util.Objects;
import java.util.function.Supplier;

/**
 * {@link BaseEnum} 解析实现
 *
 * @param <T>  {@link BaseEnum} 中的值类型
 * @param <R>  {@link BaseEnum} 枚举实现类型
 * @param <CE> 解析失败时抛出的的异常类型
 * @author JiYinchuan
 * @since 1.0.0
 */
public class BaseEnumParser<T, R extends BaseEnum<T>, CE extends RequestParamException> implements BaseParser<T, R, CE> {

    /**
     * 枚举类
     */
    private final Class<R> enumClass;

    /**
     * 构造器
     *
     * @param enumClass 枚举类
     * @since 1.0.0
     */
    public BaseEnumParser(@NonNull final Class<R> enumClass) {
        this.enumClass = enumClass;
    }

    @Override
    @Nullable
    public R parse(@Nullable final T source, @NonNull final Supplier<CE> exceptionSupplier) throws CE {
        R value = null;
        if (Objects.nonNull(source)) {
            try {
                value = BaseEnum.analyze(source, enumClass);
            } catch (EnumIllegalArgumentException e) {
                throw exceptionSupplier.get();
            }
        }
        return value;
    }
}
