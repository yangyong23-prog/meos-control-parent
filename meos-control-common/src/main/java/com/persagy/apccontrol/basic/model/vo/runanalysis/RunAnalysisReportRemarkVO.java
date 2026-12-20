package com.persagy.apccontrol.basic.model.vo.runanalysis;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 *
 * @description:
 * @author: wxf
 * @create: 2026-01-19 17:37
 **/
@Data
public class RunAnalysisReportRemarkVO {

    private String id;

    @Schema(description = "报告id")
    private String reportId;

    @Schema(description = "对象id")
    private String objectId;

    @Schema(description = "自定义键")
    private String customKey;

    @Schema(description = "备注")
    private String remark;
}