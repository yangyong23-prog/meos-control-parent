package com.persagy.apccontrol.basic.resource.impl;

import cn.hutool.core.util.StrUtil;
import com.persagy.apccontrol.basic.mapper.RcInfoCodeCfgMapper;
import com.persagy.apccontrol.basic.model.entity.RcInfoCodeCfg;
import com.persagy.apccontrol.basic.resource.RcInfoCodeCfgService;
import com.persagy.framework.database.service.SuperServiceImpl;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @author yuyao
 * @description 针对表【rc_info_code_cfg(信息点配置 )】的数据库操作Service实现
 * @createDate 2023-03-15 20:30:22
 */
@Service
public class RcInfoCodeCfgServiceImpl extends SuperServiceImpl<RcInfoCodeCfgMapper, RcInfoCodeCfg> implements RcInfoCodeCfgService {

    @Override
    public List<RcInfoCodeCfg> queryAllInfoCodeConfigs(String classCode) {
        return this.lambdaQuery().eq(StrUtil.isNotBlank(classCode), RcInfoCodeCfg::getClassCode, classCode).list();
    }

}




