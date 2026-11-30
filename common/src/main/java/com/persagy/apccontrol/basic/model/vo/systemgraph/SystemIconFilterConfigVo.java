package com.persagy.apccontrol.basic.model.vo.systemgraph;

import io.swagger.v3.oas.annotations.media.Schema;

import lombok.Data;

/**
 *
 * @author houyuanzhi
 * @date 2023/8/5 22:06
 */
@Data
public class SystemIconFilterConfigVo {

    @Schema(description = "滤镜编码")
    private String filterCode;

    @Schema(description = "滤镜名称")
    private String filterName;

    @Schema(description = "滤镜参数")
    private String filterParameter;

    @Schema(description = "备注")
    private String remarks;
}
