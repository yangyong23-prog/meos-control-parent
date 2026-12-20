package com.persagy.apccontrol.basic.model.dto.systemgraph;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 *
 * @author houyuanzhi
 * @date 2023/8/11 16:08
 */
@Data
public class GraphIconUpdateDto {

    @Schema(description = "主键id")
    private String id;

    @Schema(description = "文件url")
    private String fileUrl;

    @Schema(description = "文件url")
    private String picUrl;

    @Schema(description = "设备类编码")
    private String classCode;

    @Schema(description = "图标名称")
    private String legendName;

    @Schema(description = "图例id")
    private String legendId;

}
