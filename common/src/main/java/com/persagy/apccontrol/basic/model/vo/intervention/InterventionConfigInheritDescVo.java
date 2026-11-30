package com.persagy.apccontrol.basic.model.vo.intervention;

import io.swagger.v3.oas.annotations.media.Schema;

import com.persagy.apccontrol.basic.structure.demand.enumeration.DemandInstanceTypeEnum;
import lombok.Data;

@Data
@Schema(description = "集成干预配置描述Vo")
public class InterventionConfigInheritDescVo {


    @Schema(description = "实例id")
    private String instanceId;

    @Schema(description = "实例名字")
    private String instanceName;

    @Schema(description = "实例类型")
    private DemandInstanceTypeEnum instanceType;
}
