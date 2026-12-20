package com.persagy.validate.utility.validate.range.date;

/**
 * 时间范围条件类
 *
 * @author JiYinchuan
 * @since 1.2.0
 */
public class DateRangeCondition {

    /**
     * 是否允许开始时间与结束时间同时为 {@code null}, 默认值为 [false]
     */
    protected boolean isAllowAllNull = false;

    /**
     * 是否允许开始时间与结束时间为未来时间, 默认值为 [false]
     */
    protected boolean isAllowFutureTime = false;

    /**
     * 时间容错秒数, 默认值为 [3s]
     *
     * <p>该字段是为了避免客户端的时间与服务器时间有细微不一致时提供的容错秒数
     */
    protected int faultToleranceSecond = 3;

    /**
     * 构造器
     *
     * @since 1.2.0
     */
    protected DateRangeCondition() {
    }

    /**
     * 构造器
     *
     * @param isAllowAllNull       是否允许开始时间与结束时间同时为 {@code null}
     * @param isAllowFutureTime    是否允许开始时间与结束时间为未来时间
     * @param faultToleranceSecond 时间容错秒数
     * @since 1.2.0
     */
    protected DateRangeCondition(boolean isAllowAllNull, boolean isAllowFutureTime, int faultToleranceSecond) {
        this.isAllowAllNull = isAllowAllNull;
        this.isAllowFutureTime = isAllowFutureTime;
        this.faultToleranceSecond = faultToleranceSecond;
    }

    /**
     * 获取当前类的实例
     *
     * @return 当前类的实例
     * @since 1.2.0
     */
    protected DateRangeCondition create() {
        return new DateRangeCondition(this.isAllowAllNull, this.isAllowFutureTime, this.faultToleranceSecond);
    }

    /**
     * 是否允许开始时间与结束时间同时为 {@code null}
     *
     * @return 是否允许开始时间与结束时间同时为 {@code null}
     * @since 1.2.0
     */
    protected boolean isAllowAllNull() {
        return isAllowAllNull;
    }

    /**
     * 是否允许开始时间与结束时间同时为 {@code null}
     *
     * @return 是否允许开始时间与结束时间同时为 {@code null}
     * @since 1.2.0
     */
    @SuppressWarnings("BooleanMethodIsAlwaysInverted")
    protected boolean isAllowFutureTime() {
        return isAllowFutureTime;
    }

    /**
     * 获取数据容错秒数
     *
     * @return 数据容错秒数
     * @since 1.2.2
     */
    protected int getFaultToleranceSecond() {
        return faultToleranceSecond;
    }
}
