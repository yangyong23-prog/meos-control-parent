package com.persagy.apccontrol.basic.model.vo.systemgraph;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author wangPing
 * @date 2023-08-28
 **/
@Data
public class EquipmentBoxInfo {

    @Schema(description = "格子位置")
    private Integer boxIndex;
    @Schema(description = "数量减半标识")
    private Boolean halveFlag;
}
