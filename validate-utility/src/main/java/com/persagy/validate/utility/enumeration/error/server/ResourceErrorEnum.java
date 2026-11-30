package com.persagy.validate.utility.enumeration.error.server;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.persagy.validate.utility.enumeration.base.BaseEnum;
import com.persagy.validate.utility.enumeration.error.ErrorCodeConstants;

/**
 * 系统资源异常枚举
 *
 * @author JiYinchuan
 * @since 1.0.0
 */
public enum ResourceErrorEnum implements BaseEnum<String> {

    /**
     * 系统资源异常
     */
    RESOURCE_ERROR("B0300", ErrorCodeConstants.SYSTEM_ERROR_B0300.getMessage()),

    /**
     * 系统资源耗尽
     */
    RESOURCE_EXHAUSTION("B0310", ErrorCodeConstants.SYSTEM_ERROR_B0310.getMessage()),

    /**
     * 系统磁盘空间耗尽
     */
    INSUFFICIENT_DISK_SPACE("B0311", ErrorCodeConstants.SYSTEM_ERROR_B0311.getMessage()),

    /**
     * 系统内存耗尽
     */
    INSUFFICIENT_MEMORY_SPACE("B0312", ErrorCodeConstants.SYSTEM_ERROR_B0312.getMessage()),

    /**
     * 文件句柄耗尽
     */
    INSUFFICIENT_FILE_HANDLE("B0313", ErrorCodeConstants.SYSTEM_ERROR_B0313.getMessage()),

    /**
     * 系统连接池耗尽
     */
    INSUFFICIENT_CONNECTION_POOL("B0314", ErrorCodeConstants.SYSTEM_ERROR_B0314.getMessage()),

    /**
     * 系统线程池耗尽
     */
    INSUFFICIENT_THREAD_POOL("B0315", ErrorCodeConstants.SYSTEM_ERROR_B0315.getMessage()),

    /**
     * 系统资源访问异常
     */
    RESOURCE_ACCESS_ERROR("B0320", ErrorCodeConstants.SYSTEM_ERROR_B0320.getMessage()),

    /**
     * 系统读取磁盘文件失败
     */
    READ_THE_DISK_FILE_ERROR("B0321", ErrorCodeConstants.SYSTEM_ERROR_B0321.getMessage());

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
