package com.persagy.apccontrol.logtrace.persistence;

import com.baomidou.mybatisplus.spring.service.IService;
import com.persagy.apccontrol.logtrace.po.LogQueryTemplateHeaderExtractKeyPo;

import java.util.List;

public interface LogQueryTemplateHeaderExtractKeyRepository extends IService<LogQueryTemplateHeaderExtractKeyPo> {

    List<LogQueryTemplateHeaderExtractKeyPo> getLogHeaderExtractByTemplateId(Long templateId);
}
