package com.persagy.apccontrol.basic.structure.demand.model.valueobject.airconditioning;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.ToString;
import lombok.experimental.FieldNameConstants;

/**
 * 空调需求配置--环境品质
 *
 * @author JiYinchuan
 * @since 5.241102.0
 */
@Data
@ToString
@FieldNameConstants
public class DemandConfigAirconditioningEnvironmentQualityObject {

    @Schema(description = "是否参与调度")
    private Boolean isParticipateInScheduling;

    @Schema(description = "是否启用湿度品质配置")
    private Boolean isRhQualityEnabled;

    @Schema(description = "是否启用压差品质配置")
    private Boolean isPressureDiffQualityEnabled;

    @Schema(description = "温度品质配置")
    private DemandConfigAirconditioningTdbQualityValueObject tdbQuality;

    @Schema(description = "二氧化碳品质配置")
    // 字段名不动：Jackson 3 直接用字段名做 JSON 属性名，这里用 @JsonProperty 把键名固定回升级前的 co2Quality
    // 字段级 @JsonProperty 会让输出同时带 CO2Quality（getter 派生）与 co2Quality 两个键，前端按 co2Quality 读
    // @JsonAlias 只管读：兜住升级后已按 cO2Quality 写入库的配置
    @JsonProperty("co2Quality")
    @JsonAlias("cO2Quality")
    private DemandConfigAirconditioningCO2QualityValueObject cO2Quality;

    @Schema(description = "湿度品质配置")
    private DemandConfigAirconditioningRhQualityValueObject rhQuality;

    @Schema(description = "压差品质配置")
    private DemandConfigAirconditioningPressureDiffQualityValueObject pressureDiffQuality;

}
