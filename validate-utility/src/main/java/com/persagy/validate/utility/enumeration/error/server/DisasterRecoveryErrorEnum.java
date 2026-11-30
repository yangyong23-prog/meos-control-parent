package com.persagy.validate.utility.enumeration.error.server;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.persagy.validate.utility.enumeration.base.BaseEnum;
import com.persagy.validate.utility.enumeration.error.ErrorCodeConstants;

/**
 * 系统容灾功能被触发异常枚举
 *
 * @author JiYinchuan
 * @since 1.0.0
 */
public enum DisasterRecoveryErrorEnum implements BaseEnum<String> {

    /**
     * 系统容灾功能被触发
     */
    TRIGGER_DISASTER_RECOVERY("B0200", ErrorCodeConstants.SYSTEM_ERROR_B0200.getMessage()),

    /**
     * 系统限流
     */
    TRIGGER_LIMITING("B0210", ErrorCodeConstants.SYSTEM_ERROR_B0210.getMessage()),

    /**
     * 系统功能降级
     */
    TRIGGER_DOWNGRADE("B0220", ErrorCodeConstants.SYSTEM_ERROR_B0220.getMessage());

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
    DisasterRecoveryErrorEnum(String value, String reasonPhrase) {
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
    public static DisasterRecoveryErrorEnum resolve(String value) {
        return BaseEnum.analyze(value, DisasterRecoveryErrorEnum.class);
    }
}
