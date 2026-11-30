package com.persagy.validate.utility.enumeration.error.client;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.persagy.validate.utility.enumeration.base.BaseEnum;
import com.persagy.validate.utility.enumeration.error.ErrorCodeConstants;

/**
 * 用户当前版本异常枚举
 *
 * @author JiYinchuan
 * @since 1.0.0
 */
public enum VersionErrorEnum implements BaseEnum<String> {

    /**
     * 用户当前版本异常
     */
    VERSION_ERROR("A0800", ErrorCodeConstants.USER_ERROR_A0800.getMessage()),

    /**
     * 用户安装版本与系统不匹配
     */
    VERSION_MISMATCH("A0801", ErrorCodeConstants.USER_ERROR_A0801.getMessage()),

    /**
     * 用户安装版本过低
     */
    VERSION_IS_TOO_LOW("A0802", ErrorCodeConstants.USER_ERROR_A0802.getMessage()),

    /**
     * 用户安装版本过高
     */
    VERSION_IS_TOO_HIGH("A0803", ErrorCodeConstants.USER_ERROR_A0803.getMessage()),

    /**
     * 用户安装版本已过期
     */
    VERSION_IS_EXPIRED("A0804", ErrorCodeConstants.USER_ERROR_A0804.getMessage()),

    /**
     * 用户 API 请求版本不匹配
     */
    API_VERSION_MISMATCH("A0805", ErrorCodeConstants.USER_ERROR_A0805.getMessage()),

    /**
     * 用户 API 请求版本过高
     */
    API_VERSION_IS_TOO_HIGH("A0806", ErrorCodeConstants.USER_ERROR_A0806.getMessage()),

    /**
     * 用户 API 请求版本过低
     */
    API_VERSION_IS_TOO__LOW("A0807", ErrorCodeConstants.USER_ERROR_A0807.getMessage());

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
    VersionErrorEnum(String value, String reasonPhrase) {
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
    public static VersionErrorEnum resolve(String value) {
        return BaseEnum.analyze(value, VersionErrorEnum.class);
    }
}
