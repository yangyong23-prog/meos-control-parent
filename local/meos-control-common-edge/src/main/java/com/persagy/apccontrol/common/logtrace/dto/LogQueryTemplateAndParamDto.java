package com.persagy.apccontrol.common.logtrace.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.Parameter;

import lombok.Data;

import jakarta.validation.constraints.NotEmpty;
import java.time.LocalDateTime;
import java.util.List;

@Data
@Schema(description = "根据模板和参数查询数据")
public class LogQueryTemplateAndParamDto {

    @Schema(description = "模板id", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "templateId is null")
    private Long templateId;

    @Schema(description = "参数列表")
    private List<LogQueryParamDataDto> params;

    @Schema(description = "起始时间", requiredMode = Schema.RequiredMode.REQUIRED)
    private LocalDateTime beginTime;

    @Schema(description = "结束时间", requiredMode = Schema.RequiredMode.REQUIRED)
    private LocalDateTime endTime;

    @Parameter(description = "页面大小", required = true)
    private int size;

    @Parameter(description = "当前页码", required = true)
    private int current;
}
