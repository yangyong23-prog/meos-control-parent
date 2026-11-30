package com.persagy.validate.utility.exception.third;

import com.persagy.framework.common.exception.ErrorCode;
import com.persagy.validate.utility.enumeration.error.third.DataBaseServerErrorEnum;
import com.persagy.validate.utility.exception.ApplicationException;

/**
 * 数据库服务出错自定义异常
 *
 * @author JiYinchuan
 * @see DataBaseServerErrorEnum
 * @see ErrorCode
 * @since 1.0.0
 */
public class DataBaseServerException extends ApplicationException {

    private static final long serialVersionUID = 1L;

    public DataBaseServerException(DataBaseServerErrorEnum dataBaseServerErrorEnum) {
        super(dataBaseServerErrorEnum);
    }

    public DataBaseServerException(DataBaseServerErrorEnum dataBaseServerErrorEnum, String userTip) {
        super(dataBaseServerErrorEnum, userTip);
    }

    public DataBaseServerException(ErrorCode errorCode) {
        super(errorCode);
    }

    public DataBaseServerException(ErrorCode errorCode, String userTip) {
        super(errorCode, userTip);
    }
}
