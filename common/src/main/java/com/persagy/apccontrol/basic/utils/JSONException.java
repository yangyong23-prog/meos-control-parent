package com.persagy.apccontrol.basic.utils;

/**
 * fastjson 兼容层异常（对应 com.alibaba.fastjson.JSONException）
 *
 * @author meos-control
 * @since 2026-11-30
 */
public class JSONException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    public JSONException(String message) {
        super(message);
    }

    public JSONException(String message, Throwable cause) {
        super(message, cause);
    }
}
