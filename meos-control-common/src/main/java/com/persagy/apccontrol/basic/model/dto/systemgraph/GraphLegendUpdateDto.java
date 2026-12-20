package com.persagy.apccontrol.basic.model.dto.systemgraph;

import com.persagy.apccontrol.basic.model.vo.systemgraph.GraphIconVo;
import com.persagy.apccontrol.basic.model.vo.systemgraph.LegendAnchorVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

/**
 *
 * @author houyuanzhi
 * @date 2023/8/11 16:08
 */
@Data
public class GraphLegendUpdateDto {

    /**
     * 文件url 初始化时是否需要默认值
     */
    @Schema(description = "文件url,")
    private String fileUrl;
    /**
     * 锚点
     */
    @Schema(description = "锚点")
    private List<LegendAnchorVo> anchors;

    @Schema(description = "图标列表")
    private List<GraphIconVo> iconVoList;



}
