package com.persagy.validate.utility.enumeration.error;

import com.persagy.framework.common.exception.ErrorCode;
import com.persagy.framework.common.i18n.I18nUtil;

/**
 * ErrorCodeConstants
 *
 * @author JiYinchuan
 * @since 1.6.1
 */
public interface ErrorCodeConstants extends com.persagy.framework.common.exception.enums.ErrorCodeConstants {

    ErrorCode USER_ERROR_A0204 = new ErrorCode("A0204", I18nUtil.getString("ErrorCode_A0204", "用户账户已过期"));
    ErrorCode USER_ERROR_A0205 = new ErrorCode("A0205", I18nUtil.getString("ErrorCode_A0205", "用户凭证已过期"));

}
