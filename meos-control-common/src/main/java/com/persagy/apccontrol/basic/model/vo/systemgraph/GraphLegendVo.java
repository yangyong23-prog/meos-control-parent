package com.persagy.apccontrol.basic.model.vo.systemgraph;

import com.persagy.apccontrol.basic.model.dto.systemgraph.adm.CoordinateDto;
import com.persagy.apccontrol.basic.model.enumtype.systemgraph.LegendSourceStatus;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

/**
 * @author houyuanzhi
 * @date 2023/6/21 14:08
 */
@Data
@Schema(name = "图例")
public class GraphLegendVo {

    @Schema(description = "图例id")
    private String legendId;

    @Schema(description = "图例对应文件url")
    private String fileUrl;

    @Schema(description = "对象类code")
    private String classCode;

    @Schema(description = "图例code")
    private String legendCode;

    @Schema(description = "对象类类型")
    private String objType;

    @Schema(description = "图标名称")
    private String legendName;

    /**
     * 是否是小附件
     */
    @Schema(description = "是否是小附件")
    private boolean attachType;

    @Schema(description = "是否可用")
    private boolean valid;

    @Schema(description = "图标状态")
    private LegendSourceStatus status;

    /**
     * 文本框
     */
    @Schema(description = "文本框")
    private List<LegendTextVo> texts;

    /**
     * 尺寸
     */
    private CoordinateDto size;

    /**
     * 锚点
     */
    @Schema(description = "锚点")
    private List<LegendAnchorVo> anchors;


    @Schema(description = "图标列表")
    private List<GraphIconVo> iconVoList;


}
