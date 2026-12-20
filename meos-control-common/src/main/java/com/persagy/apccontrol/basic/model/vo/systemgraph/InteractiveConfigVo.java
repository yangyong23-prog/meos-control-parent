package com.persagy.apccontrol.basic.model.vo.systemgraph;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

/**
 * 交互配置
 *
 * @author yang
 * @version 1.0.0
 * @date 2024/3/7 11:47
 * @since 6.0.0
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = false)
@Schema(name = "交互配置")
public class InteractiveConfigVo {

    /**
     * 点击事件
     */
    @Schema(description = "点击事件")
    private String clickEvent;
    /**
     * 交互对象类
     */
    @Schema(description = "交互对象类名称")
    private String interactiveObjectClass;
    /**
     * 交互对象编码
     */
    @Schema(description = "交互对象编码")
    private String interactiveObjectCode;
    /**
     * 跳转目标
     */
    @Schema(description = "跳转目标")
    private String jumpTarget;
    /**
     * 限制条件
     */
    @Schema(description = "限制条件")
    private String limitingCondition;
    /**
     * 图名
     */
    @Schema(description = "图名")
    private String mapTitle;
    /**
     * 跳转产品模块
     */
    @Schema(description = "跳转产品模块，根据对象类编码跳转")
    private String skipProductModule;

    @Schema(description = "系统对象id")
    private String systemObjectId;

    @Schema(description = "是否可跳转")
    private boolean canJump = true;

    @Schema(description = "关系图类型")
    private String graphTypeCode;

    @Schema(description = "关系")
    private String relation;
    @Schema(description = "关系图名称")
    private String graphName;

}
