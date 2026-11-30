package com.persagy.validate.utility.exception.server;

import com.persagy.framework.common.exception.ErrorCode;
import com.persagy.validate.utility.enumeration.error.server.ExecutionErrorEnum;
import com.persagy.validate.utility.exception.ApplicationException;

/**
 * 系统执行超时自定义异常
 *
 * @author JiYinchuan
 * @see ExecutionErrorEnum
 * @see ErrorCode
 * @since 1.0.0
 */
public class ExecutionException extends ApplicationException {

    private static final long serialVersionUID = 1L;

    public ExecutionException(ExecutionErrorEnum executionErrorEnum) {
        super(executionErrorEnum);
    }

    public ExecutionException(ExecutionErrorEnum executionErrorEnum, String userTip) {
        super(executionErrorEnum, userTip);
    }

    public ExecutionException(ErrorCode errorCode) {
        super(errorCode);
    }

    public ExecutionException(ErrorCode errorCode, String userTip) {
        super(errorCode, userTip);
    }
}
