package com.persagy.validate.utility.enumeration.error.client;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.persagy.validate.utility.enumeration.base.BaseEnum;
import com.persagy.validate.utility.enumeration.error.ErrorCodeConstants;

/**
 * 请求服务异常枚举
 *
 * @author JiYinchuan
 * @since 1.0.0
 */
public enum RequestServerErrorEnum implements BaseEnum<String> {

    /**
     * 用户请求服务异常
     */
    SERVICE_ERROR("A0500", ErrorCodeConstants.USER_ERROR_A0500.getMessage()),

    /**
     * 请求次数超出限制
     */
    NUMBER_OF_REQUESTS_EXCEEDS_LIMIT("A0501", ErrorCodeConstants.USER_ERROR_A0501.getMessage()),

    /**
     * 请求并发数超出限制
     */
    CONCURRENCY_EXCEEDS_LIMIT("A0502", ErrorCodeConstants.USER_ERROR_A0502.getMessage()),

    /**
     * 用户操作请等待
     */
    OPERATION_PLEASE_WAIT("A0503", ErrorCodeConstants.USER_ERROR_A0503.getMessage()),

    /**
     * WebSocket 连接异常
     */
    WEBSOCKET_CONNECTION_ERROR("A0504", ErrorCodeConstants.USER_ERROR_A0504.getMessage()),

    /**
     * WebSocket 连接断开
     */
    WEBSOCKET_DISCONNECT("A0505", ErrorCodeConstants.USER_ERROR_A0505.getMessage()),

    /**
     * 用户重复请求
     */
    REPEAT_REQUEST("A0506", ErrorCodeConstants.USER_ERROR_A0506.getMessage());

    /**
     * 枚举值
     */
    private final String value;

    /**
     * 枚举信息
     */
    private final String reasonPhrase;

    /**
     * 构造器
     *
     * @param value        枚举值
     * @param reasonPhrase 枚举信息
     * @since 1.0.0
     */
    RequestServerErrorEnum(String value, String reasonPhrase) {
        this.value = value;
        this.reasonPhrase = reasonPhrase;
    }

    @Override
    public String value() {
        return this.value;
    }

    @Override
    public String getReasonPhrase() {
        return this.reasonPhrase;
    }

    @Override
    public String toString() {
        return this.value;
    }

    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static RequestServerErrorEnum resolve(String value) {
        return BaseEnum.analyze(value, RequestServerErrorEnum.class);
    }
}
