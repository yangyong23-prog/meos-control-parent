package com.persagy.validate.utility.exception.client;

import com.persagy.framework.common.exception.ErrorCode;
import com.persagy.validate.utility.enumeration.error.client.AuthorityErrorEnum;
import com.persagy.validate.utility.exception.ApplicationException;

/**
 * 访问权限自定义异常
 *
 * @author JiYinchuan
 * @see AuthorityErrorEnum
 * @see ErrorCode
 * @since 1.0.0
 */
public class AuthorityException extends ApplicationException {

    private static final long serialVersionUID = 1L;

    public AuthorityException(AuthorityErrorEnum authorityErrorEnum) {
        super(authorityErrorEnum);
    }

    public AuthorityException(AuthorityErrorEnum authorityErrorEnum, String userTip) {
        super(authorityErrorEnum, userTip);
    }

    public AuthorityException(ErrorCode errorCode) {
        super(errorCode);
    }

    public AuthorityException(ErrorCode errorCode, String userTip) {
        super(errorCode, userTip);
    }
}
