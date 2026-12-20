package com.persagy.apccontrol.logtrace.persistence;

import com.baomidou.mybatisplus.spring.service.IService;
import com.persagy.apccontrol.logtrace.po.LogQueryTemplatePo;

import java.util.Collection;
import java.util.List;

public interface LogQueryTemplateRepository extends IService<LogQueryTemplatePo> {
    List<LogQueryTemplatePo> queryAllTopQueryTemplate(Long groupId,String application);
    List<LogQueryTemplatePo> queryAllTopQueryTemplateByGroupId(Long groupId);
    List<LogQueryTemplatePo> queryTemplateByIds(Collection<Long> ids);
}
