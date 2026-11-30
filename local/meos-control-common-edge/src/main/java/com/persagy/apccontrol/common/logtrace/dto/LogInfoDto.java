package com.persagy.apccontrol.common.logtrace.dto;

import io.swagger.v3.oas.annotations.media.Schema;


import lombok.Data;

import jakarta.validation.constraints.NotEmpty;
import java.time.LocalDateTime;
import java.util.List;

@Schema(description = "日志详细信息")
@Data
public class LogInfoDto {


    @Schema(description = "业务编码", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "businessCode is null")
    private String  businessCode;

    @Schema(description = "业务对象id", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "businessId is null")
    private String businessId;

    @Schema(description = "业务对象关联的下级业务对象id列表")
    private List<String> businessChildIds;

    @Schema(description = "业务对象名")
    private String businessDesc;

    @Schema(description = "业务对象对应的时间")
    private LocalDateTime businessTime;

    @Schema(description = "业务对象名", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "data is null")
    private List<LogNodeExtendDto>  data;
}
