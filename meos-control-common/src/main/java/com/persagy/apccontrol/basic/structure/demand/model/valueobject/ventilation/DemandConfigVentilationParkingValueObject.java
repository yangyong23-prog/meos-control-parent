package com.persagy.apccontrol.basic.structure.demand.model.valueobject.ventilation;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.persagy.apccontrol.basic.model.base.domain.ValueObject;
import com.persagy.apccontrol.basic.structure.demand.enumeration.DemandInstanceTypeEnum;
import com.persagy.validate.utility.executor.ObjectExecutor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;
import org.jspecify.annotations.NonNull;

import java.math.BigDecimal;

/**
 * 通风需求-停车场配置值对象
 *
 * @author JiYinchuan
 * @since 5.241002.0
 */
@Data
@Accessors(chain = true)
@EqualsAndHashCode(callSuper = true)
public class DemandConfigVentilationParkingValueObject
        extends BaseDemandConfigVentilationValueObject
        implements ValueObject {

    /**
     * CO浓度目标值
     *
     * <p>一般是根据国家标准或者资管标准确定
     */
    // 字段名不动：Jackson 3 直接用字段名做 JSON 属性名，这里用 @JsonProperty 把键名固定回升级前的 cotarget
    // 字段级 @JsonProperty 会让输出同时带 COTarget（getter 派生）与 cotarget 两个键，前端按 cotarget 读
    // @JsonAlias 只管读：兜住升级后已按 cOTarget 写入库的配置
    @JsonProperty("cotarget")
    @JsonAlias("cOTarget")
    private BigDecimal cOTarget;

    @Override
    public void fillDefaultConfig(@NonNull DemandInstanceTypeEnum instanceType) {
        if (instanceType == DemandInstanceTypeEnum.PROJECT) {
            ObjectExecutor.nullExecute(this.getParticipateFeedbackAdjust(), () -> this.setParticipateFeedbackAdjust(false));
            ObjectExecutor.nullExecute(this.getCOTarget(), () -> this.setCOTarget(BigDecimal.valueOf(30)));
        }
    }
}
