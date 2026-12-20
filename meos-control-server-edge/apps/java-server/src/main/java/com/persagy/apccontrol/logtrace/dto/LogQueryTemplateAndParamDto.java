package com.persagy.apccontrol.logtrace.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;
import java.util.List;

@Data
@Schema(description = "根据模板和参数查询数据")
public class LogQueryTemplateAndParamDto {

    // @NotEmpty 只对字符串/集合生效，对 Long 无效，改 @NotNull 才会真正校验
    @Schema(description = "模板id", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "templateId is null")
    private Long templateId;

    @Schema(description = "参数列表")
    private List<LogQueryParamDataDto> params;

    @Schema(description = "起始时间", requiredMode = Schema.RequiredMode.REQUIRED)
    private LocalDateTime beginTime;

    @Schema(description = "结束时间", requiredMode = Schema.RequiredMode.REQUIRED)
    private LocalDateTime endTime;

    // 分页参数用包装类型 Integer：原始类型无法表达"未传"（JSON 缺失会被 Jackson 填 0），
    // 改为包装类型 + @NotNull 后，未传时由 Bean Validation 明确报错，而不是静默按 0 处理
    @Schema(description = "页面大小", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "size is null")
    private Integer size;

    @Schema(description = "当前页码", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "current is null")
    private Integer current;
}
