package com.persagy.apccontrol.basic.model.vo.systemgraph;

import io.swagger.v3.oas.annotations.media.Schema;

import lombok.Data;

/**
 *
 * @author houyuanzhi
 * @date 2023/6/21 14:08
 */
@Data
@Schema(description = "图例(对外)")
public class GraphLegendGuestVo {

    @Schema(description = "图例对应文件url")
    private String fileUrl;

    @Schema(description = "对象类code")
    private String classCode;

    @Schema(description = "图标名称")
    private String legendName;

}
