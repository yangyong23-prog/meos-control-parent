package com.persagy.apccontrol.basic.model.vo.systemgraph;

import com.persagy.apccontrol.basic.model.enumtype.systemgraph.LegendSourceStatus;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author houyuanzhi
 * @date 2023/6/21 14:08
 */
@Data
@Schema(name = "图标库")
public class GraphIconVo {

    @Schema(description = "主键id")
    private String id;

    @Schema(description = "图例id")
    private String legendId;

    @Schema(description = "图片url")
    private String fileUrl;

    @Schema(description = "对象类code")
    private String classCode;

    @Schema(description = "图例code")
    private String legendCode;

    @Schema(description = "图标名称")
    private String legendName;

    @Schema(description = "图标状态")
    private LegendSourceStatus status;

    @Schema(description = "条件信息")
    private String condition;

}
