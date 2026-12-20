package com.persagy.apccontrol.basic.service.impl;

import cn.hutool.core.collection.CollectionUtil;
import com.persagy.apccontrol.basic.model.dto.ObjectClassCodeDTO;
import com.persagy.apccontrol.basic.outside.dto.riskevent.CheckDeviceInfoDTO;
import com.persagy.apccontrol.basic.outside.dto.riskevent.ExceptionEventEquipDTO;
import com.persagy.apccontrol.basic.service.MeoiAimServerService;
import com.persagy.apccontrol.basic.service.systemgraph.impl.RiskEventService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 类功能描述
 *
 * @author zhangqiankun
 * @version 1.0.0
 * @company persagy
 * @date 2024/4/17 14:45
 */
@Service
@Slf4j
public class MeoiAimServerServiceImpl implements MeoiAimServerService {

    @Autowired
    private RiskEventService riskEventService;

    @Override
    public List<ExceptionEventEquipDTO> queryRiskEventList(String groupCode, String projectId, List<ObjectClassCodeDTO> objectClassCodeDTOS) {
        CheckDeviceInfoDTO checkDeviceInfoDTO = new CheckDeviceInfoDTO();
        checkDeviceInfoDTO.setResultIot(false);
        checkDeviceInfoDTO.setIotDataRequestVos(objectClassCodeDTOS);
        return queryIotAndRiskEventList(groupCode, projectId, checkDeviceInfoDTO);
    }

    @Override
    public List<ExceptionEventEquipDTO> queryIotAndRiskEventList(String groupCode, String projectId, CheckDeviceInfoDTO infoDTO) {
        if (CollectionUtil.isEmpty(infoDTO.getIotDataRequestVos())) {
            return null;
        }
        return this.riskEventService.queryRiskEventList(infoDTO);
    }


}
