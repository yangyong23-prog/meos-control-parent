package com.persagy.validate.utility.exception.third;

import com.persagy.framework.common.exception.ErrorCode;
import com.persagy.validate.utility.enumeration.error.third.DisasterRecoveryTriggerErrorEnum;
import com.persagy.validate.utility.exception.ApplicationException;

/**
 * 第三方容灾系统被触发自定义异常
 *
 * @author JiYinchuan
 * @see DisasterRecoveryTriggerErrorEnum
 * @see ErrorCode
 * @since 1.0.0
 */
public class DisasterRecoveryTriggerException extends ApplicationException {

    private static final long serialVersionUID = 1L;

    public DisasterRecoveryTriggerException(DisasterRecoveryTriggerErrorEnum disasterRecoveryTriggerErrorEnum) {
        super(disasterRecoveryTriggerErrorEnum);
    }

    public DisasterRecoveryTriggerException(DisasterRecoveryTriggerErrorEnum disasterRecoveryTriggerErrorEnum, String userTip) {
        super(disasterRecoveryTriggerErrorEnum, userTip);
    }

    public DisasterRecoveryTriggerException(ErrorCode errorCode) {
        super(errorCode);
    }

    public DisasterRecoveryTriggerException(ErrorCode errorCode, String userTip) {
        super(errorCode, userTip);
    }
}
