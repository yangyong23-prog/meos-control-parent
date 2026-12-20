package com.persagy.apccontrol.basic.model.vo.systemgraph;

import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 *
 * @author houyuanzhi
 * @date 2023/8/6 21:12
 */
@Data
@Schema(name = "系统图管线样式配置")
public class PipelineRelationConfigVo extends PipelineStyleConfig{

    @Schema(description = "专业编码")
    @ExcelProperty(index = 0)
    private String majorCode;

    @Schema(description = "专业名称")
    @ExcelProperty(index = 1)
    private String majorName;

    @Schema(description = "管道类编码")
    @ExcelProperty(index = 2)
    private String pipelineCode;

    @Schema(description = "管道组编码2")
    @ExcelProperty(index = 3)
    private String pipelineCode2;

    @Schema(description = "管道组名称")
    @ExcelProperty(index = 4)
    private String pipelineName;

    @Schema(description = "图类型编码")
    @ExcelProperty(index = 5)
    private String graphCode;

    @Schema(description = "图类型名称")
    @ExcelProperty(index = 6)
    private String graphName;

    @Schema(description = "边类型编码")
    @ExcelProperty(index = 7)
    private String relCode;

    @Schema(description = "边类型名称")
    @ExcelProperty(index = 8)
    private String relName;

    @Schema(description = "是否是立管")
    @ExcelProperty(index = 9)
    private String riserMark;

    @Schema(description = "管线样式")
    @ExcelProperty(index = 10)
    private String pipelineStyleCode;

    @Schema(description = "主色")
    @ExcelProperty(index = 11)
    private String majorColor;

    @Schema(description = "管道名称")
    @ExcelProperty(index = 12)
    private String pipeName;


}
