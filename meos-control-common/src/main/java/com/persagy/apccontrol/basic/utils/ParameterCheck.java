package com.persagy.apccontrol.basic.utils;

import com.persagy.framework.common.enums.ResponseCode;
import com.persagy.framework.common.exception.BusinessException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.util.CollectionUtils;

import java.util.Date;
import java.util.List;

/**
 * 参数校验工具
 *
 * @author yuyao
 */
@Slf4j
public class ParameterCheck {

    /**
     * 判断方法
     *
     * @param isTrue       是否为true
     * @param errorMessage 为true的异常信息
     */
    public static void isTrue(boolean isTrue, String errorMessage) {
        if (isTrue) {
            throw new BusinessException(ResponseCode.USER_ERROR_A0400.getCode(), errorMessage);
        }
    }

    /**
     * 判断方法
     *
     * @param isFalse      是否为 False
     * @param errorMessage 为true的异常信息
     */
    public static void isFalse(boolean isFalse, String errorMessage) {
        if (!isFalse) {
            throw new BusinessException(ResponseCode.USER_ERROR_A0400.getCode(), errorMessage);
        }
    }


    /**
     * 判断方法
     *
     * @param obj          是否为null
     * @param errorMessage 为true的异常信息
     */
    public static void isNull(Object obj, String errorMessage) {
        if (obj == null) {
            throw new BusinessException(ResponseCode.USER_ERROR_A0400.getCode(), errorMessage);
        }
    }

    /**
     * 判断方法
     *
     * @param obj          是否不为空
     * @param errorMessage 为true的异常信息
     */
    public static void isNotNull(Object obj, String errorMessage) {
        if (obj != null) {
            throw new BusinessException(ResponseCode.USER_ERROR_A0400.getCode(), errorMessage);
        }
    }

    /**
     * @param date1
     * @param date2
     * @return boolean
     * @description: 时间校验先后顺序
     * @date 2022/8/26 18:35
     * @author cs
     */
    public static void isDateBefore(Date date1, Date date2, String errorMessage) {
        boolean b = false;
        if (date1 != null && date2 != null) {
            b = date1.before(date2);
        }

        if (!b) {
            throw new BusinessException(ResponseCode.USER_ERROR_A0400.getCode(), errorMessage);
        }
    }


    /**
     * 判断方法
     *
     * @param list         是否不为null
     * @param errorMessage 为true的异常信息
     */
    public static void listIsNotNull(List list, String errorMessage) {
        if (!CollectionUtils.isEmpty(list)) {
            throw new BusinessException(ResponseCode.USER_ERROR_A0400.getCode(), errorMessage);
        }
    }


}
