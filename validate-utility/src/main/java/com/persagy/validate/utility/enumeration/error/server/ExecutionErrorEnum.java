package com.persagy.validate.utility.enumeration.error.server;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.persagy.validate.utility.enumeration.base.BaseEnum;
import com.persagy.validate.utility.enumeration.error.ErrorCodeConstants;

/**
 * 系统执行超时异常枚举
 *
 * @author JiYinchuan
 * @since 1.0.0
 */
public enum ExecutionErrorEnum implements BaseEnum<String> {

    /**
     * 系统执行超时
     */
    EXECUTION_TIMEOUT("B0100", ErrorCodeConstants.SYSTEM_ERROR_B0100.getMessage()),

    /**
     * 系统订单处理超时
     */
    EXECUTION_ORDER_TIMEOUT("B0101", ErrorCodeConstants.SYSTEM_ERROR_B0101.getMessage());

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
    ExecutionErrorEnum(String value, String reasonPhrase) {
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
    public static ExecutionErrorEnum resolve(String value) {
        return BaseEnum.analyze(value, ExecutionErrorEnum.class);
    }
}
