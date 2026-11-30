package com.persagy.apccontrol.common.logtrace.vo;

import io.swagger.v3.oas.annotations.media.Schema;


import com.persagy.apccontrol.common.logtrace.entity.LogGroupTemplateEntity;
import lombok.Data;

import java.util.List;
import java.util.Map;

@Data
@Schema(description = "LogQueryTemplateRecordVo")
public class LogQueryTemplateRecordVo {

    @Schema(description = "模板表头列表")
    private List<LogGroupTemplateEntity> headers;

    @Schema(description = "表格数据")
    List<Map<Long,String>> sheetData;
}
