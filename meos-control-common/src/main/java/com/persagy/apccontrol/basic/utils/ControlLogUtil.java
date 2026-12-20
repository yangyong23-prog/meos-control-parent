package com.persagy.apccontrol.basic.utils;

import lombok.extern.slf4j.Slf4j;

/**
 * 控制日志
 *
 * @author zhangqiankun
 * @version 1.0.0
 * @company persagy
 * @date 2024/1/8 11:08
 */
@Slf4j
public final class ControlLogUtil {

    public static void debug(String format, Object... arguments) {
        log.debug(format, arguments);
    }

    public static void info(String format, Object... arguments) {
        log.info(format, arguments);
    }

    public static void warn(String format, Object... arguments) {
        log.warn(format, arguments);
    }

    public static void error(String format, Object... arguments) {
        log.error(format, arguments);
    }
    public static void error(String msg, Throwable t){
        log.error(msg, t);
    }

    public static void error(String format, Object arg, Throwable e) {
        log.error(format, arg, e);
    }

}
