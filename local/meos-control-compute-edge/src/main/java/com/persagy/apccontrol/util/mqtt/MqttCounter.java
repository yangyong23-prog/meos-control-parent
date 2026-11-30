package com.persagy.apccontrol.util.mqtt;
import com.persagy.apccontrol.basic.utils.i18n.LocaleMessageUtil;

import com.persagy.framework.annotation.mqtt.ConditionalOnMqttEnabled;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;
import org.springframework.stereotype.Component;

import jakarta.annotation.Resource;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ThreadPoolExecutor;

@Component
@ConditionalOnMqttEnabled
public class MqttCounter {
    
    
    @Resource
    @Qualifier("asyncSSEExecutor")
    private ThreadPoolTaskExecutor asyncSSEExecutor;
    @Resource
    @Qualifier("highPriorityMqttExecutor")
    private ThreadPoolExecutor highPriorityMqttExecutor;
    @Resource
    @Qualifier("normalPriorityMqttExecutor")
    private ThreadPoolExecutor normalPriorityMqttExecutor;
    
    /**
     * 统计 mqtt/sse 线程池队列大小
     *
     * @return 统计数量
     */
    public Map<String, Object> getExecutorQueueSize() {
        Map<String, Object> map = new HashMap<>();
        map.put(LocaleMessageUtil.getMessage("key_ac3267353cff4475aaf08ee98026a8a3"), asyncSSEExecutor.getThreadPoolExecutor().getQueue().size());
        // 暂时没用先注释 map.put("mqtt高优先级线程池队列", highPriorityMqttExecutor.getQueue().size());
        map.put(LocaleMessageUtil.getMessage("key_53c5863fe78c48b7a994edc12c9b5746"), normalPriorityMqttExecutor.getQueue().size());
        
        // ys-mqtt-starter（HiveMQ 原生客户端）不再暴露 Disruptor 环形队列，原“mqtt 队列”统计项随之移除

        return map;
    }
    
}
