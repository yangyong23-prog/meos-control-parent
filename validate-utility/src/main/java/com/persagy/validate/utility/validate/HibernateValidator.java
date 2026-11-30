package com.persagy.validate.utility.validate;

import com.persagy.validate.utility.annotation.jsr.NonNull;
import com.persagy.validate.utility.annotation.jsr.Nullable;
import com.persagy.validate.utility.enumeration.error.client.RequestParamErrorEnum;
import com.persagy.validate.utility.exception.client.RequestParamException;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * Spring自带的验证方式
 *
 * @author JiYinchuan
 * @since 1.1.0
 */
public interface HibernateValidator {

    /**
     * 校验接口
     */
    Validator INSTANCE = Validation.buildDefaultValidatorFactory().getValidator();

    /**
     * 默认验证异常函数式接口
     */
    Function<String, RequestParamException> DEFAULT_VALIDATE_EXCEPTION_FUNCTION = errorMessage ->
            new RequestParamException(RequestParamErrorEnum.INVALID_INPUT, errorMessage);

    /**
     * 校验对象
     *
     * @param object 需要校验的对象
     * @param groups 使用到的分组
     * @param <T>    对象类型
     * @return 验证的对象
     * @since 1.1.0
     */
    default <T> T validate(@Nullable T object, @Nullable Class<?>... groups) {
        Set<ConstraintViolation<T>> constraintViolations = INSTANCE.validate(object, groups);
        if (Objects.nonNull(constraintViolations) && !constraintViolations.isEmpty()) {
            throw DEFAULT_VALIDATE_EXCEPTION_FUNCTION.apply(resolveErrorMessage(constraintViolations));
        }
        return object;
    }

    /**
     * 校验对象集合
     *
     * @param objects 需要校验的对象集合
     * @param groups  使用到的分组
     * @param <T>     对象类型
     * @return 验证的对象
     * @since 1.1.0
     */
    default <T> List<T> validate(@Nullable List<T> objects, @Nullable Class<?>... groups) {
        if (Objects.nonNull(objects) && !objects.isEmpty()) {
            for (T object : objects) {
                Set<ConstraintViolation<T>> constraintViolations = INSTANCE.validate(object, groups);
                if (Objects.nonNull(constraintViolations) && !constraintViolations.isEmpty()) {
                    throw DEFAULT_VALIDATE_EXCEPTION_FUNCTION.apply(resolveErrorMessage(constraintViolations));
                }
            }
        }
        return objects;
    }

    /**
     * 解析异常信息
     *
     * @param constraintViolations 异常集合
     * @param <T>                  校验对象的类型
     * @return 解析后的异常信息
     * @since 1.1.0
     */
    static <T> String resolveErrorMessage(@NonNull Set<ConstraintViolation<T>> constraintViolations) {
        return constraintViolations.stream()
                .map(cv -> cv == null ? "null" : cv.getPropertyPath() + ": " + cv.getMessage())
                .collect(Collectors.joining(", "));
    }
}
