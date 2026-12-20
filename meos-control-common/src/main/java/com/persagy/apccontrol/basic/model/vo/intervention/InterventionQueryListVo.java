package com.persagy.apccontrol.basic.model.vo.intervention;

import com.persagy.apccontrol.basic.model.base.InstanceTypeEnum;
import com.persagy.apccontrol.basic.structure.intervention.model.InterventionConfigData;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

@Data
public class InterventionQueryListVo<T extends InterventionConfigData> {

    @Schema(description = "实例id")
    private String instanceId;

    @Schema(description = "实例类型")
    private InstanceTypeEnum instanceType;

    @Schema(description = "干预配置列表")
    private List<InterventionConfigVo<T>> configList;

}
