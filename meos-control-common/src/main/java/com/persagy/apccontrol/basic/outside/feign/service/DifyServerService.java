package com.persagy.apccontrol.basic.outside.feign.service;

import com.persagy.apccontrol.basic.outside.BaseFeignClientService;
import com.persagy.apccontrol.basic.outside.dto.lighting.DifyDTO;

/**
 　　* @author weiyizhong
    * @Company yushu.biz
　　 * @date 2026/1/26 11:33
　　 * @description: 查询能耗预算相关数据
*/
public interface DifyServerService extends BaseFeignClientService {



    /**
     *
     * @param difyDTO
     * @return
     */
    void webhook(DifyDTO difyDTO);


}
