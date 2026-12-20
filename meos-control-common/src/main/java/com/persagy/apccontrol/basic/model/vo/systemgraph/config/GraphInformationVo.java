package com.persagy.apccontrol.basic.model.vo.systemgraph.config;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.util.List;

/**
 * 关系图信息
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
@Schema(name = "关系图信息")
public class GraphInformationVo {

    /**
     * 对象类编码
     */
    @Schema(description = "对象类编码")
    private String classCode;
    /**
     * 对象类
     */
    @Schema(description = "对象类名称")
    private String className;
    /**
     * 信息点
     */
    @Schema(description = "信息点名称")
    private String infoName;
    /**
     * 信息点编码
     */
    @Schema(description = "信息点编码")
    private String infoCode;
    /**
     * 信息点类型
     */
    @Schema(description = "信息点类型")
    private String infoType;
    /**
     * 展示方式
     */
    @Schema(description = "展示方式：1.直接展示；2.图标替换；3.在信息板中展示的信息点（强电图适用）")
    private long displayMode;
    /**
     * 应用图纸
     */
    @Schema(description = "应用图纸列表")
    private List<String> applicationDrawing;

    /**
     * hover是否展示
     */
    @Schema(description = "hover是否展示")
    private String hover;

}
