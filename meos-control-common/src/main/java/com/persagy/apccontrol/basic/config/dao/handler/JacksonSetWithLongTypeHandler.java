package com.persagy.apccontrol.basic.config.dao.handler;

import com.baomidou.mybatisplus.extension.handlers.Jackson3TypeHandler;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import tools.jackson.core.type.TypeReference;

import java.lang.reflect.Field;
import java.util.Set;

/**
 * Jackson Set集合Long类型映射
 *
 * @author JiYinchuan
 * @since 5.241001.0
 */
public class JacksonSetWithLongTypeHandler extends Jackson3TypeHandler {

    /**
     * 构造器
     *
     * @since 5.241001.0
     */
    public JacksonSetWithLongTypeHandler() {
        this(Set.class);
    }

    /**
     * 供 MyBatis 按属性类型创建处理器，解析时仍固定使用 Long 元素类型。
     *
     * @param type 属性类型
     * @since v7.261102.0
     */
    public JacksonSetWithLongTypeHandler(@NonNull Class<?> type) {
        super(type);
    }

    /**
     * 供 MyBatis-Plus JSON 字段映射传入属性及其泛型信息。
     *
     * @param type 属性类型
     * @param field 实体字段
     * @since v7.261102.0
     */
    public JacksonSetWithLongTypeHandler(@NonNull Class<?> type, @NonNull Field field) {
        super(type, field);
    }

    @Override
    public @Nullable Object parse(@NonNull String json) {
        // 无 Field 的 XML/注册路径也必须把小整数还原为 Long，而不是 Integer。
        return Jackson3TypeHandler.getObjectMapper().readValue(json, new TypeReference<Set<Long>>() {
        });
    }
}
