package com.persagy.apccontrol.basic.model.vo.systemgraph;

import com.persagy.apccontrol.basic.model.dto.systemgraph.adm.CoordinateDto;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 管道节点
 * @author houyuanzhi
 * @date 2023/6/28 17:11
 */
@Data
@Schema(name = "管道节点（二通三通）")
public class LineNodeVo {

    /**
     * 节点坐标
     */
    @Schema(description = "节点坐标")
    private CoordinateDto coordinateDto;

    /**
     * 管道标记（上）
     */
    @Schema(description = "管道标记（上）")
    private boolean lineMarkUp = false;

    /**
     * 管道线条样式（上）
     */
    @Schema(description = "管道线条样式（上）")
    private String pipelineStyleCodeUp;

    /**
     * 管道标记（下）
     */
    @Schema(description = "管道标记（下）")
    private boolean lineMarkDown = false;

    /**
     * 管道线条样式（下）
     */
    @Schema(description = "管道线条样式（下）")
    private String pipelineStyleCodeDown;

    /**
     * 管道标记（左）
     */
    @Schema(description = "管道标记（左）")
    private boolean lineMarkLeft = false;

    /**
     * 管道线条样式（左）
     */
    @Schema(description = "管道线条样式（左）")
    private String pipelineStyleCodeLeft;

    /**
     * 管道标记（右）
     */
    @Schema(description = "管道标记（右）")
    private boolean lineMarkRight = false;

    /**
     * 管道线条样式（右）
     */
    @Schema(description = "管道线条样式（右）")
    private String pipelineStyleCodeRight;

}
