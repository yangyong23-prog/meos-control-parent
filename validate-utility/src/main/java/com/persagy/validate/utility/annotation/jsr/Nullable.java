package com.persagy.validate.utility.annotation.jsr;

import javax.annotation.Nonnull;
import javax.annotation.meta.TypeQualifierNickname;
import javax.annotation.meta.When;
import java.lang.annotation.*;

/**
 * 利用JSR-305元注释将Java中的nullable指示为具有JSR-305支持的通用工具
 *
 * @author JiYinchuan
 * @see NonNullApi
 * @see NonNullFields
 * @see NonNull
 * @since 1.0.0
 */
@Target({ElementType.METHOD, ElementType.PARAMETER, ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
@Documented
@Nonnull(when = When.MAYBE)
@TypeQualifierNickname
public @interface Nullable {
}
