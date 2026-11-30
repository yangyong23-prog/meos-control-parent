package com.persagy.apccontrol.common.logtrace.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import lombok.Data;

@Data
@Schema(description = "查询模板参数数据")
public class LogQueryParamDataDto {

    @Schema(description = "节点node")
    private String nodecode;

    @Schema(description = "节点key")
    private String key ;

    @Schema(description = "信息所属节点id")
    private String name;

    @Schema(description = "信息所属节点id")
    private int type;

    @Schema(description = "信息所属节点id")
    private String value;

}
