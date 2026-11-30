package com.persagy.apccontrol.basic.config.dao.handler;

import com.baomidou.mybatisplus.extension.handlers.Jackson3TypeHandler;
import tools.jackson.core.type.TypeReference;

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
        super(Set.class);
    }

    /**
     * MyBatis 3.5.19 在 XML 指定 javaType 时只尝试 (Class) 构造器
     *
     * @param type 字段类型（忽略，固定为 Set）
     */
    public JacksonSetWithLongTypeHandler(Class<?> type) {
        super(Set.class);
    }

    @Override
    public Object parse(String json) {
        return getObjectMapper().readValue(json, new TypeReference<Set<Long>>() {
        });
    }
}
