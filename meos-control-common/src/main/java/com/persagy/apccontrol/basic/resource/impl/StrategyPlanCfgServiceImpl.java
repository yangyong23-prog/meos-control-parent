package com.persagy.apccontrol.basic.resource.impl;

import com.baomidou.mybatisplus.spring.service.impl.ServiceImpl;
import com.persagy.apccontrol.basic.mapper.StrategyPlanCfgMapper;
import com.persagy.apccontrol.basic.model.entity.strategy.StrategyPlanCfg;
import com.persagy.apccontrol.basic.resource.StrategyPlanCfgService;
import com.persagy.apccontrol.basic.resource.param.strategy.StrategyPlanCfgQueryDaoParam;
import org.jspecify.annotations.NonNull;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 策略计划表服务实现
 *
 * @author JiYinchuan
 * @since v5.6.0
 */
@Service
public class StrategyPlanCfgServiceImpl extends ServiceImpl<StrategyPlanCfgMapper, StrategyPlanCfg> implements StrategyPlanCfgService {

    @Override
    public List<StrategyPlanCfg> list(@NonNull StrategyPlanCfgQueryDaoParam param) {
        return getBaseMapper().list(param);
    }
}
