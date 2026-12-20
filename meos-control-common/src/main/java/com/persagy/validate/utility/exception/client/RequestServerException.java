package com.persagy.validate.utility.exception.client;

import java.io.Serial;
import com.persagy.framework.common.exception.ErrorCode;
import com.persagy.validate.utility.enumeration.error.client.RequestServerErrorEnum;
import com.persagy.validate.utility.exception.ApplicationException;

/**
 * 请求服务自定义异常
 *
 * @author JiYinchuan
 * @see RequestServerErrorEnum
 * @see ErrorCode
 * @since 1.0.0
 */
public class RequestServerException extends ApplicationException {

    @Serial
    private static final long serialVersionUID = 1L;

    public RequestServerException(RequestServerErrorEnum requestServerErrorEnum) {
        super(requestServerErrorEnum);
    }

    public RequestServerException(RequestServerErrorEnum requestServerErrorEnum, String userTip) {
        super(requestServerErrorEnum, userTip);
    }

    public RequestServerException(ErrorCode errorCode) {
        super(errorCode);
    }

    public RequestServerException(ErrorCode errorCode, String userTip) {
        super(errorCode, userTip);
    }
}
