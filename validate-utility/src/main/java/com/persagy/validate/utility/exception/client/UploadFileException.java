package com.persagy.validate.utility.exception.client;

import com.persagy.framework.common.exception.ErrorCode;
import com.persagy.validate.utility.enumeration.error.client.UploadFileErrorEnum;
import com.persagy.validate.utility.exception.ApplicationException;

/**
 * 用户上传文件自定义异常
 *
 * @author JiYinchuan
 * @see UploadFileErrorEnum
 * @see ErrorCode
 * @since 1.0.0
 */
public class UploadFileException extends ApplicationException {

    private static final long serialVersionUID = 1L;

    public UploadFileException(UploadFileErrorEnum uploadFileErrorEnum) {
        super(uploadFileErrorEnum);
    }

    public UploadFileException(UploadFileErrorEnum uploadFileErrorEnum, String userTip) {
        super(uploadFileErrorEnum, userTip);
    }

    public UploadFileException(ErrorCode errorCode) {
        super(errorCode);
    }

    public UploadFileException(ErrorCode errorCode, String userTip) {
        super(errorCode, userTip);
    }
}
