package com.persagy.apccontrol.basic.config.cache.redis;

import com.persagy.framework.web.json.databind.NumberSerializer;
import org.jspecify.annotations.NonNull;
import tools.jackson.core.JsonGenerator;
import tools.jackson.core.JsonToken;
import tools.jackson.core.type.WritableTypeId;
import tools.jackson.databind.BeanDescription;
import tools.jackson.databind.SerializationConfig;
import tools.jackson.databind.SerializationContext;
import tools.jackson.databind.ValueSerializer;
import tools.jackson.databind.jsontype.TypeSerializer;
import tools.jackson.databind.ser.ValueSerializerModifier;

/**
 * 为 Redis 的 SMART 数字补充类型信息，保持框架原有数字/字符串选择规则。
 *
 * @author JiYinchuan
 * @since v7.261102.0
 */
final class RedisNumberSerializer extends NumberSerializer {

    /**
     * 创建支持多态缓存的数字序列化器。
     *
     * @since v7.261102.0
     */
    RedisNumberSerializer() {
        super(Number.class);
    }

    @Override
    public void serializeWithType(@NonNull Number value, @NonNull JsonGenerator generator,
                                  @NonNull SerializationContext context, @NonNull TypeSerializer typeSerializer) {
        // 与 Jackson 的 StdScalarSerializer 一致：标量类型使用包装数组承载类名，
        // 实际值仍交给框架输出，历史 BigDecimal 缓存可以双向读取。
        WritableTypeId typeId = typeSerializer.writeTypePrefix(generator, context,
                typeSerializer.typeId(value, JsonToken.VALUE_STRING));
        super.serialize(value, generator, context);
        typeSerializer.writeTypeSuffix(generator, context, typeId);
    }

    /**
     * 仅替换当前框架缺少类型处理的序列化器；NONE、STRING 和字段自定义规则保持原样。
     *
     * @author JiYinchuan
     * @since v7.261102.0
     */
    static final class Modifier extends ValueSerializerModifier {

        @Override
        public @NonNull ValueSerializer<?> modifySerializer(@NonNull SerializationConfig config,
                BeanDescription.@NonNull Supplier beanDescription, @NonNull ValueSerializer<?> serializer) {
            return serializer.getClass() == NumberSerializer.class ? new RedisNumberSerializer() : serializer;
        }
    }
}
