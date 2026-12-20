package com.persagy.apccontrol.basic.model.vo.duty;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 给排水卡片数据
 * @author xiaofengwang
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class PowerDistributionCardDataVO extends BasicsChildCardDataVO {
    @Schema(description = "对象ID")
    private String objectId;

    @Schema(description = "对象本地名称")
    private String localName;

    @Schema(description = "负载率")
    // 字段名不动：Jackson 3 直接用字段名做 JSON 属性名，这里用 @JsonProperty 把键名固定回升级前的 luloadRate
    // 字段级 @JsonProperty 会让输出同时带 LULoadRate（getter 派生）与 luloadRate 两个键，前端按 luloadRate 读
    // @JsonAlias 只管读：兼容升级后已按 lULoadRate 写入的数据
    @JsonProperty("luloadRate")
    @JsonAlias("lULoadRate")
    private String lULoadRate;
}
