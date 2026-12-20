package com.persagy.apccontrol.basic.config.properties;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.NestedConfigurationProperty;
import org.springframework.cloud.context.config.annotation.RefreshScope;

/**
 * 开关配置文件
 *
 * @since v7.261102.0
 */
@Data
@ConfigurationProperties(prefix = SwitchProperties.KEY)
@RefreshScope
public class SwitchProperties {

    public static final String KEY = "switch";

    // region ------------------------- 基础开关 -------------------------

    /**
     * 是否启用缓存异步刷新模板，默认开启
     */
    private Boolean asyncRefreshTemplate = true;

    /**
     * 是否存在 yiheng-server-edge，默认存在
     */
    private Boolean yihengServer = true;

    /**
     * 是否统计 SSE/MQTT 的推数耗时和总数，默认开启
     */
    private Boolean dailyStringCounter = true;

    /**
     * 推数耗时统计阈值，单位秒，默认 1 秒
     */
    private long dailyStringCounterTimeout = 1;

    // endregion

    // region ------------------------- 末端 -------------------------

    /**
     * 末端继续加载数量配置
     */
    @NestedConfigurationProperty
    private AirDialogContinueLoad airDialogContinueLoad = new AirDialogContinueLoad();

    /**
     * 开启中持续时间配置
     */
    @NestedConfigurationProperty
    private Open open = new Open();

    // endregion

    // region ------------------------- BDTP -------------------------

    /**
     * BDTP 配置
     */
    @NestedConfigurationProperty
    private Bdtp bdtp = new Bdtp();

    // endregion

    /**
     * 末端继续加载数量配置
     */
    @Data
    public static class AirDialogContinueLoad {

        /**
         * 继续加载的空间数量，默认 500
         */
        private int spaceNumber = 500;
    }

    /**
     * 开启中持续时间配置
     */
    @Data
    public static class Open {

        /**
         * 开启中持续时间，单位分钟，默认 40
         */
        private int timeOfDuration = 40;
    }

    /**
     * BDTP 配置
     */
    @Data
    public static class Bdtp {

        /**
         * BDTP 时间类型配置
         */
        @NestedConfigurationProperty
        private TimeType timeType = new TimeType();
    }

    /**
     * BDTP 时间类型配置
     */
    @Data
    public static class TimeType {

        /**
         * 效率精度，默认 1d
         */
        private String efficiency = "1d";
    }
}
