package com.persagy.apccontrol.logtrace.persistence;

import com.baomidou.mybatisplus.spring.service.impl.ServiceImpl;
import com.persagy.apccontrol.logtrace.mapper.LogQueryTemplateRelationMapper;
import com.persagy.apccontrol.logtrace.po.LogQueryTemplateRelationPo;
import org.springframework.stereotype.Repository;

@Repository
public class LogQueryTemplateRelationRepositoryImpl extends ServiceImpl<LogQueryTemplateRelationMapper, LogQueryTemplateRelationPo> implements LogQueryTemplateRelationRepository{
}
