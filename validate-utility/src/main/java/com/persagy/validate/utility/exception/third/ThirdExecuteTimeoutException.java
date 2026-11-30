package com.persagy.validate.utility.exception.third;

import com.persagy.framework.common.exception.ErrorCode;
import com.persagy.validate.utility.enumeration.error.third.ThirdExecuteTimeoutErrorEnum;
import com.persagy.validate.utility.exception.ApplicationException;

/**
 * 第三方系统执行超时自定义异常
 *
 * @author JiYinchuan
 * @see ThirdExecuteTimeoutErrorEnum
 * @see ErrorCode
 * @since 1.0.0
 */
public class ThirdExecuteTimeoutException extends ApplicationException {

    private static final long serialVersionUID = 1L;

    public ThirdExecuteTimeoutException(ThirdExecuteTimeoutErrorEnum thirdExecuteTimeoutErrorEnum) {
        super(thirdExecuteTimeoutErrorEnum);
    }

    public ThirdExecuteTimeoutException(ThirdExecuteTimeoutErrorEnum thirdExecuteTimeoutErrorEnum, String userTip) {
        super(thirdExecuteTimeoutErrorEnum, userTip);
    }

    public ThirdExecuteTimeoutException(ErrorCode errorCode) {
        super(errorCode);
    }

    public ThirdExecuteTimeoutException(ErrorCode errorCode, String userTip) {
        super(errorCode, userTip);
    }
}
