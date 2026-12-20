package com.persagy.apccontrol.basic.resource;

import com.baomidou.mybatisplus.spring.service.IService;
import com.persagy.apccontrol.basic.model.entity.strategy.StrategyPlanCfg;
import com.persagy.apccontrol.basic.resource.param.strategy.StrategyPlanCfgQueryDaoParam;
import org.jspecify.annotations.NonNull;

import java.util.List;

/**
 * 策略计划表服务
 *
 * @author JiYinchuan
 * @since v5.6.0
 */
public interface StrategyPlanCfgService extends IService<StrategyPlanCfg> {

    // ------------------------- 查询相关 -------------------------

    /**
     * 查询实体列表
     *
     * @param param 查询参数
     * @return 实体列表
     * @since v5.6.0
     */
    List<StrategyPlanCfg> list(@NonNull StrategyPlanCfgQueryDaoParam param);

}
