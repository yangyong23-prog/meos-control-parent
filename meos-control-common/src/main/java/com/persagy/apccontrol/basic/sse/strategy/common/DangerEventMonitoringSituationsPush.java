package com.persagy.apccontrol.basic.sse.strategy.common;

import tools.jackson.databind.ObjectMapper;
import com.persagy.apccontrol.basic.config.NacosSwitchConfig;
import com.persagy.apccontrol.basic.outside.dto.riskevent.InstanceTreeMonitoringSituationChangeMsgDTO;
import com.persagy.apccontrol.basic.sse.SseEmitterEventEnum;
import com.persagy.apccontrol.basic.sse.SseEmitterObject;
import com.persagy.apccontrol.basic.sse.SseSubscribeParam;
import com.persagy.apccontrol.basic.sse.strategy.AbstractSseEventStrategyTemplate;
import com.persagy.apccontrol.basic.utils.i18n.LocaleMessageUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.collections4.MapUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import jakarta.validation.ValidationException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;


/**
 * 异常事件
 *
 * @author LiuYang
 * @date 2024/10/25 15:38
 * @since v5.241002.0
 */
@Slf4j
@Component(value = "DANGER_EVENT_MONITORING_SITUATION")
@RequiredArgsConstructor(onConstructor_ = @Autowired)
public class DangerEventMonitoringSituationsPush extends AbstractSseEventStrategyTemplate {

    private final ObjectMapper objectMapper;
    private final NacosSwitchConfig nacosSwitchConfig;

    @Override
    protected SseEmitterEventEnum getEventType() {
        return SseEmitterEventEnum.DANGER_EVENT_MONITORING_SITUATION;
    }

    @Override
    protected String getRedisLockKey(String eventKey, Object condition) {
        return String.format("DANGER_EVENT_MONITORING_SITUATION:%s", condition);
    }

    @Override
    protected SseEmitterObject getSseEmitterObject(SseSubscribeParam param, Object condition) {
        // meos-ai 平台无异常/风险事件服务，屏蔽推送
        if (Boolean.TRUE.equals(nacosSwitchConfig.getMeosAi())) {
            return null;
        }
        // 风险事件监控情况推送
        if (condition instanceof InstanceTreeMonitoringSituationChangeMsgDTO) {
            Map<SseEmitterEventEnum, Object> eventParamMap = param.getEventParamMap();
            if (MapUtils.isEmpty(eventParamMap) || !eventParamMap.containsKey(getEventType())) {
                throw new ValidationException(LocaleMessageUtil.getMessage("key_d52365bcc194407cabe816747b2bb8d1"));
            }
            try {
                Object object = eventParamMap.get(getEventType());
                InstanceTreeMonitoringSituationChangeMsgDTO dto = (InstanceTreeMonitoringSituationChangeMsgDTO) condition;
                List<InstanceTreeMonitoringSituationChangeMsgDTO> data = dto.getData();
                if (CollectionUtils.isEmpty(data)) {
                    return null;
                }
                List<String> instanceTreeIds = objectMapper.readValue(objectMapper.writeValueAsString(object),
                        ArrayList.class);
                List<InstanceTreeMonitoringSituationChangeMsgDTO> pushData = data.stream().filter(instanceTreeStatus -> instanceTreeIds.contains(instanceTreeStatus.getInstanceTreeId()))
                        .collect(Collectors.toList());
                return SseEmitterObject.builder()
                        .projectId(param.getProjectId())
                        .eventType(getEventType())
                        .data(pushData)
                        .build();
            } catch (Exception e) {
                log.error("", e);
            }

        }
        return null;
    }

}
