package com.persagy.validate.utility.enumeration.error.client;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.persagy.validate.utility.enumeration.base.BaseEnum;
import com.persagy.validate.utility.enumeration.error.ErrorCodeConstants;

/**
 * 用户资源异常枚举
 *
 * @author JiYinchuan
 * @since 1.0.0
 */
public enum ResourceErrorEnum implements BaseEnum<String> {

    /**
     * 用户资源异常
     */
    USER_RESOURCE_ERROR("A0600", ErrorCodeConstants.USER_ERROR_A0600.getMessage()),

    /**
     * 账户余额不足
     */
    INSUFFICIENT_BALANCE("A0601", ErrorCodeConstants.USER_ERROR_A0601.getMessage()),

    /**
     * 用户磁盘空间不足
     */
    INSUFFICIENT_DISK_SPACE("A0602", ErrorCodeConstants.USER_ERROR_A0602.getMessage()),

    /**
     * 用户内存空间不足
     */
    INSUFFICIENT_MEMORY_SPACE("A0603", ErrorCodeConstants.USER_ERROR_A0603.getMessage()),

    /**
     * 用户 OSS 容量不足
     */
    INSUFFICIENT_OSS_CAPACITY("A0604", ErrorCodeConstants.USER_ERROR_A0604.getMessage());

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
    ResourceErrorEnum(String value, String reasonPhrase) {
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
    public static ResourceErrorEnum resolve(String value) {
        return BaseEnum.analyze(value, ResourceErrorEnum.class);
    }
}
