package com.persagy.validate.utility.exception;

import com.persagy.framework.common.exception.ErrorCode;
import com.persagy.framework.common.i18n.I18nUtil;
import com.persagy.validate.utility.annotation.jsr.NonNull;
import com.persagy.validate.utility.annotation.jsr.Nullable;
import com.persagy.validate.utility.enumeration.base.BaseEnum;

import java.util.Objects;
import java.util.function.Supplier;

/**
 * 应用异常
 *
 * @author JiYinchuan
 * @see BaseEnum
 * @see ErrorCode
 * @since 1.0.0
 */
public class ApplicationException extends RuntimeException {
    private static final long serialVersionUID = 1L;

    /**
     * 默认用户提示
     */
    public static final Supplier<String> DEFAULT_ERROR_USER_TIP = () ->
            I18nUtil.getString("ErrorCode_Default_User_Tip", "后台服务异常");

    /**
     * 错误码
     */
    protected final Object errorCode;

    /**
     * 错误信息
     */
    protected final String errorMessage;

    /**
     * 用户提示信息
     */
    protected final String userTip;

    /**
     * 错误枚举
     */
    protected final BaseEnum<?> baseEnum;

    /**
     * 构造器
     *
     * @param baseEnum 枚举基类
     * @since 1.0.0
     */
    public ApplicationException(@NonNull BaseEnum<?> baseEnum) {
        super("errorCode: " + baseEnum.value() + ", errorMessage: " + baseEnum.getReasonPhrase());
        this.errorCode = baseEnum.value();
        this.errorMessage = baseEnum.getReasonPhrase();
        this.baseEnum = baseEnum;
        userTip = DEFAULT_ERROR_USER_TIP.get();
    }

    /**
     * 构造器
     *
     * @param baseEnum 枚举基类
     * @param userTip  用户提示信息
     * @since 1.0.0
     */
    public ApplicationException(@NonNull BaseEnum<?> baseEnum, @Nullable String userTip) {
        super("errorCode: " + baseEnum.value() + ", errorMessage: " + baseEnum.getReasonPhrase() + ", userTip: " + userTip);
        this.errorCode = baseEnum.value();
        this.errorMessage = baseEnum.getReasonPhrase();
        this.userTip = Objects.nonNull(userTip) && !userTip.isEmpty() ? userTip : DEFAULT_ERROR_USER_TIP.get();
        this.baseEnum = baseEnum;
    }

    /**
     * 构造器
     *
     * @param errorCode 错误码
     * @since 1.6.0
     */
    public ApplicationException(@NonNull ErrorCode errorCode) {
        this(errorCode, null);
    }

    /**
     * 构造器
     *
     * @param errorCode 错误码
     * @param userTip   用户提示信息
     * @since 1.6.0
     */
    public ApplicationException(@NonNull ErrorCode errorCode, @Nullable String userTip) {
        this(errorCode.getCode(), errorCode.getMessage(), userTip);
    }

    /**
     * 构造器
     *
     * @param errorCode    错误码
     * @param errorMessage 错误信息
     * @param userTip      用户提示信息
     * @since 1.0.0
     */
    public ApplicationException(@NonNull String errorCode, @NonNull String errorMessage, @Nullable String userTip) {
        super("errorCode: " + errorCode + ", errorMessage: " + errorMessage + ", userTip: " + userTip);
        this.errorCode = errorCode;
        this.errorMessage = errorMessage;
        this.userTip = Objects.nonNull(userTip) && !userTip.isEmpty() ? userTip : DEFAULT_ERROR_USER_TIP.get();
        this.baseEnum = new BaseEnum<Object>() {
            @Override
            @NonNull
            public String value() {
                return errorCode;
            }

            @Override
            @NonNull
            public String getReasonPhrase() {
                return errorMessage;
            }
        };
    }

    public Object getErrorCode() {
        return errorCode;
    }

    public String getErrorMessage() {
        return errorMessage;
    }

    public String getUserTip() {
        return userTip;
    }

    @NonNull
    public BaseEnum<String> getBaseEnum() {
        return new BaseEnum<String>() {
            @Override
            @NonNull
            public String value() {
                return (String) (Objects.nonNull(baseEnum) ? baseEnum.value() : errorCode);
            }

            @Override
            @NonNull
            public String getReasonPhrase() {
                return Objects.nonNull(baseEnum) ? baseEnum.getReasonPhrase() : errorMessage;
            }
        };
    }

    @Override
    public String toString() {
        return "ApplicationException{" +
                "errorCode=" + errorCode +
                ", errorMessage='" + errorMessage + '\'' +
                ", userTip='" + userTip + '\'' +
                ", baseEnum=" + baseEnum +
                '}';
    }
}
