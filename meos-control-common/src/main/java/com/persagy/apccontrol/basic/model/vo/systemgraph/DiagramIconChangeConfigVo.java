package com.persagy.apccontrol.basic.model.vo.systemgraph;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.util.HashMap;

/**
 * 关系图图标更换配置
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
@Schema(name = "关系图图标更换配置")
public class DiagramIconChangeConfigVo {
    /**
     * 图标编号
     */
    @Schema(description = "对象类编码")
    private String legendCode;
    /**
     * 图标名称
     */
    @Schema(description = "对象类编码")
    private String legendName;
    /**
     * 信息点
     */
    @Schema(description = "对象类编码")
    private HashMap<String, String> infos;
    /**
     * 对象类
     */
    @Schema(description = "对象类编码")
    private String classCode;
    /**
     * 对象类编码
     */
    @Schema(description = "对象类编码")
    private String className;
}
