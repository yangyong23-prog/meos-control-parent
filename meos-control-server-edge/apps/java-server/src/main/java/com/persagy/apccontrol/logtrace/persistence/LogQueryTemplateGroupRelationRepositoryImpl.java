package com.persagy.apccontrol.logtrace.persistence;

import com.baomidou.mybatisplus.spring.service.impl.ServiceImpl;
import com.persagy.apccontrol.logtrace.mapper.LogQueryTemplateGroupRelationMapper;
import com.persagy.apccontrol.logtrace.po.LogQueryTemplateGroupRelationPo;
import org.springframework.stereotype.Repository;

@Repository
public class LogQueryTemplateGroupRelationRepositoryImpl extends ServiceImpl<LogQueryTemplateGroupRelationMapper, LogQueryTemplateGroupRelationPo> implements LogQueryTemplateGroupRelationRepository{
}
