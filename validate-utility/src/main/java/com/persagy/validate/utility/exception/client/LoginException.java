package com.persagy.validate.utility.exception.client;

import com.persagy.framework.common.exception.ErrorCode;
import com.persagy.validate.utility.enumeration.base.BaseEnum;
import com.persagy.validate.utility.exception.ApplicationException;

/**
 * 用户登录自定义异常
 *
 * @author JiYinchuan
 * @see ErrorCode
 * @since 1.0.0
 */
public class LoginException extends ApplicationException {

    private static final long serialVersionUID = 1L;

    public LoginException(BaseEnum<Object> baseEnum) {
        super(baseEnum);
    }

    public LoginException(BaseEnum<Object> baseEnum, String userTip) {
        super(baseEnum, userTip);
    }

    public LoginException(ErrorCode errorCode) {
        super(errorCode);
    }

    public LoginException(ErrorCode errorCode, String userTip) {
        super(errorCode, userTip);
    }
}
