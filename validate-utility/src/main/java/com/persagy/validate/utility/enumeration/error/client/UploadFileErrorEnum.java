package com.persagy.validate.utility.enumeration.error.client;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.persagy.validate.utility.enumeration.base.BaseEnum;
import com.persagy.validate.utility.enumeration.error.ErrorCodeConstants;

/**
 * 用户上传文件异常枚举
 *
 * @author JiYinchuan
 * @since 1.0.0
 */
public enum UploadFileErrorEnum implements BaseEnum<String> {

    /**
     * 用户上传文件异常
     */
    UPLOAD_FILE_ERROR("A0700", ErrorCodeConstants.USER_ERROR_A0700.getMessage()),

    /**
     * 用户上传文件类型不匹配
     */
    FILE_TYPE_MISMATCH("A0701", ErrorCodeConstants.USER_ERROR_A0701.getMessage()),

    /**
     * 用户上传文件太大
     */
    FILE_SIZE_TOO_LARGE("A0702", ErrorCodeConstants.USER_ERROR_A0702.getMessage()),

    /**
     * 用户上传图片太大
     */
    IMAGE_SIZE_TOO_LARGE("A0703", ErrorCodeConstants.USER_ERROR_A0703.getMessage()),

    /**
     * 用户上传视频太大
     */
    VIDEO_SIZE_TOO_LARGE("A0704", ErrorCodeConstants.USER_ERROR_A0704.getMessage()),

    /**
     * 用户上传压缩文件太大
     */
    COMPRESSED_FILE_SIZE_TOO_LARGE("A0705", ErrorCodeConstants.USER_ERROR_A0705.getMessage());

    /**
     * 枚举值
     */
    private final String value;

    /**
     * 枚举信息
     */
    private final String reasonPhrase;

    /**
     * 构造器
     *
     * @param value        枚举值
     * @param reasonPhrase 枚举信息
     * @since 1.0.0
     */
    UploadFileErrorEnum(String value, String reasonPhrase) {
        this.value = value;
        this.reasonPhrase = reasonPhrase;
    }

    @Override
    public String value() {
        return this.value;
    }

    @Override
    public String getReasonPhrase() {
        return this.reasonPhrase;
    }

    @Override
    public String toString() {
        return this.value;
    }

    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static UploadFileErrorEnum resolve(String value) {
        return BaseEnum.analyze(value, UploadFileErrorEnum.class);
    }
}
