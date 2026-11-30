package com.persagy.apccontrol.common.logtrace.vo;

import io.swagger.v3.oas.annotations.media.Schema;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;
@Data
@Schema(description = "LogNodeInfoVo")
public class LogNodeInfoVo {

    @Schema(description = "业务编码")
    private String  businessCode;


    @Schema(description = "数据节点id")
    private String  nodeId;


    @Schema(description = "业务对象id")
    private String businessId;

    @Schema(description = "业务对象关联的下级业务对象id列表")
    private List<String> businessChildIds;

    @Schema(description = "业务对象名")
    private String businessDesc;

    @Schema(description = "业务对象名", requiredMode = Schema.RequiredMode.REQUIRED)
    private String data;

    private LocalDateTime createTime;
}
