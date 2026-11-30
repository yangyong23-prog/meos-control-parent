package com.persagy.apccontrol.common.logtrace.vo;

import io.swagger.v3.oas.annotations.media.Schema;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class LogNodeExtendVo {

    @Schema(description = "业务对象id")
    private Long id;

    @Schema(description = "信息所属节点id")
    private String nodeId;

    @Schema(description = "信息所属节点code")
    private String nodeCode;

    @Schema(description = "信息所属code")
    private String key;

    @Schema(description = "信息所属名字")
    private String name;

    @Schema(description = "信息值")
    private String value;

    @Schema(description = "创建信息")
    private LocalDateTime createTime;
}
