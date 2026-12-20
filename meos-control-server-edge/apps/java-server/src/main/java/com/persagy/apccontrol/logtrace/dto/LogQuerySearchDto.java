package com.persagy.apccontrol.logtrace.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;


@Schema(description = "获取日志检索模板搜索dto")
@Data
public class LogQuerySearchDto {

    // @NotEmpty 只对字符串/集合生效，对 Long 无效，改 @NotNull 才会真正校验
    @Schema(description = "模板id", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "templateId is null")
    private Long templateId;
    @Schema(description = "数据开始查询时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "beginTime is null")
    private LocalDateTime beginTime;

    @Schema(description = "数据查询结束时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "endTime is null")
    private LocalDateTime endTime;

//    @Schema(description = "业务编码", requiredMode = Schema.RequiredMode.REQUIRED)
//    private Map<String,String> param;

}
