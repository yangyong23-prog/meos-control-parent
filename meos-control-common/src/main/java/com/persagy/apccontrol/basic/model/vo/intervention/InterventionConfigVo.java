package com.persagy.apccontrol.basic.model.vo.intervention;

import com.persagy.apccontrol.basic.model.base.InstanceTypeEnum;
import com.persagy.apccontrol.basic.model.enumtype.RunningMonitorSecondTypeEnum;
import com.persagy.apccontrol.basic.structure.intervention.enumeration.InterventionStatusEnum;
import com.persagy.apccontrol.basic.structure.intervention.model.InterventionConfigData;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
@Schema(name = "干预配置Vo")
public class InterventionConfigVo<T extends InterventionConfigData> {


    @Schema(description = "干预配置id")
    private Long id;

    @Schema(description = "被干预的实例id")
    private String instanceId;

    @Schema(description = "干预起始时间")
    private LocalDateTime beginTime;

    @Schema(description = "干预具体的配置")
    private T configData;

    @Schema(description = "结束时间")
    private LocalDateTime endTime;

    @Schema(description = "干预配置描述")
    private List<InterventionConfigInheritDescVo> inherit;

    @Schema(description = "实例类型")
    private InstanceTypeEnum instanceType;


    @Schema(description = "干预原因")
    private String reason;

    @Schema(description = "干预类型")
    private RunningMonitorSecondTypeEnum runningMonitorSecondType;

    @Schema(description = "干预状态", requiredMode = Schema.RequiredMode.REQUIRED)
    private InterventionStatusEnum status;
}
