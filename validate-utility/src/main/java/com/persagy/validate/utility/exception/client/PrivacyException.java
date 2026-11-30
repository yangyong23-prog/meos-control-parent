package com.persagy.validate.utility.exception.client;

import com.persagy.framework.common.exception.ErrorCode;
import com.persagy.validate.utility.enumeration.error.client.PrivacyErrorEnum;
import com.persagy.validate.utility.exception.ApplicationException;

/**
 * 用户隐私未授权自定义异常
 *
 * @author JiYinchuan
 * @see PrivacyErrorEnum
 * @see ErrorCode
 * @since 1.0.0
 */
public class PrivacyException extends ApplicationException {

    private static final long serialVersionUID = 1L;

    public PrivacyException(PrivacyErrorEnum privacyErrorEnum) {
        super(privacyErrorEnum);
    }

    public PrivacyException(PrivacyErrorEnum privacyErrorEnum, String userTip) {
        super(privacyErrorEnum, userTip);
    }

    public PrivacyException(ErrorCode errorCode) {
        super(errorCode);
    }

    public PrivacyException(ErrorCode errorCode, String userTip) {
        super(errorCode, userTip);
    }
}
