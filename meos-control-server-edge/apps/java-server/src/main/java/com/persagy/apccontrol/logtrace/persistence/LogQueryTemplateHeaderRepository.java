package com.persagy.apccontrol.logtrace.persistence;

import com.baomidou.mybatisplus.spring.service.IService;
import com.persagy.apccontrol.logtrace.po.LogQueryTemplateHeaderPo;

import java.util.Collection;
import java.util.List;

public interface LogQueryTemplateHeaderRepository extends IService<LogQueryTemplateHeaderPo> {

   List<LogQueryTemplateHeaderPo> getParentDynamicHeaderByIds(Collection<Long> ids);

   List<LogQueryTemplateHeaderPo> getHeaderByTemplateId(Long templateId);

   List<LogQueryTemplateHeaderPo> queryAllTopQueryTemplateHeaderByTemplateId(Long templateId);

}
