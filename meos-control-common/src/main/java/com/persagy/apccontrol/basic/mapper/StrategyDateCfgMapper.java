package com.persagy.apccontrol.basic.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.persagy.apccontrol.basic.model.entity.strategy.StrategyDateCfg;
import com.persagy.apccontrol.basic.resource.param.strategy.StrategyDateCfgQueryDaoParam;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.jspecify.annotations.NonNull;

import java.util.List;

/**
 * 策略日期表Mapper
 *
 * @author JiYinchuan
 * @since v5.6.0
 */
@Mapper
public interface StrategyDateCfgMapper extends BaseMapper<StrategyDateCfg> {

    // ------------------------- 查询相关 -------------------------

    /**
     * 查询实体列表
     *
     * @param param 查询参数
     * @return 实体列表
     * @since v5.6.0
     */
    List<StrategyDateCfg> list(@NonNull @Param("param") StrategyDateCfgQueryDaoParam param);

}