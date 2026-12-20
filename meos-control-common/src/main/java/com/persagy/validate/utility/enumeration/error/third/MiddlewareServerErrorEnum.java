package com.persagy.validate.utility.enumeration.error.third;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.persagy.validate.utility.enumeration.base.BaseEnum;
import com.persagy.validate.utility.enumeration.error.ErrorCodeConstants;

/**
 * 中间件服务出错异常枚举
 *
 * @author JiYinchuan
 * @since 1.0.0
 */
public enum MiddlewareServerErrorEnum implements BaseEnum<String> {

    /**
     * 中间件服务出错
     */
    MIDDLEWARE_SERVICE_ERROR("C0100", ErrorCodeConstants.SERVICE_ERROR_C0100.getMessage()),

    /**
     * 服务出错
     */
    RPC_SERVER_ERROR("C0110", ErrorCodeConstants.SERVICE_ERROR_C0110.getMessage()),

    /**
     * RPC 服务未找到
     */
    RPC_SERVICE_NOT_FOUND("C0111", ErrorCodeConstants.SERVICE_ERROR_C0111.getMessage()),

    /**
     * RPC 服务未注册
     */
    RPC_SERVICE_NOT_REGISTER("C0112", ErrorCodeConstants.SERVICE_ERROR_C0112.getMessage()),

    /**
     * 接口不存在
     */
    API_NOT_FOUND("C0113", ErrorCodeConstants.SERVICE_ERROR_C0113.getMessage()),

    /**
     * 消息服务出错
     */
    MESSAGE_SERVICE_ERROR("C0120", ErrorCodeConstants.SERVICE_ERROR_C0120.getMessage()),

    /**
     * 消息投递出错
     */
    MESSAGE_SEND_ERROR("C0121", ErrorCodeConstants.SERVICE_ERROR_C0121.getMessage()),

    /**
     * 消息消费出错
     */
    MESSAGE_CONSUME_ERROR("C0122", ErrorCodeConstants.SERVICE_ERROR_C0122.getMessage()),

    /**
     * 消息订阅出错
     */
    MESSAGE_SUBSCRIBE_ERROR("C0123", ErrorCodeConstants.SERVICE_ERROR_C0123.getMessage()),

    /**
     * 消息分组未查到
     */
    MESSAGE_GROUP_NOT_FOUND("C0124", ErrorCodeConstants.SERVICE_ERROR_C0124.getMessage()),

    /**
     * 缓存服务出错
     */
    CACHE_SERVICE_ERROR("C0130", ErrorCodeConstants.SERVICE_ERROR_C0130.getMessage()),

    /**
     * key 长度超过限制
     */
    KEY_EXCEED_LIMIT("C0131", ErrorCodeConstants.SERVICE_ERROR_C0131.getMessage()),

    /**
     * value 长度超过限制
     */
    VALUE_EXCEED_LIMIT("C0132", ErrorCodeConstants.SERVICE_ERROR_C0132.getMessage()),

    /**
     * 存储容量已满
     */
    STORAGE_FULL("C0133", ErrorCodeConstants.SERVICE_ERROR_C0133.getMessage()),

    /**
     * 不支持的数据格式
     */
    NOT_SUPPORT_DATA_FORMAT("C0134", ErrorCodeConstants.SERVICE_ERROR_C0134.getMessage()),

    /**
     * 配置服务出错
     */
    CONFIG_SERVICE_ERROR("C0140", ErrorCodeConstants.SERVICE_ERROR_C0140.getMessage()),

    /**
     * 网络资源服务出错
     */
    NETWORK_RESOURCE_SERVICE_ERROR("C0150", ErrorCodeConstants.SERVICE_ERROR_C0150.getMessage()),

    /**
     * VPN 服务出错
     */
    VPN_SERVICE_ERROR("C0151", ErrorCodeConstants.SERVICE_ERROR_C0151.getMessage()),

    /**
     * CDN 服务出错
     */
    CDN_SERVICE_ERROR("C0152", ErrorCodeConstants.SERVICE_ERROR_C0152.getMessage()),

    /**
     * 域名解析服务出错
     */
    DNS_SERVICE_ERROR("C0153", ErrorCodeConstants.SERVICE_ERROR_C0153.getMessage()),

    /**
     * 网关服务出错
     */
    GATEWAY_SERVICE_ERROR("C0154", ErrorCodeConstants.SERVICE_ERROR_C0154.getMessage());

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
    MiddlewareServerErrorEnum(String value, String reasonPhrase) {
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
    public static MiddlewareServerErrorEnum resolve(String value) {
        return BaseEnum.analyze(value, MiddlewareServerErrorEnum.class);
    }
}
