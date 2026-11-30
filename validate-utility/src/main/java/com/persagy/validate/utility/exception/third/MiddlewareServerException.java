package com.persagy.validate.utility.exception.third;

import com.persagy.framework.common.exception.ErrorCode;
import com.persagy.validate.utility.enumeration.error.third.MiddlewareServerErrorEnum;
import com.persagy.validate.utility.exception.ApplicationException;

/**
 * 中间件服务出错自定义异常
 *
 * @author JiYinchuan
 * @see MiddlewareServerErrorEnum
 * @see ErrorCode
 * @since 1.0.0
 */
public class MiddlewareServerException extends ApplicationException {

    private static final long serialVersionUID = 1L;

    public MiddlewareServerException(MiddlewareServerErrorEnum middlewareServerErrorEnum) {
        super(middlewareServerErrorEnum);
    }

    public MiddlewareServerException(MiddlewareServerErrorEnum middlewareServerErrorEnum, String userTip) {
        super(middlewareServerErrorEnum, userTip);
    }

    public MiddlewareServerException(ErrorCode errorCode) {
        super(errorCode);
    }

    public MiddlewareServerException(ErrorCode errorCode, String userTip) {
        super(errorCode, userTip);
    }
}
