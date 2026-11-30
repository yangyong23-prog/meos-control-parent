package com.persagy.validate.utility.exception.client;

import com.persagy.framework.common.exception.ErrorCode;
import com.persagy.validate.utility.enumeration.error.client.ResourceErrorEnum;
import com.persagy.validate.utility.exception.ApplicationException;

/**
 * 用户资源自定义异常
 *
 * @author JiYinchuan
 * @see ResourceErrorEnum
 * @see ErrorCode
 * @since 1.0.0
 */
public class ResourceException extends ApplicationException {

    private static final long serialVersionUID = 1L;

    public ResourceException(ResourceErrorEnum resourceErrorEnum) {
        super(resourceErrorEnum);
    }

    public ResourceException(ResourceErrorEnum resourceErrorEnum, String userTip) {
        super(resourceErrorEnum, userTip);
    }

    public ResourceException(ErrorCode errorCode) {
        super(errorCode);
    }

    public ResourceException(ErrorCode errorCode, String userTip) {
        super(errorCode, userTip);
    }
}
