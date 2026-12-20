package com.persagy.apccontrol.basic.model.param.runanalysis;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import jakarta.validation.constraints.NotNull;

@Data
public class RunAnalysisReportChapterParam {
    @Schema(description = "章节code")
    @NotNull(message = "chapterCode can not be null")
    private String chapterCode;

    @Schema(description = "对象id")
    private String objectId;
}
