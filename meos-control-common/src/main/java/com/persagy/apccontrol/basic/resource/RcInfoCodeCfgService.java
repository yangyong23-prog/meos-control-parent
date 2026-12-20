package com.persagy.apccontrol.basic.resource;

import com.persagy.apccontrol.basic.model.entity.RcInfoCodeCfg;
import com.persagy.framework.database.service.SuperService;

import java.util.List;

/**
 * @author yuyao
 * @description 针对表【rc_info_code_cfg(信息点配置 )】的数据库操作Service
 * @createDate 2023-03-15 20:30:22
 */
public interface RcInfoCodeCfgService extends SuperService<RcInfoCodeCfg> {

    /**
     * 获取当前项目所有的信息点配置
     *
     * @param classCode
     * @return
     */
    List<RcInfoCodeCfg> queryAllInfoCodeConfigs(String classCode);

}
