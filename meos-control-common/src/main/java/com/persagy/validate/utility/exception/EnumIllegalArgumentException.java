package com.persagy.validate.utility.exception;

import java.io.Serial;

/**
 * 枚举非法论证异常
 *
 * @author JiYinchuan
 * @since 1.0.0
 */
public class EnumIllegalArgumentException extends IllegalArgumentException {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 默认错误信息-不支持的枚举值
     */
    public static final String UNSUPPORTED_VALUE_MESSAGE = "不支持的枚举值";

    public EnumIllegalArgumentException() {
        super(UNSUPPORTED_VALUE_MESSAGE);
    }

    public EnumIllegalArgumentException(String s) {
        super(s);
    }

    public EnumIllegalArgumentException(String message, Throwable cause) {
        super(message, cause);
    }

    public EnumIllegalArgumentException(Throwable cause) {
        super(cause);
    }
}
