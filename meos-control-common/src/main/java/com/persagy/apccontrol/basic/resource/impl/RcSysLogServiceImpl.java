package com.persagy.apccontrol.basic.resource.impl;

import com.persagy.apccontrol.basic.mapper.RcSysLogMapper;
import com.persagy.apccontrol.basic.model.base.CommonConst;
import com.persagy.apccontrol.basic.model.entity.RcSysLog;
import com.persagy.apccontrol.basic.model.enumtype.system.LogTypeEnum;
import com.persagy.apccontrol.basic.model.enumtype.system.OperateTypeEnum;
import com.persagy.apccontrol.basic.resource.RcSysLogService;
import com.persagy.framework.database.service.SuperServiceImpl;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


/**
 * @author yuyao
 * @description 针对表【rc_sys_log(系统日志表)】的数据库操作Service实现
 * @createDate 2023-03-15 20:30:22
 */
@Slf4j
@Service
public class RcSysLogServiceImpl extends SuperServiceImpl<RcSysLogMapper, RcSysLog> implements RcSysLogService {

    @Override
    public RcSysLog queryLog(String projectId, LogTypeEnum type, OperateTypeEnum operateType, String memo) {
        return lambdaQuery()
                .eq(RcSysLog::getProjectId, projectId)
                .eq(RcSysLog::getLogType, type)
                .eq(RcSysLog::getOperateType, operateType)
                .eq(StringUtils.isNotBlank(memo), RcSysLog::getResultInfo, memo)
                .orderByDesc(RcSysLog::getCreateTime)
                .last(CommonConst.LIMIT_ONE)
                .one();
    }

}




