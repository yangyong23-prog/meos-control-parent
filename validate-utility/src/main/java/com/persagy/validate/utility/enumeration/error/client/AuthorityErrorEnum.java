package com.persagy.validate.utility.enumeration.error.client;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.persagy.validate.utility.enumeration.base.BaseEnum;
import com.persagy.validate.utility.enumeration.error.ErrorCodeConstants;

/**
 * 访问权限异常枚举
 *
 * @author JiYinchuan
 * @since 1.0.0
 */
public enum AuthorityErrorEnum implements BaseEnum<String> {

    /**
     * 访问权限异常
     */
    AUTHORITY_ERROR("A0300", ErrorCodeConstants.USER_ERROR_A0300.getMessage()),

    /**
     * 访问未授权
     */
    UNAUTHORIZED("A0301", ErrorCodeConstants.USER_ERROR_A0301.getMessage()),

    /**
     * 正在授权中
     */
    AUTHORIZING("A0302", ErrorCodeConstants.USER_ERROR_A0302.getMessage()),

    /**
     * 用户授权申请被拒绝
     */
    AUTHORITY_REJECTED("A0303", ErrorCodeConstants.USER_ERROR_A0303.getMessage()),

    /**
     * 因访问对象隐私设置被拦截
     */
    BLOCKED_DUE_TO_PRIVACY_SETTINGS("A0310", ErrorCodeConstants.USER_ERROR_A0310.getMessage()),

    /**
     * 授权已过期
     */
    AUTHORITY_EXPIRED("A0311", ErrorCodeConstants.USER_ERROR_A0311.getMessage()),

    /**
     * 无权限使用 API
     */
    NO_PERMISSION_TO_USE_API("A0312", ErrorCodeConstants.USER_ERROR_A0312.getMessage()),

    /**
     * 用户访问被拦截
     */
    ACCESS_BLOCKED("A0320", ErrorCodeConstants.USER_ERROR_A0320.getMessage()),

    /**
     * 黑名单用户
     */
    BLACKLISTED_USER("A0321", ErrorCodeConstants.USER_ERROR_A0321.getMessage()),

    /**
     * 账号被冻结
     */
    ACCOUNT_IS_FROZEN("A0322", ErrorCodeConstants.USER_ERROR_A0322.getMessage()),

    /**
     * 非法 IP 地址
     */
    ILLEGAL_IP_ADDRESS("A0323", ErrorCodeConstants.USER_ERROR_A0323.getMessage()),

    /**
     * 网关访问受限
     */
    GATEWAY_ACCESS_RESTRICTED("A0324", ErrorCodeConstants.USER_ERROR_A0324.getMessage()),

    /**
     * 地域黑名单
     */
    BLACKLISTED_REGIONAL("A0325", ErrorCodeConstants.USER_ERROR_A0325.getMessage()),

    /**
     * 服务已欠费
     */
    SERVICE_ARREARS("A0330", ErrorCodeConstants.USER_ERROR_A0330.getMessage()),

    /**
     * 用户签名异常
     */
    USER_SIGNATURE_ERROR("A0340", ErrorCodeConstants.USER_ERROR_A0340.getMessage()),

    /**
     * RSA 签名错误
     */
    RSA_SIGNATURE_ERROR("A0341", ErrorCodeConstants.USER_ERROR_A0341.getMessage());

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
    AuthorityErrorEnum(String value, String reasonPhrase) {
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
    public static AuthorityErrorEnum resolve(String value) {
        return BaseEnum.analyze(value, AuthorityErrorEnum.class);
    }
}
