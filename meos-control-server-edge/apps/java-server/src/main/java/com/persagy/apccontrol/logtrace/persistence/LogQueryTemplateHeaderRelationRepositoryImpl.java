package com.persagy.apccontrol.logtrace.persistence;

import com.baomidou.mybatisplus.spring.service.impl.ServiceImpl;
import com.persagy.apccontrol.logtrace.mapper.LogQueryTemplateHeaderRelationMapper;
import com.persagy.apccontrol.logtrace.po.LogQueryTemplateHeaderRelationPo;
import org.springframework.stereotype.Repository;

@Repository
public class LogQueryTemplateHeaderRelationRepositoryImpl extends ServiceImpl<LogQueryTemplateHeaderRelationMapper, LogQueryTemplateHeaderRelationPo> implements LogQueryTemplateHeaderRelationRepository{
}
