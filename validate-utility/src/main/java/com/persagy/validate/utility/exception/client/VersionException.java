package com.persagy.validate.utility.exception.client;

import com.persagy.framework.common.exception.ErrorCode;
import com.persagy.validate.utility.enumeration.error.client.VersionErrorEnum;
import com.persagy.validate.utility.exception.ApplicationException;

/**
 * 用户当前版本自定义异常
 *
 * @author JiYinchuan
 * @see VersionErrorEnum
 * @see ErrorCode
 * @since 1.0.0
 */
public class VersionException extends ApplicationException {

    private static final long serialVersionUID = 1L;

    public VersionException(VersionErrorEnum versionErrorEnum) {
        super(versionErrorEnum);
    }

    public VersionException(VersionErrorEnum versionErrorEnum, String userTip) {
        super(versionErrorEnum, userTip);
    }

    public VersionException(ErrorCode errorCode) {
        super(errorCode);
    }

    public VersionException(ErrorCode errorCode, String userTip) {
        super(errorCode, userTip);
    }
}
