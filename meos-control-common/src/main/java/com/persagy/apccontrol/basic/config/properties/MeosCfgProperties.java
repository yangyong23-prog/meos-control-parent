package com.persagy.apccontrol.basic.config.properties;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.NestedConfigurationProperty;
import org.springframework.cloud.context.config.annotation.RefreshScope;

/**
 * 数据清理与查询时间配置
 *
 * @since v7.261102.0
 */
@Data
@ConfigurationProperties(prefix = MeosCfgProperties.KEY)
@RefreshScope
public class MeosCfgProperties {

    public static final String KEY = "meos.cfg";

    /**
     * IOT 查询配置
     */
    @NestedConfigurationProperty
    private Iot iot = new Iot();

    /**
     * runningLog 清理配置
     */
    @NestedConfigurationProperty
    private Running running = new Running();

    /**
     * 运行分析清理配置
     */
    @NestedConfigurationProperty
    private Analysis analysis = new Analysis();

    /**
     * IOT 查询配置
     */
    @Data
    public static class Iot {

        /**
         * iot 查询时间偏移量，单位分钟，默认 10
         */
        private int timeOffset = 10;
    }

    /**
     * runningLog 清理配置
     */
    @Data
    public static class Running {

        /**
         * runningLog 保留月数，默认 12
         */
        private int deleteMonthsAgoData = 12;
    }

    /**
     * 运行分析清理配置
     */
    @Data
    public static class Analysis {

        /**
         * 运行分析保留天数，默认 180
         */
        private int deleteDaysAgoData = 180;
    }
}
