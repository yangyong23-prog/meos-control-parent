package com.persagy.apccontrol.basic.utils;

import com.persagy.apccontrol.basic.model.base.CommonConst;
import com.persagy.framework.common.context.ContextUtil;
import org.apache.commons.lang.StringUtils;
import org.springframework.stereotype.Component;

/**
 * @Author : yuyao
 * @Date : 2022/3/28 11:01 PM
 * @Description ：
 */
@Component
public class UserUtils {

    public static String getUserId() {
        if (StringUtils.isBlank(ContextUtil.getUserId())) {
            return CommonConst.SYSTEM;
        }
        return ContextUtil.getUserId();
    }

    public static String getUserName() {
        if (StringUtils.isBlank(ContextUtil.getUserName())) {
            return CommonConst.SYSTEM_NAME;
        }
        return UrlUtil.getURLDecoderString(ContextUtil.getUserName());
    }

}
