package com.persagy.apccontrol.basic.resource;

import com.baomidou.mybatisplus.spring.service.IService;
import com.persagy.apccontrol.basic.model.entity.strategy.StrategyCfg;
import com.persagy.apccontrol.basic.resource.param.strategy.StrategyCfgQueryDaoParam;
import org.jspecify.annotations.NonNull;

import java.util.List;

/**
 * 策略配置表服务
 *
 * @author JiYinchuan
 * @since v5.6.0
 */
public interface StrategyCfgService extends IService<StrategyCfg> {

    // ------------------------- 查询相关 -------------------------

    /**
     * 查询实体列表
     *
     * @param param 查询参数
     * @return 实体列表
     * @since v5.6.0
     */
    List<StrategyCfg> list(@NonNull StrategyCfgQueryDaoParam param);

}
