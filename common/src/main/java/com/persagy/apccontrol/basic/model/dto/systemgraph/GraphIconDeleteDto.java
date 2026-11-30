package com.persagy.apccontrol.basic.model.dto.systemgraph;

import io.swagger.v3.oas.annotations.media.Schema;

import lombok.Data;

/**
 *
 * @author houyuanzhi
 * @date 2023/8/11 16:08
 */
@Data
public class GraphIconDeleteDto {

    @Schema(description = "图列id，可能包含多个图标")
    private String legendId;

    @Schema(description = "设备类编码")
    private String classCode;

    @Schema(description = "图标名称")
    private String legendName;



}
