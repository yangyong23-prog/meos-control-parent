package com.persagy.apccontrol.basic.constant;

/**
 * 外部服务常量
 *
 * @author JiYinchuan
 * @since v5.7.0
 */
public interface ExternalServerConstant {

    /**
     * 后评估报告
     */
    String ENERGY_DDP_SERVER = "energy-ddp-server";
    /**
     * 后评估报告本地端
     */
    String ENERGY_DDP_SERVER_EDGE = "energy-ddp-server-edge";

    /**
     * ai-au-server
     */
    String AI_AU_SERVER = "ai-au-server";

    /**
     * ai-autorun-agent
     *
     * <p>developer - 崔旭彬</p>
     */
    String AI_AUTORUN_AGENT = "ai-autorun-agent";

    /**
     * meoi
     */
    String MEOI_AIM_SERVER = "meoi-aim-server";

    /**
     * 越秀定制
     *
     * <p>developer - 程传晓</p>
     */
    String CUSTOM_YX = "custom-yx";
    
    
    /**
     * 感知控制服务（云端与边缘端共用同一服务标识）
     *
     * <p>本服务向其提供壳配置、基础配置、信息点扩展设置等查询接口。</p>
     */
    String DTP_MEOS_SERVER = "dtp-meos-server";
    
    /**
     * 华润-群智能冷源插件
     *
     * <p>developer - 李梦</p>
     */
    String HR_MEOS_AUTOCONTROL_WEB_EDGE = "hr-meos-autocontrol-web-edge";

    /**
     * 华润定制
     *
     * <p>developer - 吉晓威</p>
     */
    String CUSTOM_HR = "custom-hr";

}
