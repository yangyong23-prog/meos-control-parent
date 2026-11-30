package com.persagy.validate.utility.parser;

import com.persagy.validate.utility.annotation.jsr.NonNull;
import com.persagy.validate.utility.annotation.jsr.Nullable;
import com.persagy.validate.utility.exception.client.RequestParamException;
import com.persagy.validate.utility.util.StringUtils;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Objects;
import java.util.function.Supplier;

/**
 * {@link LocalDate} 解析实现
 *
 * @param <CE> 解析失败时抛出的的异常类型
 * @author JiYinchuan
 * @since 1.0.0
 */
public class LocalDateParser<CE extends RequestParamException> implements BaseParser<Object, LocalDate, CE> {

    /**
     * 时间格式
     */
    private final String pattern;

    /**
     * 构造器
     *
     * @param pattern 时间格式
     * @since 1.0.0
     */
    public LocalDateParser(@NonNull final String pattern) {
        this.pattern = pattern;
    }

    @Override
    @Nullable
    public LocalDate parse(@Nullable final Object source, @NonNull final Supplier<CE> exceptionSupplier) throws CE {
        LocalDate value = null;
        if (Objects.nonNull(source)) {
            try {
                String stringNullable = StringUtils.trimToNull((String) source);
                if (StringUtils.isNotBlank(stringNullable)) {
                    value = LocalDate.parse(Objects.requireNonNull(stringNullable), DateTimeFormatter.ofPattern(pattern));
                }
            } catch (ClassCastException | DateTimeParseException e) {
                throw exceptionSupplier.get();
            }
        }
        return value;
    }
}
