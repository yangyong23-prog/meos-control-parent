package com.persagy.validate.utility.exception.third;

import com.persagy.framework.common.exception.ErrorCode;
import com.persagy.validate.utility.enumeration.error.third.NoticeServerErrorEnum;
import com.persagy.validate.utility.exception.ApplicationException;

/**
 * 通知服务出错自定义异常
 *
 * @author JiYinchuan
 * @see NoticeServerErrorEnum
 * @see ErrorCode
 * @since 1.0.0
 */
public class NoticeServerException extends ApplicationException {

    private static final long serialVersionUID = 1L;

    public NoticeServerException(NoticeServerErrorEnum noticeServerErrorEnum) {
        super(noticeServerErrorEnum);
    }

    public NoticeServerException(NoticeServerErrorEnum noticeServerErrorEnum, String userTip) {
        super(noticeServerErrorEnum, userTip);
    }

    public NoticeServerException(ErrorCode errorCode) {
        super(errorCode);
    }

    public NoticeServerException(ErrorCode errorCode, String userTip) {
        super(errorCode, userTip);
    }
}
