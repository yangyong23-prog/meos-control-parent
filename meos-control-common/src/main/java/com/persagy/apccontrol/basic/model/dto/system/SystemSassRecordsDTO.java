package com.persagy.apccontrol.basic.model.dto.system;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import jakarta.validation.constraints.NotBlank;
import java.time.LocalDateTime;

/**
 * @author tangzy
 * @date 2023年03月17日 15:51
 */
@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = false)
@AllArgsConstructor
@Schema(title = "查询操作记录入参")
@ToString(callSuper = true)
public class SystemSassRecordsDTO {


    @Schema(description = "项目Id", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "{key_ccd21ed6ba89436194c304f8bdd8db01}")
    private String projectId;


    @Schema(description = "查询开始时间", requiredMode = Schema.RequiredMode.REQUIRED)
    private LocalDateTime startTime;

    @Schema(description = "查询结束时间", requiredMode = Schema.RequiredMode.REQUIRED)
    private LocalDateTime endTime;

    /**
     * 操作类型枚举字段说明: OperateTypeEnum
     */
    @Schema(description = "操作类型")
    private String operatType;

    @Schema(description ="模糊搜索关键字")
    private String word;

}
