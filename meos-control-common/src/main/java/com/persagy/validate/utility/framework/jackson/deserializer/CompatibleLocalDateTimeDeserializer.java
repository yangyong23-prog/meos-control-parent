package com.persagy.validate.utility.framework.jackson.deserializer;

import com.persagy.framework.common.util.date.PaasLocalDateTimeDeserializer;
import com.persagy.validate.utility.pattern.DatePattern;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import tools.jackson.core.JsonParser;
import tools.jackson.databind.DeserializationContext;
import tools.jackson.databind.ext.javatime.deser.LocalDateTimeDeserializer;

import java.time.LocalDateTime;
import java.util.Objects;

/**
 * 保留框架多格式日期入参，同时保留 Jackson 对字段级 JsonFormat 的上下文化处理。
 *
 * @author JiYinchuan
 * @since v7.261102.0
 */
public final class CompatibleLocalDateTimeDeserializer extends LocalDateTimeDeserializer {

    /**
     * 创建未显式指定日期格式时的兼容解析器。
     *
     * @since v7.261102.0
     */
    public CompatibleLocalDateTimeDeserializer() {
        super(DatePattern.NORM_DATETIME_FORMATTER);
    }

    @Override
    public @Nullable LocalDateTime deserialize(@NonNull JsonParser parser,
                                               @NonNull DeserializationContext context) {
        // 父类遇到字段 JsonFormat.pattern 时会创建原生 LocalDateTimeDeserializer，
        // 因此此分支仅处理没有显式字段格式的旧接口输入，不覆盖字段协议。
        String source = parser.getValueAsString();
        LocalDateTime result = PaasLocalDateTimeDeserializer.INSTANCE.deserialize(parser, context);
        if (Objects.nonNull(source) && !source.isBlank() && Objects.isNull(result)) {
            // 框架对未匹配格式的非空字符串也返回 null；必须区分空输入与解析失败，避免非法时间进入业务层。
            return context.reportInputMismatch(this, "Failed to deserialize LocalDateTime from value: %s", source);
        }
        return result;
    }
}
