package com.persagy.apccontrol.basic.resource.impl;

import com.baomidou.mybatisplus.spring.service.impl.ServiceImpl;
import com.persagy.apccontrol.basic.mapper.StrategyDateCfgMapper;
import com.persagy.apccontrol.basic.model.entity.strategy.StrategyDateCfg;
import com.persagy.apccontrol.basic.resource.StrategyDateCfgService;
import com.persagy.apccontrol.basic.resource.param.strategy.StrategyDateCfgQueryDaoParam;
import org.jspecify.annotations.NonNull;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 策略日期表服务实现
 *
 * @author JiYinchuan
 * @since v5.6.0
 */
@Service
public class StrategyDateCfgServiceImpl extends ServiceImpl<StrategyDateCfgMapper, StrategyDateCfg> implements StrategyDateCfgService {

    @Override
    public List<StrategyDateCfg> list(@NonNull StrategyDateCfgQueryDaoParam param) {
        return getBaseMapper().list(param);
    }
}
