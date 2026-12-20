package com.persagy.apccontrol.basic.model.vo.systemgraph;

import com.persagy.apccontrol.basic.model.dto.systemgraph.adm.MainPipeDto;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 *
 * @author houyuanzhi
 * @date 2024/1/8 17:43
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class MainPipeVo extends MainPipeDto {

    @Schema(description = "管线样式编码")
    private String pipelineStyleCode;

    @Schema(description = "管线名称")
    private String lineName;
}
