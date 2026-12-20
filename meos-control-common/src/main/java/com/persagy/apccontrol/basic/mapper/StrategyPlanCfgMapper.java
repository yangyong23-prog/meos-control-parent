package com.persagy.apccontrol.basic.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.persagy.apccontrol.basic.model.entity.strategy.StrategyPlanCfg;
import com.persagy.apccontrol.basic.resource.param.strategy.StrategyPlanCfgQueryDaoParam;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.jspecify.annotations.NonNull;

import java.util.List;

/**
 * 策略计划表Mapper
 *
 * @author JiYinchuan
 * @since v5.6.0
 */
@Mapper
public interface StrategyPlanCfgMapper extends BaseMapper<StrategyPlanCfg> {

    // ------------------------- 查询相关 -------------------------

    /**
     * 查询实体列表
     *
     * @param param 查询参数
     * @return 实体列表
     * @since v5.6.0
     */
    List<StrategyPlanCfg> list(@NonNull @Param("param") StrategyPlanCfgQueryDaoParam param);

}