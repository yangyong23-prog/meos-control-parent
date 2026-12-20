package com.persagy.apccontrol.basic.model.vo.systemgraph.config;

import com.alibaba.fastjson.JSONObject;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

/**
 * 菜单配置
 *
 * @author yang
 * @version 1.0.0
 * @date 2024/3/7 11:27
 * @since 6.0.0
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = false)
@Schema(name = "菜单配置")
public class MenuConfigVo {

    @Schema(description = "一级菜单")
    private String firstlevelMenu;

    @Schema(description = "二级菜单")
    private String secondaryMenu;

    @Schema(description = "三级菜单")
    private String threeLevelMenu;

    @Schema(description = "动态菜单名称")
    private String dynamicName;

    @Schema(description = "图名/产品名")
    private String imageOrProductName;

    @Schema(description = "产品模块")
    private String productModule;

    @Schema(description = "基准对象")
    private String diagramBaseObject;

    @Schema(description = "关系图图类型")
    private String graphTypeCode;

    @Schema(description = "菜单编码")
    private String menuCode;

    @Schema(description = "对象类型")
    private String objectType;

    @Schema(description = "是否有控制")
    private int isControl;

    @Schema(description = "菜单层级")
    private int hierarchy;

    @Schema(description = "系统判断条件")
    private JSONObject systemJudgmentCondition;

}
