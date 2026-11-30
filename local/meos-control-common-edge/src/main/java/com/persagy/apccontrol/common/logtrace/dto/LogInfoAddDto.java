package com.persagy.apccontrol.common.logtrace.dto;

import io.swagger.v3.oas.annotations.media.Schema;


import lombok.Data;

import java.util.List;

@Schema(description = "添加日志")
@Data
public class LogInfoAddDto {

    @Schema(description = "业务应用标识", requiredMode = Schema.RequiredMode.REQUIRED)
    private String application;

    @Schema(description = "添加列表", requiredMode = Schema.RequiredMode.REQUIRED)
    private List<LogInfoDto> logInfos;


}
