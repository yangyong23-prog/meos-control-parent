package com.persagy.apccontrol.basic.model.param.rwd;

import com.persagy.apccontrol.basic.model.base.BaseCheckParamProvider;
import com.persagy.apccontrol.basic.model.enumtype.RunningMonitorSecondTypeEnum;
import com.persagy.apccontrol.basic.model.enumtype.RunningMonitorTypeEnum;
import com.persagy.apccontrol.basic.model.enumtype.dtprwd.DtpRwdClassCodeEnum;
import com.persagy.apccontrol.basic.model.enumtype.dtprwd.DtpRwdObjectTypeEnum;
import com.persagy.apccontrol.basic.structure.infocodeconfig.enumeration.InfoCodeTemplateTypeEnum;
import com.persagy.apccontrol.basic.structure.infocodeconfig.model.InfoCodeTemplateTypeModel;
import com.persagy.apccontrol.basic.structure.infocodeconfig.model.tackvalue.InfoCodeTakeValueLogicRwdObjectDetailModel;
import lombok.Data;
import org.apache.commons.lang3.ObjectUtils;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;

/**
 * 对象查询参数
 *
 * @author JiYinchuan
 * @since 1.0.0
 */
@Data
public class ObjectQueryParam implements BaseCheckParamProvider {

    /**
     * 运行监测类型，可空，不传时由 {@link #toTemplateTypeModel()} 按 COMMON 兜底。
     * 不能标 @NonNull：Lombok 会将其纳入 required 构造参数并生成判空，前端不传该字段时 Jackson 反序列化直接失败
     */
    private @Nullable RunningMonitorTypeEnum runningMonitorType;

    /**
     * 运行监测类型
     */
    private @Nullable RunningMonitorSecondTypeEnum runningMonitorSecondTypeEnum;

    /**
     * 取值逻辑
     */
    @NotNull(message = "{key_faa0b7f1363a4e4189e3d01657752030}")
    private @NonNull InfoCodeTakeValueLogicRwdObjectDetailModel takeValueLogic;

    /**
     * 开始时间
     */
    private @Nullable LocalDateTime startTime;

    /**
     * 结束时间
     */
    private @Nullable LocalDateTime endTime;

    @Override
    public void checkAndSet() {
        takeValueLogic.setQueryInfoCodeConfig(null);
    }

    /**
     * 转换模版类型模型
     *
     * @return 模版类型模型
     * @since 7.250403.0
     */
    public InfoCodeTemplateTypeModel toTemplateTypeModel() {
        InfoCodeTemplateTypeModel templateTypeModel = new InfoCodeTemplateTypeModel();
        templateTypeModel.setRunningMonitorType(ObjectUtils.getIfNull(
                this.runningMonitorType, RunningMonitorTypeEnum.COMMON));
        templateTypeModel.setRunningMonitorSecondType(this.runningMonitorSecondTypeEnum);
        templateTypeModel.setTemplateType(InfoCodeTemplateTypeEnum.DEFAULT);
        templateTypeModel.setObjectType(DtpRwdObjectTypeEnum.PROJECT);
        templateTypeModel.setClassCode(DtpRwdClassCodeEnum.PROJECT.value());
        return templateTypeModel;
    }
}
