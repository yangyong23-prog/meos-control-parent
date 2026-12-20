package com.persagy.apccontrol.logtrace.assembler;


import com.persagy.apccontrol.logtrace.entity.LogNodeRelationEntity;
import com.persagy.apccontrol.logtrace.po.LogNodeRelationPo;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface LogNodeRelationAssembler {

    LogNodeRelationPo entityToPo(LogNodeRelationEntity entity);
}
