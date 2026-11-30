package com.persagy.validate.utility.enumeration.error.client;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.persagy.validate.utility.enumeration.base.BaseEnum;
import com.persagy.validate.utility.enumeration.error.ErrorCodeConstants;

/**
 * 用户注册异常枚举
 *
 * @author JiYinchuan
 * @since 1.0.0
 */
public enum RegisterErrorEnum implements BaseEnum<String> {

    /**
     * 用户注册错误
     */
    REGISTER_ERROR("A0100", ErrorCodeConstants.USER_ERROR_A0100.getMessage()),

    /**
     * 用户未同意隐私协议
     */
    NOT_AGREE_PRIVACY_AGREEMENT("A0101", ErrorCodeConstants.USER_ERROR_A0101.getMessage()),

    /**
     * 注册国家或地区受限
     */
    RESTRICTED_COUNTRY_OR_REGION_OF_REGISTRATION("A0102", ErrorCodeConstants.USER_ERROR_A0102.getMessage()),

    /**
     * 用户名校验失败
     */
    USERNAME_VERIFY_FAILED("A0110", ErrorCodeConstants.USER_ERROR_A0110.getMessage()),

    /**
     * 用户名已存在
     */
    USERNAME_ALREADY_EXISTS("A0111", ErrorCodeConstants.USER_ERROR_A0111.getMessage()),

    /**
     * 用户名包含敏感词
     */
    USERNAME_CONTAINS_SENSITIVE_WORDS("A0112", ErrorCodeConstants.USER_ERROR_A0112.getMessage()),

    /**
     * 用户名包含特殊字符
     */
    USERNAME_CONTAINS_SPECIAL_CHARACTERS("A0113", ErrorCodeConstants.USER_ERROR_A0113.getMessage()),

    /**
     * 密码校验失败
     */
    PASSWORD_VERIFY_FAILED("A0120", ErrorCodeConstants.USER_ERROR_A0120.getMessage()),

    /**
     * 密码长度不够
     */
    PASSWORD_LENGTH_NOT("A0121", ErrorCodeConstants.USER_ERROR_A0121.getMessage()),

    /**
     * 密码强度不够
     */
    PASSWORD_NOT_STRONG("A0122", ErrorCodeConstants.USER_ERROR_A0122.getMessage()),

    /**
     * 校验码输入错误
     */
    CODE_INPUT_ERROR("A0130", ErrorCodeConstants.USER_ERROR_A0130.getMessage()),

    /**
     * 短信校验码输入错误
     */
    SMS_CODE_INPUT_ERROR("A0131", ErrorCodeConstants.USER_ERROR_A0131.getMessage()),

    /**
     * 邮件校验码输入错误
     */
    EMAIL_CODE_INPUT_ERROR("A0132", ErrorCodeConstants.USER_ERROR_A0132.getMessage()),

    /**
     * 语音校验码输入错误
     */
    VOICE_CODE_INPUT_ERROR("A0133", ErrorCodeConstants.USER_ERROR_A0133.getMessage()),

    /**
     * 用户证件异常
     */
    USER_CERTIFICATE_ERROR("A0140", ErrorCodeConstants.USER_ERROR_A0140.getMessage()),

    /**
     * 用户证件类型未选择
     */
    USER_CERTIFICATE_TYPE_NOT_SELECTED("A0141", ErrorCodeConstants.USER_ERROR_A0141.getMessage()),

    /**
     * 大陆身份证编号校验非法
     */
    MAINLAND_ID_CARD_VERIFY_ILLEGAL("A0142", ErrorCodeConstants.USER_ERROR_A0142.getMessage()),

    /**
     * 护照编号校验非法
     */
    ILLEGAL_PASSPORT_VERIFY("A0143", ErrorCodeConstants.USER_ERROR_A0143.getMessage()),

    /**
     * 军官证编号校验非法
     */
    MILITARY_OFFICER_ID_VERIFY_ILLEGAL("A0144", ErrorCodeConstants.USER_ERROR_A0144.getMessage()),

    /**
     * 用户基本信息校验失败
     */
    BASIC_INFO_VERIFY_FAILED("A0150", ErrorCodeConstants.USER_ERROR_A0150.getMessage()),

    /**
     * 手机格式校验失败
     */
    PHONE_FORMAT_VERIFY_FAILED("A0151", ErrorCodeConstants.USER_ERROR_A0151.getMessage()),

    /**
     * 地址格式校验失败
     */
    ADDRESS_FORMAT_VERIFY_FAILED("A0152", ErrorCodeConstants.USER_ERROR_A0152.getMessage()),

    /**
     * 邮箱格式校验失败
     */
    EMAIL_FORMAT_VERIFY_FAILED("A0153", ErrorCodeConstants.USER_ERROR_A0153.getMessage());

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
    RegisterErrorEnum(String value, String reasonPhrase) {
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
    public static RegisterErrorEnum resolve(String value) {
        return BaseEnum.analyze(value, RegisterErrorEnum.class);
    }
}
