package com.persagy.apccontrol.basic.sse;

import com.baomidou.mybatisplus.annotation.EnumValue;
import com.baomidou.mybatisplus.annotation.IEnum;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.persagy.apccontrol.basic.utils.i18n.LocaleMessageUtil;
import com.persagy.validate.utility.enumeration.base.BaseEnum;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * sse事件类型枚举
 *
 * @author zhangqiankun
 * @version 1.0.0
 * @company persagy
 * @date 2024/4/26 16:56
 */
@Getter
@AllArgsConstructor
public enum SseEmitterEventEnum implements BaseEnum<String>, IEnum<String> {

    SPACE_WITH_STATUS("SPACE_WITH_STATUS", "key_9dc289f0b78945be8ad10f777579d69f"),

    SPACE_QUALITY_STATISTICS("SPACE_QUALITY_STATISTICS", "key_2ce8c104a4264e7f983a483b99e4598b"),

    EQUIPMENT_STATUS_STATISTICS("EQUIPMENT_STATUS_STATISTICS", "key_b1bb847ad02944039c65405307e1fcef"),
    BDTP_EQUIPMENT_STATUS_STATISTICS("BDTP_EQUIPMENT_STATUS_STATISTICS", "key_d1519b5cae304741a7f401b6d0646ce1"),

    LIGHT_DEMAND_CHANGE("LIGHT_DEMAND_CHANGE","key_ec82b52972c946c4b5cb20b24daf7f66"),

    LIGHT_LOOP("LIGHT_LOOP", "key_eb0f1365e74046aaaa7cbb333e3a0391"),

    LIGHT_EQUIPMENT_STATUS("LIGHT_EQUIPMENT_STATUS", "key_72fc1ab9b06a4634ad35e0b595620e83"),

    ILLUM_INFO("ILLUM_INFO", "key_7e899a890c224faeb9b8784767e8048e"),


    LIGHT_SPACE_STATUS("LIGHT_SPACE_STATUS", "key_52ca8fd3ec3b4eba993acaee24647528"),

    LIGHTING_LAMP_FUNC_TYPE_STATUS("LIGHTING_LAMP_FUNC_TYPE_STATUS", "key_d162b179a17d45d9864abffe66aa6bc0"),

    RELEASE_INTERVENTION("RELEASE_INTERVENTION", "key_40dd435a0db648209b6964a43d355104"),

    OUTDOOR_WEATHER("OUTDOOR_WEATHER", "key_9782788f3b5d45e68592d6a57f4d491e"),

    IOT_DATA_CHANGE("IOT_DATA_CHANGE", "key_f5b57227099d45af9a5c57eb05d0df07"),

    OBJECT_TAG("OBJECT_TAG", "key_9c78f2c1885f447280f0fc9a066fa52d"),
    
    
    VENTILATION_EQUIP_STATISTICS("VENTILATION_EQUIP_STATISTICS","key_4313b7d482a24718b0642a8cda87793a"),

    /**
     * 设备业务配置
     * @deprecated 5.241002.0版本后切换到 {@link #INFO_CODE_CONFIG_EVENT}
     */
    @Deprecated
    EQUIPMENT_BUSINESS("EQUIPMENT_BUSINESS","key_6120ed31a88741b2b8f1f4f826a75913"),

    INFO_CODE_CONFIG_EVENT("INFO_CODE_CONFIG_EVENT","key_a51c9065149045a3be947a0441646f58"),

    CLOUD_IOT_DATA_CHANGE("CLOUD_IOT_DATA_CHANGE","key_aa1102560cc14f9699a435773db2cb98"),

    SECURITY_ARMING_SPACE_STATISTICS("SECURITY_ARMING_SPACE_STATISTICS","key_228691366ffd459e9b86bc62cdeb9fb7"),

    SECURITY_ACCESS_SPACE_STATISTICS("SECURITY_ACCESS_SPACE_STATISTICS","key_c96596288f8d4a59aca8facf3209f3a0"),

    SECURITY_EQUIPMENT_STATISTICS("SECURITY_EQUIPMENT_STATISTICS","key_3753bc7d3e134f758e206bbc4c9e567a"),

    SECURITY_MODEL_VIEW("SECURITY_MODEL_VIEW","key_eace1ae7784c4ce1b552f07b8ba25255"),

    SECURITY_DASH_BOARD("SECURITY_DASH_BOARD", "key_d0f578f26b7345e982f32a1e95c7607a"),

    ELEVATOR_RUNNING_TOTAL_ELELEL("ELEVATOR_RUNNING_TOTAL_ELELEL","key_73b1a6877fcc4e88b81f238f42ae4ef1"),
    ELEVATOR_RUNNING_TOTAL_ELELES("ELEVATOR_RUNNING_TOTAL_ELELES","key_e37ae92df7b44764af9f3711cf22028a"),

    PASSENGER_FLOW_HEAD_TOTAL("PASSENGER_FLOW_HEAD_TOTAL","key_a1e73823ebd74084bbe583c4b6318735"),

    PAGE_BROADCAST("PAGE_BROADCAST","key_6220d167ee484b65a4fa85b56577f186"),

    INFO_EXTEND_SET("INFO_EXTEND_SET","key_ab39715f8ae84fcdbfa1b78cab60382d"),

    INFO_CODE_CONFIG_BATCH("INFO_CODE_CONFIG_BATCH","batchQueryInfoCodeConfig"),
    INFO_CODE_CONFIG_SINGLE("INFO_CODE_CONFIG_SINGLE","queryInfoCodeConfigByObjectIds"),
    HOT_COLD_STATION_UNIT_RUNNING_PLAN("HOT_COLD_STATION_UNIT_RUNNING_PLAN","/hotColdStationStrategyIntervention/listRunningStrategy"),
    CHILLER_UNIT_RUNNING_PLAN("CHILLER_UNIT_RUNNING_PLAN","/strategyIntervention/chillerStrategy/listRunningStrategy"),
    LAST_FREEZE_PUMP_GROUP_RUNNING_PLAN("LAST_FREEZE_PUMP_GROUP_RUNNING_PLAN","/strategyIntervention/lastFreezePumpGroup/listRunningStrategy"),
    ABNORMAL_EVENT_LIST("ABNORMAL_EVENT_LIST","/running-monitor/queryAbnormalEventList"),
    SINGLE_ABNORMAL_EVENT_LIST("SINGLE_ABNORMAL_EVENT_LIST","/running-monitor/querySingleAbnormalEventList"),
    ABNORMAL_DATA_LIST("ABNORMAL_DATA_LIST","getAbnormalDataList"),

    PARKING_STATISTICS("PARKING_STATISTICS","key_9175396b5807417582f59304673398de"),
    FLOOR_PARKING_SPACE_STATISTICS("FLOOR_PARKING_SPACE_STATISTICS","key_2617e81778084ddfbaa280277800d964"),
    PARKING_SPACE_GIRD_STATISTICS("PARKING_SPACE_GIRD_STATISTICS","key_78a417d985844889bfcae0ca675762f2"),
    PARKING_EQUIP_STATISTICS("PARKING_EQUIP_STATISTICS","key_f016cf9e5edd46769024be177d4a7b82"),

    KITCHEN_RANGE_HOOD_EQUIP_STATISTICS("KITCHEN_RANGE_HOOD_EQUIP_STATISTICS","key_2ddb3740893f4f93a681e5dfe8689b78"),


    // 异常事件
    ABNORMAL_EVENT("ABNORMAL_EVENT", "key_4e717c8ec9a34332a4a5ef73d80922d8"),
    ABNORMAL_STATE("ABNORMAL_STATE","key_0f9fee9ddd534b1b9758224c834fd86b"),

    // 风险事件
    DANGER_EVENT("DANGER_EVENT","key_3909b2f3ac9a4937afaa7aebc1859190"),
    DANGER_EVENT_MONITORING_SITUATION("DANGER_EVENT_MONITORING_SITUATION","key_danger_event_monitoring_situation"),

    LIGHTING_DASHBOARD_EQUIPMENT_STATISTICS("LIGHTING_DASHBOARD_EQUIPMENT_STATISTICS", "key_9cb9b28cc4874077bb7c5d1c3c7f82b2"),
    LIGHTING_DASHBOARD("LIGHTING_DASHBOARD", "key_ef3c90ad147045038158170e993c1366"),

    RUN_CONSOLE_ALL_CONTROLLER_PARAMETER("RUN_CONSOLE_ALL_CONTROLLER_PARAMETER", "key_817cfe606e004ffa8194edc2920b637b"),
    RUN_CONSOLE_AIR_TERMINAL_ZONE_CONTROLLER_PARAMETER("RUN_CONSOLE_AIR_TERMINAL_ZONE_CONTROLLER_PARAMETER", "key_c22e5ba40a6a4d789009c07cb9995bd9"),

    AI_NOTIFY_CALC_STATUS("AI_NOTIFY_CALC_STATUS", "key_21c828edb80a46ff9bd88e0e9bb3ef5f"),

    ;

    @EnumValue
    private String value;

    private String desc;

    @Override
    public String value() {
        return value;
    }

    @Override
    public String getReasonPhrase() {
        return value;
    }

    public String getDesc() {
        return LocaleMessageUtil.getMessage(desc);
    }

    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static SseEmitterEventEnum analyze(String value) {
        return BaseEnum.analyze(value, SseEmitterEventEnum.class);
    }
}
