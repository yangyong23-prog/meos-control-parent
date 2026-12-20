package com.persagy.apccontrol.outside.rs;

import com.persagy.apccontrol.basic.outside.BaseFeignClientService;
import com.persagy.apccontrol.model.param.strategy.chiller.QuerySeasonOrder;

import java.time.LocalDateTime;
import java.util.TreeMap;

/**
 * 云端客户端服务
 *
 * @author JiYinchuan
 * @since v5.7.0
 */
public interface RcSaasClientService extends BaseFeignClientService {

    /**
     * 查询时间区间有的供暖工冷季
     *
     * @param param
     * @return
     */
    TreeMap<LocalDateTime, String> querySeasonByTime(QuerySeasonOrder param);

}
