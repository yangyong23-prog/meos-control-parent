package com.persagy.validate.utility.exception.server;

import com.persagy.framework.common.exception.ErrorCode;
import com.persagy.validate.utility.enumeration.error.server.DisasterRecoveryErrorEnum;
import com.persagy.validate.utility.exception.ApplicationException;

/**
 * 系统容灾功能被触发自定义异常
 *
 * @author JiYinchuan
 * @see DisasterRecoveryErrorEnum
 * @see ErrorCode
 * @since 1.0.0
 */
public class DisasterRecoveryException extends ApplicationException {

    private static final long serialVersionUID = 1L;

    public DisasterRecoveryException(DisasterRecoveryErrorEnum disasterRecoveryErrorEnum) {
        super(disasterRecoveryErrorEnum);
    }

    public DisasterRecoveryException(DisasterRecoveryErrorEnum disasterRecoveryErrorEnum, String userTip) {
        super(disasterRecoveryErrorEnum, userTip);
    }

    public DisasterRecoveryException(ErrorCode errorCode) {
        super(errorCode);
    }

    public DisasterRecoveryException(ErrorCode errorCode, String userTip) {
        super(errorCode, userTip);
    }
}
