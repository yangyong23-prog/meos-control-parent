package com.persagy.apccontrol.basic.model.vo.systemgraph;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

/**
 * 模板树
 *
 * @author MAF
 * @date 2024/06/25
 */
@Data
public class TemplateTreeVO {

    /**
     * 编码
     */
    @Schema(description = "编码")
    private String code;
    /**
     * 名称
     */
    @Schema(description = "名称")
    private String name;
    /**
     * 父id
     */
    @Schema(description = "父id")
    private String parentId;
    /**
     * 模板id
     */
//    @Schema(description = "模板id")
//    private String templateId;
    /**
     * 系统图类型
     */
    @Schema(description = "系统图类型")
    private String systemGraphCode;
    /**
     * 更新状态
     */
    @Schema(description = "更新标识，0未更新，1更新")
    private Boolean updateFlag;

    @Schema(description = "图名")
    private String  graphName;

    /**
     * 小孩
     */
    private List<TemplateTreeVO> children;
}
