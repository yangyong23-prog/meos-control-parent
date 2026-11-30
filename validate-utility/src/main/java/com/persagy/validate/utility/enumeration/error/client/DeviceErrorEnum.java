package com.persagy.validate.utility.enumeration.error.client;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.persagy.validate.utility.enumeration.base.BaseEnum;
import com.persagy.validate.utility.enumeration.error.ErrorCodeConstants;

/**
 * 用户设备异常枚举
 *
 * @author JiYinchuan
 * @since 1.0.0
 */
public enum DeviceErrorEnum implements BaseEnum<String> {

    /**
     * 用户设备异常
     */
    DEVICE_ERROR("A1000", ErrorCodeConstants.USER_ERROR_A1000.getMessage()),

    /**
     * 用户相机异常
     */
    CAMERA_ERROR("A1001", ErrorCodeConstants.USER_ERROR_A1001.getMessage()),

    /**
     * 用户麦克风异常
     */
    MICROPHONE_ERROR("A1002", ErrorCodeConstants.USER_ERROR_A1002.getMessage()),

    /**
     * 用户听筒异常
     */
    EARPIECE_ERROR("A1003", ErrorCodeConstants.USER_ERROR_A1003.getMessage()),

    /**
     * 用户扬声器异常
     */
    SPEAKER_ERROR("A1004", ErrorCodeConstants.USER_ERROR_A1004.getMessage()),

    /**
     * 用户 GPS 定位异常
     */
    POSITIONING_ERROR("A1005", ErrorCodeConstants.USER_ERROR_A1005.getMessage());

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
    DeviceErrorEnum(String value, String reasonPhrase) {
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
    public static DeviceErrorEnum resolve(String value) {
        return BaseEnum.analyze(value, DeviceErrorEnum.class);
    }
}
