package com.persagy.apccontrol.basic.model.vo.systemgraph;

import com.persagy.apccontrol.basic.model.enumtype.systemgraph.DmpObjTypeEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

/**
 * 阀门图标基础数据，包含中心点，方向向量，classCode
 *
 * @author mj
 * @date 2023/4/12 10:58
 */
@Schema(name = "ValveIconVo", description = "阀门图标基础数据，包含中心点，方向向量，classCode")
@Data
public class ValveIconDataVo {
    @Schema(description = "阀门类（画图形用）", requiredMode = Schema.RequiredMode.REQUIRED)
    private String classCode;
    @Schema(description = "阀门对应的管道类（标记颜色用）", requiredMode = Schema.RequiredMode.REQUIRED)
    private String pipeClassCode;
    @Schema(description = "颜色", requiredMode = Schema.RequiredMode.REQUIRED)
    private BaseColorVo colorInfo;
    @Schema(description = "中心点", requiredMode = Schema.RequiredMode.REQUIRED)
    private Point3D centerPoint;
    @Schema(description = "方向向量列表", requiredMode = Schema.RequiredMode.REQUIRED)
    private List<Point3D> vectorQuantityList;
    @Schema(description = "id", requiredMode = Schema.RequiredMode.REQUIRED)
    private String id;
    @Schema(description = "类型", requiredMode = Schema.RequiredMode.REQUIRED)
    private DmpObjTypeEnum objType = DmpObjTypeEnum.EQUIPMENT;
}
