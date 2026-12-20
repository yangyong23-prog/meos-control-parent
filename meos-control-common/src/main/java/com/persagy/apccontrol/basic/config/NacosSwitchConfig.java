package com.persagy.apccontrol.basic.config;

import com.persagy.apccontrol.basic.config.properties.CommonProperties;
import com.persagy.apccontrol.basic.config.properties.MeosCfgProperties;
import com.persagy.apccontrol.basic.config.properties.SwitchProperties;
import com.persagy.apccontrol.basic.config.properties.UpdateProperties;
import com.persagy.apccontrol.basic.utils.DailyStringCounter;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.cloud.context.scope.refresh.RefreshScopeRefreshedEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

/**
 * nacos 配置的开关 支持热刷新
 *
 * <p>保留原有 getter 签名作为门面，配置项统一由
 * {@link SwitchProperties}、{@link MeosCfgProperties}、{@link UpdateProperties}、
 * {@link CommonProperties} 承载。</p>
 */
@Component
@Data
@RefreshScope
@RequiredArgsConstructor(onConstructor_ = @Autowired)
public class NacosSwitchConfig {

    private final SwitchProperties switchProperties;

    private final MeosCfgProperties meosCfgProperties;

    private final UpdateProperties updateProperties;

    private final CommonProperties commonProperties;

    // region ------------------------- 原字段 getter 兼容 -------------------------

    /**
     * 是否启用缓存的开关 默认开启
     */
    public Boolean getAsyncRefreshTemplateSwitch() {
        return this.switchProperties.getAsyncRefreshTemplate();
    }

    /**
     * 默认为开启状态，代表有yiheng-server-edge
     */
    public Boolean getYihengServerSwitch() {
        return this.switchProperties.getYihengServer();
    }

    /**
     * 是否 meos-ai 平台，默认否；meos-ai 平台无相关上游服务，
     * 置 true 后停用相关后台任务并屏蔽异常/风险事件查询与推送
     */
    public Boolean getMeosAi() {
        // 平台归属改由共享配置 x-common-cloud.yml 的 common.platform 判定，不再依赖各服务私有的 switch.meosAi
        return "meosai".equalsIgnoreCase(this.commonProperties.getPlatform());
    }

    public Boolean getUpdateSystemGraph() {
        return this.updateProperties.getSystem().getGraph();
    }

    /**
     * iot 查询时间偏移量 默认 10 分钟
     * 单位分钟
     */
    public int getIOT_TIME_OFFSET() {
        return this.meosCfgProperties.getIot().getTimeOffset();
    }

    /**
     * 默认为开启状态，统计SSE/MQTT 的推数耗时和总数
     */
    public Boolean getDailyStringCounter() {
        return this.switchProperties.getDailyStringCounter();
    }

    /**
     * 统计SSE/MQTT 的推数耗时 超过几秒记录 默认1 秒
     */
    public long getDailyStringCounterTimeout() {
        return this.switchProperties.getDailyStringCounterTimeout();
    }

    /**
     * 末端是否继续加载空间数量开关配置 默认 500
     */
    public int getAirDialogContinueLoadSpaceNumber() {
        return this.switchProperties.getAirDialogContinueLoad().getSpaceNumber();
    }

    /**
     * 开启中持续时间 默认  40 分钟
     */
    public int getOpenTimeOfDuration() {
        return this.switchProperties.getOpen().getTimeOfDuration();
    }

    /**
     * 效率的精度配置 默认 1d
     */
    public String getBdtpTimeTypeEfficiency() {
        return this.switchProperties.getBdtp().getTimeType().getEfficiency();
    }

    /**
     * runningLog 保留几个月的数据 默认 12 个月
     */
    public int getRunningDeleteMonthsAgoData() {
        return this.meosCfgProperties.getRunning().getDeleteMonthsAgoData();
    }

    /**
     * 运行分析 保留多少天的数据 默认 180 天
     */
    public int getAnalysisDeleteDaysAgoData() {
        return this.meosCfgProperties.getAnalysis().getDeleteDaysAgoData();
    }

    // endregion

    /**
     * 传递时间 获取IOT 偏移后的时间
     *
     * @param time
     * @return
     */
    public LocalDateTime getIotTimeOffset(LocalDateTime time) {
        return time.minusMinutes(this.getIOT_TIME_OFFSET());
    }

    // region ------------------------- 配置刷新 -------------------------

    /**
     * 当配置刷新时会调用此方法
     * 配置方式
     * # 开启 Spring Boot Actuator
     * management.endpoints.enabled-by-default: true
     * # 暴露 refresh 端点
     * management.endpoints.web.exposure.include: refresh
     * switch.dailyStringCounterTimeout: 0
     */
    @EventListener(RefreshScopeRefreshedEvent.class)
    public void onConfigRefresh() {
        DailyStringCounter.SWITCH = this.getAsyncRefreshTemplateSwitch();
        DailyStringCounter.timeout = this.getDailyStringCounterTimeout();
    }

    // endregion
}
