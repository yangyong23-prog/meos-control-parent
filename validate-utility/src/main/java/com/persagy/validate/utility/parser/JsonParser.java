package com.persagy.validate.utility.parser;

import tools.jackson.databind.json.JsonMapper;
import com.persagy.validate.utility.annotation.jsr.NonNull;
import com.persagy.validate.utility.annotation.jsr.Nullable;
import com.persagy.validate.utility.exception.client.RequestParamException;

import java.util.Objects;
import java.util.function.Supplier;

/**
 * JSON 解析
 *
 * @param <R>  解析的结果类型
 * @param <CE> 解析失败时抛出的的异常类型
 * @author JiYinchuan
 * @since 1.0.0
 */
public class JsonParser<R, CE extends RequestParamException> implements BaseParser<Object, R, CE> {

    /**
     * 使用单例 [Jackson] 进行序列化与反序列化
     */
    private static final JsonMapper OBJECT_MAPPER = JsonMapper.builder().build();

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
    public JsonParser(@NonNull final Class<R> objectClass) {
        this.objectClass = objectClass;
    }

    @Override
    @Nullable
    public R parse(@Nullable Object source, @NonNull Supplier<CE> exceptionSupplier) throws CE {
        R value = null;
        if (Objects.nonNull(source)) {
            try {
                value = OBJECT_MAPPER.readValue(OBJECT_MAPPER.writeValueAsString(source), objectClass);
            } catch (Exception e) {
                throw exceptionSupplier.get();
            }
        }
        return value;
    }
}
