package com.persagy.apccontrol.basic.model.vo.systemgraph;

import com.persagy.apccontrol.basic.model.dto.systemgraph.adm.CoordinateDto;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 *
 * @author houyuanzhi
 * @date 2023/8/10 18:10
 */
@Data
public class LegendAnchorVo {

    /**
     * 锚点code，能指向位置
     */
    @Schema(description = "锚点code")
    private String code;

    private boolean multiple;

    @Schema(description = "锚点偏移量坐标")
    private CoordinateDto coordinateDto;
}
