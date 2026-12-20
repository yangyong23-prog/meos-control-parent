package com.persagy.apccontrol.basic.model.vo.systemgraph.config;

import com.alibaba.fastjson.JSONObject;
import com.fasterxml.jackson.annotation.JsonIgnore;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = false)
@Schema(name = "菜单配置")
public class TreeNodeVO {
    private String name;
    private String id;

    @Schema(description = "产品模块")
    private String productModule;

    @Schema(description = "图名")
    private String imageOrProductName;

    @Schema(description = "动态菜单名称")
    private String dynamicName;

    @Schema(description = "基准对象")
    private String diagramBaseObject;

    @Schema(description = "关系图图类型")
    private String graphTypeCode;

    @Schema(description = "本地名称")
    private String localName;

    @Schema(description = "本地id")
    private String localId;

    @Schema(description = "系统id")
    private String systemId;

    @Schema(description = "对象类")
    private String classCode;

    @Schema(description = "对象类型")
    private String objType;

    @Schema(description = "菜单编码")
    private String menuCode;

    @Schema(description = "子集")
    private List<TreeNodeVO> children;

    @Schema(description = "菜单层级")
    private Integer hierarchy;

    @Schema(description = "是否定制")
    private Integer isControl;

    @Schema(description = "工况展示：显示当前系统所处的工况")
    private String currentOperatingMode;

    @Schema(description = "可监可控状态")
    private String monitoringSurveillanceStatus;

    @Schema(description = "运行模式，仅空调冷热源存在")
    private String runModeSet;

    @Schema(description = "是否隐藏供冷控制, 隐藏为true,不隐藏为false")
    private Boolean unHideCoolingControl;

    @Schema(description = "是否隐藏蓄冷控制, 隐藏为true,不隐藏为false")
    private Boolean isShowCoolStore;

    @Schema(description = "是否隐藏空调分区控制, 隐藏为true,不隐藏为false")
    private Boolean unHideAirConditioningZoneControl;

    /**
     * 有无蓄冷设备,1表示有
     */
    private Object isCoolStore;

    /**
     * 冷冻泵形式 2表示二次泵系统
     */
    private Object chillPumpType;

    @JsonIgnore
    @Schema(description = "系统判断条件")
    private JSONObject systemJudgmentCondition;

    public TreeNodeVO(String name, String id) {
        this.name = name;
        this.localName = name;
        this.id = id;
        this.children = new ArrayList<>();
    }

}
