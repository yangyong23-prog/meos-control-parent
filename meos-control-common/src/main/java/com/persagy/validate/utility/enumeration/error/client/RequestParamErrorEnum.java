package com.persagy.validate.utility.enumeration.error.client;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.persagy.validate.utility.enumeration.base.BaseEnum;
import com.persagy.validate.utility.enumeration.error.ErrorCodeConstants;

/**
 * 请求参数异常枚举
 *
 * @author JiYinchuan
 * @since 1.0.0
 */
public enum RequestParamErrorEnum implements BaseEnum<String> {

    /**
     * 用户请求参数错误
     */
    PARAMETER_ERROR("A0400", ErrorCodeConstants.USER_ERROR_A0400.getMessage()),

    /**
     * 包含非法恶意跳转链接
     */
    CONTAINS_ILLEGAL_LINKS("A0401", ErrorCodeConstants.USER_ERROR_A0401.getMessage()),

    /**
     * 无效的用户输入
     */
    INVALID_INPUT("A0402", ErrorCodeConstants.USER_ERROR_A0402.getMessage()),

    /**
     * 请求必填参数为空
     */
    PARAMETER_EMPTY("A0410", ErrorCodeConstants.USER_ERROR_A0410.getMessage()),

    /**
     * 用户订单号为空
     */
    ORDER_NUMBER_EMPTY("A0411", ErrorCodeConstants.USER_ERROR_A0411.getMessage()),

    /**
     * 订购数量为空
     */
    ORDER_QUANTITY_EMPTY("A0412", ErrorCodeConstants.USER_ERROR_A0412.getMessage()),

    /**
     * 缺少时间戳参数
     */
    TIMESTAMP_PARAMETER_EMPTY("A0413", ErrorCodeConstants.USER_ERROR_A0413.getMessage()),

    /**
     * 非法的时间戳参数
     */
    ILLEGAL_TIMESTAMP_PARAMETER("A0414", ErrorCodeConstants.USER_ERROR_A0414.getMessage()),

    /**
     * 请求参数值超出允许的范围
     */
    PARAMETER_EXCEEDS_RANGE("A0420", ErrorCodeConstants.USER_ERROR_A0420.getMessage()),

    /**
     * 参数格式不匹配
     */
    PARAMETER_FORMAT_NOT_MATCH("A0421", ErrorCodeConstants.USER_ERROR_A0421.getMessage()),

    /**
     * 地址不在服务范围
     */
    ADDRESS_NOT_IN_SERVICE("A0422", ErrorCodeConstants.USER_ERROR_A0422.getMessage()),

    /**
     * 时间不在服务范围
     */
    TIME_NOT_IN_SERVICE("A0423", ErrorCodeConstants.USER_ERROR_A0423.getMessage()),

    /**
     * 金额超出限制
     */
    AMOUNT_EXCEEDS_LIMIT("A0424", ErrorCodeConstants.USER_ERROR_A0424.getMessage()),

    /**
     * 数量超出限制
     */
    COUNT_EXCEEDS_LIMIT("A0425", ErrorCodeConstants.USER_ERROR_A0425.getMessage()),

    /**
     * 请求批量处理总个数超出限制
     */
    BATCH_PROCESSING_EXCEEDS_LIMIT("A0426", ErrorCodeConstants.USER_ERROR_A0426.getMessage()),

    /**
     * 请求 JSON 解析失败
     */
    JSON_PARSING_FAILED("A0427", ErrorCodeConstants.USER_ERROR_A0427.getMessage()),

    /**
     * 用户输入内容非法
     */
    INPUT_ILLEGAL("A0430", ErrorCodeConstants.USER_ERROR_A0430.getMessage()),

    /**
     * 包含违禁敏感词
     */
    PROHIBITED_SENSITIVE_WORDS("A0431", ErrorCodeConstants.USER_ERROR_A0431.getMessage()),

    /**
     * 图片包含违禁信息
     */
    PICTURE_PROHIBITED_INFORMATION("A0432", ErrorCodeConstants.USER_ERROR_A0432.getMessage()),

    /**
     * 文件侵犯版权
     */
    FILE_INFRINGES_COPYRIGHT("A0433", ErrorCodeConstants.USER_ERROR_A0433.getMessage()),

    /**
     * 用户操作异常
     */
    OPERATION_ERROR("A0440", ErrorCodeConstants.USER_ERROR_A0440.getMessage()),

    /**
     * 用户支付超时
     */
    PAYMENT_TIMEOUT("A0441", ErrorCodeConstants.USER_ERROR_A0441.getMessage()),

    /**
     * 确认订单超时
     */
    CONFIRM_ORDER_TIMEOUT("A0442", ErrorCodeConstants.USER_ERROR_A0442.getMessage()),

    /**
     * 订单已关闭
     */
    ORDER_CLOSED("A0443", ErrorCodeConstants.USER_ERROR_A0443.getMessage());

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
    RequestParamErrorEnum(String value, String reasonPhrase) {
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
    public static RequestParamErrorEnum resolve(String value) {
        return BaseEnum.analyze(value, RequestParamErrorEnum.class);
    }
}
