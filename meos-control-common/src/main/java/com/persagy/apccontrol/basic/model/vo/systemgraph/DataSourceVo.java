package com.persagy.apccontrol.basic.model.vo.systemgraph;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.experimental.Accessors;

/**
 * @author mj
 * @date 2021/11/4 15:28
 */
@Schema(name = "DataSourceVo", description = "对应字典数据信息点的dataSource")
@Data
@Accessors(chain = true)
public class DataSourceVo {
    @Schema(description = "code", requiredMode = Schema.RequiredMode.REQUIRED)
    private String code;
    @Schema(description = "name", requiredMode = Schema.RequiredMode.REQUIRED)
    private String name;

}
