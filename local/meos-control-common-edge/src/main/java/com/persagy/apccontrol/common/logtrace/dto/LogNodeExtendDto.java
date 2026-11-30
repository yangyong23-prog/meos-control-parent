package com.persagy.apccontrol.common.logtrace.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import lombok.Data;
@Data
@Schema(description = "添加日志")
public class LogNodeExtendDto {


    @Schema(description = "信息所属")
    private String extendCode;

    @Schema(description = "信息所属名字")
    private String extendName;

    @Schema(description = "信息值")
    private String extendValue;

}
