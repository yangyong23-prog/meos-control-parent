package com.persagy.apccontrol.basic.model.vo.systemgraph;

import io.swagger.v3.oas.annotations.media.Schema;

import com.persagy.apccontrol.basic.model.dto.rwd.DtpRwdObjectDTO;
import lombok.Data;

import java.util.List;

/**
 *
 * @author houyuanzhi
 * @date 2023/9/15 15:39
 */
@Data
public class SystemGraphModelVo {
    @Schema(description = "设备实例列表")
    List<DtpRwdObjectDTO> equipments;

    @Schema(description = "空间实例列表")
    List<DtpRwdObjectDTO> spaces;

    @Schema(description = "系统实例列表")
    List<DtpRwdObjectDTO> systems;
}
