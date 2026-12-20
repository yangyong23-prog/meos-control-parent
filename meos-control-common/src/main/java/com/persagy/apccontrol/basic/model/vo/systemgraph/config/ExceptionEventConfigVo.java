package com.persagy.apccontrol.basic.model.vo.systemgraph.config;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

/**
 * 异常事件配置
 *
 * @author yang
 * @version 1.0.0
 * @date 2024/4/10 13:47
 * @since 24Q2T1-SP1
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = false)
@Schema(name = "异常事件配置")
public class ExceptionEventConfigVo {

    /**
     * 图名
     */
    @Schema(description = "图名")
    private String mapTitle;

    /**
     * 取值基础
     */
    @Schema(description = "取值基础")
    private long valueBasis;

    /**
     * 排除规则
     */
    @Schema(description = "排除规则")
    private String exclusiveRule;

    /**
     * 增加规则
     */
    @Schema(description = "增加规则")
    private String addRule;

}
