package com.persagy.validate.utility.enumeration.error.client;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.persagy.validate.utility.enumeration.base.BaseEnum;
import com.persagy.validate.utility.enumeration.error.ErrorCodeConstants;

/**
 * 用户隐私未授权异常枚举
 *
 * @author JiYinchuan
 * @since 1.0.0
 */
public enum PrivacyErrorEnum implements BaseEnum<String> {

    /**
     * 用户隐私未授权异常
     */
    PRIVACY_ERROR("A0900", ErrorCodeConstants.USER_ERROR_A0900.getMessage()),

    /**
     * 用户隐私未签署
     */
    PRIVACY_UNSIGNED("A0901", ErrorCodeConstants.USER_ERROR_A0901.getMessage()),

    /**
     * 用户摄像头未授权
     */
    UNAUTHORIZED_CAMERA("A0902", ErrorCodeConstants.USER_ERROR_A0902.getMessage()),

    /**
     * 用户相机未授权
     */
    CAMERA_NOT_AUTHORIZED("A0903", ErrorCodeConstants.USER_ERROR_A0903.getMessage()),

    /**
     * 用户图片库未授权
     */
    ALBUM_NOT_AUTHORIZED("A0904", ErrorCodeConstants.USER_ERROR_A0904.getMessage()),

    /**
     * 用户文件未授权
     */
    FILE_NOT_AUTHORIZED("A0905", ErrorCodeConstants.USER_ERROR_A0905.getMessage()),

    /**
     * 用户位置信息未授权
     */
    LOCATION_NOT_AUTHORIZED("A0906", ErrorCodeConstants.USER_ERROR_A0906.getMessage()),

    /**
     * 用户通讯录未授权
     */
    ADDRESS_BOOK_NOT_AUTHORIZED("A0907", ErrorCodeConstants.USER_ERROR_A0907.getMessage());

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
    PrivacyErrorEnum(String value, String reasonPhrase) {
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
    public static PrivacyErrorEnum resolve(String value) {
        return BaseEnum.analyze(value, PrivacyErrorEnum.class);
    }
}
