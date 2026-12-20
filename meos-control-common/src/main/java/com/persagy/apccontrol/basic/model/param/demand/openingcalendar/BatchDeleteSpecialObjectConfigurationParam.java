package com.persagy.apccontrol.basic.model.param.demand.openingcalendar;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.experimental.FieldNameConstants;

import java.util.Set;

/**
 　　* @author weiyizhong
    * @Company yushu.biz
　　 * @date 2025/12/31 15:33
　　 * @description: 批量删除-特殊对象配置
*/
@Data
@FieldNameConstants
@Schema(title = "批量删除-特殊对象配置请求参数")
public class BatchDeleteSpecialObjectConfigurationParam {

    @Schema(description = "实例ID集合")
    private Set<String> instanceIds;

    @Schema(description = "项目id")
    private String projectId;


}
