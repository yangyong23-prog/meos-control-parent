package com.persagy.validate.utility.exception.client;

import com.persagy.framework.common.exception.ErrorCode;
import com.persagy.validate.utility.enumeration.error.client.RegisterErrorEnum;
import com.persagy.validate.utility.exception.ApplicationException;

/**
 * 用户注册自定义异常
 *
 * @author JiYinchuan
 * @see RegisterErrorEnum
 * @see ErrorCode
 * @since 1.0.0
 */
public class RegisterException extends ApplicationException {

    private static final long serialVersionUID = 1L;

    public RegisterException(RegisterErrorEnum registerErrorEnum) {
        super(registerErrorEnum);
    }

    public RegisterException(RegisterErrorEnum registerErrorEnum, String userTip) {
        super(registerErrorEnum, userTip);
    }

    public RegisterException(ErrorCode errorCode) {
        super(errorCode);
    }

    public RegisterException(ErrorCode errorCode, String userTip) {
        super(errorCode, userTip);
    }
}
