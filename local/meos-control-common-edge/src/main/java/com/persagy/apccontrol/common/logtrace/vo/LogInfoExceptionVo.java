package com.persagy.apccontrol.common.logtrace.vo;

import io.swagger.v3.oas.annotations.media.Schema;

import lombok.Data;

import java.util.List;

@Data
@Schema(description = "LogInfoExceptionVo")
public class LogInfoExceptionVo {

    @Schema(description = "业务对象id")
    private String businessId;

    @Schema(description = "无法查询到下级业务对象id对应的信息业务对象列表")
    private List<String> businessChildIds;

}
