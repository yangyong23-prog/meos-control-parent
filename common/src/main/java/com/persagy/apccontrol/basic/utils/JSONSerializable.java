package com.persagy.apccontrol.basic.utils;

/**
 * fastjson {@code JSONSerializable} 的替代：实现类在 {@link JSON} 兼容层中按 {@link #toJSONValue()} 输出
 *
 * <p>只影响 {@link JSON} / {@link JSONObject} / {@link JSONArray} 的序列化，不影响 Spring MVC 的 Jackson 输出。
 *
 * @author meos-control
 * @since 2026-11-30
 */
public interface JSONSerializable {

    /**
     * 序列化时输出的值
     *
     * @return 输出值
     */
    Object toJSONValue();
}
