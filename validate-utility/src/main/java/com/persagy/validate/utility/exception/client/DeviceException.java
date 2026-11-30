package com.persagy.validate.utility.exception.client;

import com.persagy.framework.common.exception.ErrorCode;
import com.persagy.validate.utility.enumeration.error.client.DeviceErrorEnum;
import com.persagy.validate.utility.exception.ApplicationException;

/**
 * 用户隐私未授权自定义异常
 *
 * @author JiYinchuan
 * @see DeviceErrorEnum
 * @see ErrorCode
 * @since 1.0.0
 */
public class DeviceException extends ApplicationException {

    private static final long serialVersionUID = 1L;

    public DeviceException(DeviceErrorEnum deviceErrorEnum) {
        super(deviceErrorEnum);
    }

    public DeviceException(DeviceErrorEnum deviceErrorEnum, String userTip) {
        super(deviceErrorEnum, userTip);
    }

    public DeviceException(ErrorCode errorCode) {
        super(errorCode);
    }

    public DeviceException(ErrorCode errorCode, String userTip) {
        super(errorCode, userTip);
    }
}
