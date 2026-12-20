package com.persagy.apccontrol.logtrace.persistence;

import com.baomidou.mybatisplus.spring.service.IService;
import com.persagy.apccontrol.logtrace.po.LogNodeExtendPo;

import java.util.Collection;
import java.util.List;

public interface LogNodeExtendRepository extends IService<LogNodeExtendPo> {


    List<LogNodeExtendPo> listByNodeIds(Collection<Long> nodeIds);



}
