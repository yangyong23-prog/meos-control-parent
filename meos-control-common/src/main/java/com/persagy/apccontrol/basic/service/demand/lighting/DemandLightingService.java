package com.persagy.apccontrol.basic.service.demand.lighting;

import com.persagy.apccontrol.basic.model.enumtype.RunningMonitorSecondTypeEnum;
import com.persagy.apccontrol.basic.model.param.demand.DemandAddParam;
import com.persagy.apccontrol.basic.model.vo.demand.lighting.FeedbackConsistencyConflictVO;
import com.persagy.apccontrol.basic.structure.demand.enumeration.DemandTemplateTypeEnum;
import org.jspecify.annotations.Nullable;
import org.jspecify.annotations.NonNull;

import jakarta.validation.Valid;
import java.util.List;

/**
 * 照明需求服务
 *
 * @author JiYinchuan
 * @since 24Q1 T3S1-5.17.0
 */
public interface DemandLightingService {

    /**
     * 通过运行监控类型计算照明配置结果
     *
     * @param type    运行监控二级类型
     * @param groupId 编组ID
     * @since 7.260801.0
     */
    void resultComputeDemandLightingResult(RunningMonitorSecondTypeEnum type, Long groupId);

    /**
     * 反馈调节条件多空间一致性校验（返回冲突详情）
     *
     * @param param 需求配置新增参数（与保存接口入参一致）
     * @return 冲突列表，空列表表示无冲突
     * @since 7.260801.0
     */
    List<FeedbackConsistencyConflictVO> feedbackConsistencyCheck(
            @NonNull @Valid DemandAddParam param);

}