package com.persagy.apccontrol.basic.model.param.cacherwd;

import com.persagy.apccontrol.basic.model.enumtype.RunningMonitorTypeEnum;
import com.persagy.apccontrol.basic.model.enumtype.dtprwd.DtpRwdObjectTypeEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import jakarta.validation.constraints.NotNull;

/**
 * 删除白名单配置参数
 *
 * @author wxf
 * @since 7.260302.0
 */
@Data
@Schema(description = "删除白名单配置参数")
public class CacheRwdWhiteDeleteParam {

    /**
     * 运行监测类型
     */
    @NotNull(message = "运行监测类型不能为空")
    @Schema(description = "运行监测类型", required = true)
    private RunningMonitorTypeEnum runningMonitorType;

    /**
     * 对象类型
     */
    @NotNull(message = "对象类型不能为空")
    @Schema(description = "对象类型", required = true)
    private DtpRwdObjectTypeEnum objType;
}
