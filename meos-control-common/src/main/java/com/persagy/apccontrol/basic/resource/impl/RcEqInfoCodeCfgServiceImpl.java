package com.persagy.apccontrol.basic.resource.impl;

import com.persagy.apccontrol.basic.mapper.RcEqInfoCodeCfgMapper;
import com.persagy.apccontrol.basic.model.entity.RcEqInfoCodeCfg;
import com.persagy.apccontrol.basic.resource.RcEqInfoCodeCfgService;
import com.persagy.framework.database.service.SuperServiceImpl;
import org.springframework.stereotype.Service;

/**
 * @author yuyao
 * @description 针对表【rc_eq_info_code_cfg(设备信息点配置 已经绑定的设备信息通过rc_info_code_cfg配置生成)】的数据库操作Service实现
 * @createDate 2023-03-15 20:30:22
 */
@Service
public class RcEqInfoCodeCfgServiceImpl extends SuperServiceImpl<RcEqInfoCodeCfgMapper, RcEqInfoCodeCfg>
        implements RcEqInfoCodeCfgService {

}




