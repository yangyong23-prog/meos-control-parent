package com.persagy.validate.utility.exception.client;

import java.io.Serial;
import com.persagy.framework.common.exception.ErrorCode;
import com.persagy.validate.utility.enumeration.error.client.RequestParamErrorEnum;
import com.persagy.validate.utility.exception.ApplicationException;

/**
 * 请求参数自定义异常
 *
 * @author JiYinchuan
 * @see RequestParamErrorEnum
 * @see ErrorCode
 * @since 1.0.0
 */
public class RequestParamException extends ApplicationException {

    @Serial
    private static final long serialVersionUID = 1L;

    public RequestParamException(RequestParamErrorEnum requestParamErrorEnum) {
        super(requestParamErrorEnum);
    }

    public RequestParamException(RequestParamErrorEnum requestParamErrorEnum, String userTip) {
        super(requestParamErrorEnum, userTip);
    }

    public RequestParamException(ErrorCode errorCode) {
        super(errorCode);
    }

    public RequestParamException(ErrorCode errorCode, String userTip) {
        super(errorCode, userTip);
    }
}
