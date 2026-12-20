package com.persagy.apccontrol.basic.controller.shellconfig.param;

import com.persagy.apccontrol.basic.model.base.BasicsConfigTypeEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import jakarta.validation.constraints.NotNull;

/**
 * 按类型查询基础配置的参数（控制服务接口化调用）
 *
 * @author JiYinchuan
 * @since 7.261102.0
 */
@Data
@Schema(title = "按类型查询基础配置参数")
public class ListRcBasicsConfigParam {

    @NotNull(message = "{key_d4be1b60bd32403287b0a47366af7092}")
    @Schema(description = "项目ID")
    private String projectId;

    @NotNull(message = "{key_a5cd9536031f4f4e8c090154f86ef607}")
    @Schema(description = "配置类型")
    private BasicsConfigTypeEnum type;

    @Schema(description = "系统ID，可为空（空则按项目维度查询）")
    private String systemId;
}
