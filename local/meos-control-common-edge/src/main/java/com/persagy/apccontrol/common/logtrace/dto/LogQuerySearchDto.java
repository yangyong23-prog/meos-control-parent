package com.persagy.apccontrol.common.logtrace.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import lombok.Data;

import jakarta.validation.constraints.NotEmpty;
import java.time.LocalDateTime;


@Schema(description = "获取日志检索模板搜索dto")
@Data
public class LogQuerySearchDto {

    @Schema(description = "模板id", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "templateId is null")
    private Long templateId;


    @Schema(description = "数据开始查询时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "beginTime is null")
    private LocalDateTime beginTime;

    @Schema(description = "数据查询结束时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "endTime is null")
    private LocalDateTime endTime;

//    @Schema(description = "业务编码", requiredMode = Schema.RequiredMode.REQUIRED)
//    private Map<String,String> param;

}
