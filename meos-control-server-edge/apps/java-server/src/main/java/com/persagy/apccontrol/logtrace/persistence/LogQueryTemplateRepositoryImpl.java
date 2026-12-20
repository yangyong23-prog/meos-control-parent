package com.persagy.apccontrol.logtrace.persistence;

import com.baomidou.mybatisplus.spring.service.impl.ServiceImpl;
import com.persagy.apccontrol.logtrace.mapper.LogQueryTemplateMapper;
import com.persagy.apccontrol.logtrace.po.LogQueryTemplatePo;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.List;

@Repository
public class LogQueryTemplateRepositoryImpl extends ServiceImpl<LogQueryTemplateMapper, LogQueryTemplatePo> implements LogQueryTemplateRepository {

    @Override
    public List<LogQueryTemplatePo> queryAllTopQueryTemplate(Long groupId, String application) {
        return this.getBaseMapper().queryAllTopTemplate(groupId, application);
    }

    @Override
    public List<LogQueryTemplatePo> queryAllTopQueryTemplateByGroupId(Long groupId) {
        return this.getBaseMapper().queryAllTopTemplateByGroupId(groupId);
    }

    @Override
    public List<LogQueryTemplatePo> queryTemplateByIds(Collection<Long> ids) {
        return this.getBaseMapper().selectBatchIds(ids);
    }

}
