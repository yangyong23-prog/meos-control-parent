package com.persagy.apccontrol.server;

import cn.hutool.core.util.BooleanUtil;
import cn.hutool.core.util.StrUtil;
import com.google.common.collect.Lists;
import com.persagy.apccontrol.basic.config.ProjectCfg;
import com.persagy.apccontrol.basic.model.entity.RcCalculateResult;
import com.persagy.apccontrol.basic.model.entity.RcRunningLog;
import com.persagy.apccontrol.basic.model.entity.RunningLog;
import com.persagy.apccontrol.config.properties.MysqlCfgProperties;
import com.persagy.apccontrol.model.vo.PaasDataCacheVo;
import com.persagy.apccontrol.opt.OptRunningLogUploader;
import com.persagy.apccontrol.outside.feign.PaasDatatransferClient;
import com.persagy.framework.common.context.ContextUtil;
import com.persagy.framework.common.util.json.JsonUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 边到云数据同步
 *
 * @author zhangqiankun
 * @version 1.0.0
 * @company persagy
 * @date 2024/7/10 17:40
 */
@Slf4j
@Component
public class PaasDatatransferServer {

    @Autowired
    private MysqlCfgProperties mysqlCfgProperties;

    @Autowired
    private ProjectCfg projectCfg;

    @Autowired
    private PaasDatatransferClient paasDatatransferClient;

    /** opt 分支 B1：switch.opt.runningLogQueue 打开时运行日志改为入本地队列异步合批发送 */
    @Lazy
    @Autowired(required = false)
    private OptRunningLogUploader optRunningLogUploader;

    /**
     * 主库名（含 Nacos 环境后缀），与 JDBC URL、租户库前缀同源；
     * 同步目标 schema 必须跟随实际库名，写死 _meos_control 会在带后缀环境把数据发错库
     */
    @Value("${persagy.db_name.meos_control:meos_control}")
    private String schemaName;

    /**
     * 同步运行日志到kafka，进而写入数据到云边数据库
     *
     * @param groupCode
     * @param runningLogs
     */
    public boolean sendLogDataToKafka(String groupCode, List<RcRunningLog> runningLogs) {
        boolean result = true;
        groupCode = StrUtil.isBlank(groupCode) ? projectCfg.getGroupCode() : groupCode;

        try {
            LocalDateTime localDateTime = LocalDateTime.now();
            List<PaasDataCacheVo> paasDataCacheVos = new ArrayList<>();
            for (RcRunningLog runningLog : runningLogs) {
                runningLog.setSynTime(localDateTime);
                paasDataCacheVos.add(getKafkaMessage(groupCode, runningLog, this.mysqlCfgProperties.getDatabase().getTenantCaseSensitive()));
            }
            //log.info("运行日志-同步数据: {}", JsonUtils.toJson(paasDataCacheVos));
            List<List<PaasDataCacheVo>> partition = Lists.partition(paasDataCacheVos, 100);
            for (List<PaasDataCacheVo> list : partition) {
                this.paasDatatransferClient.sendDataToKafka(list);
            }
        } catch (Exception e) {
            result = false;
            log.error("运行日志云边同步异常", e);
        }
        return result;
    }

    /**
     * 同步运行日志到kafka，进而写入数据到云边数据库
     *
     * @param groupCode
     * @param runningLog
     */
    public boolean sendLogDataToKafka(String groupCode, RcRunningLog runningLog) {
        boolean result = true;
        groupCode = StrUtil.isBlank(groupCode) ? projectCfg.getGroupCode() : groupCode;

        if (runningLog != null) {
            try {
                PaasDataCacheVo kafkaMessage = getKafkaMessage(groupCode, runningLog, this.mysqlCfgProperties.getDatabase().getTenantCaseSensitive());
                this.paasDatatransferClient.sendDataToKafka(Lists.newArrayList(kafkaMessage));
            } catch (Exception e) {
                result = false;
                log.error("运行日志云边同步异常，异常数据: {}", e);
                log.error("运行日志云边同步异常，异常数据: {}", JsonUtils.toJson(runningLog));
            }
        }

        return result;
    }
    
    /**
     * 转换为kafka所需要的实体类（目标 schema 按配置主库名拼接，含环境后缀；因依赖注入字段改为实例方法）
     *
     * @param groupCode 集团编码
     * @param runningLog 运行日志
     * @param tenantUpper 租户库名是否大小写敏感
     * @return kafka 消息实体
     */
    public PaasDataCacheVo getKafkaMessage(String groupCode, RunningLog runningLog, Boolean tenantUpper) {
        PaasDataCacheVo paasDataCacheVo = new PaasDataCacheVo();
        
        // key
        String tenant = BooleanUtil.isTrue(tenantUpper) ? groupCode : groupCode.toLowerCase();
        PaasDataCacheVo.PaasDataCacheKey paasDataCacheKey = new PaasDataCacheVo.PaasDataCacheKey();
        paasDataCacheKey.setId(runningLog.getId().toString());
        paasDataCacheKey.setPaas_table("running_log");
        paasDataCacheKey.setPaas_schema(tenant + "_" + schemaName);
        paasDataCacheVo.setKey(JsonUtils.toJson(paasDataCacheKey));
        
        // value
        Map<String, Object> valueMap = new HashMap<>();
        valueMap.put("id", runningLog.getId());
        valueMap.put("project_id", runningLog.getProjectId());
        valueMap.put("type", runningLog.getType().value());
        valueMap.put("object_id", runningLog.getObjectId());
        valueMap.put("object_name", runningLog.getObjectName());
        valueMap.put("state", runningLog.getState().value());
        valueMap.put("key_word", runningLog.getKeyWord());
        valueMap.put("create_user", runningLog.getCreateUser());
        valueMap.put("data_time", runningLog.getDataTime());
        valueMap.put("create_time", runningLog.getCreateTime());
        valueMap.put("content", runningLog.getContent() == null ? null : JsonUtils.toJson(runningLog.getContent()));
        valueMap.put("class_code", runningLog.getClassCode());
        valueMap.put("system_id", runningLog.getSystemId());
        valueMap.put("system_name", runningLog.getSystemName());
        valueMap.put("system_class_code", runningLog.getSystemClassCode());
        valueMap.put("second_level_category", runningLog.getSecondLevelCategory());
        valueMap.put("first_level_category", runningLog.getFirstLevelCategory());
        valueMap.put("effect_start_time", runningLog.getEffectStartTime());
        valueMap.put("effect_end_time", runningLog.getEffectEndTime());
        valueMap.put("trace_id", runningLog.getTraceId());
        valueMap.put("info_code", runningLog.getInfoCode());
        valueMap.put("info_value", runningLog.getInfoValue());
        valueMap.put("source_type", runningLog.getSourceType() == null ? null : runningLog.getSourceType().value());
        
        paasDataCacheVo.setValue(JsonUtils.toJson(valueMap));
        
        return paasDataCacheVo;
    }

    /**
     * 构建运行日志删除的 kafka 消息（目标 schema 按配置主库名拼接，含环境后缀；因依赖注入字段改为实例方法）
     *
     * @param groupCode 集团编码
     * @param runningLog 运行日志
     * @param tenantUpper 租户库名是否大小写敏感
     * @return kafka 消息实体（仅 key，无 value）
     */
    public PaasDataCacheVo getKafkaMessageDelete(String groupCode, RunningLog runningLog, Boolean tenantUpper) {
        PaasDataCacheVo paasDataCacheVo = new PaasDataCacheVo();
        // key
        String tenant = BooleanUtil.isTrue(tenantUpper) ? groupCode : groupCode.toLowerCase();
        PaasDataCacheVo.PaasDataCacheKey paasDataCacheKey = new PaasDataCacheVo.PaasDataCacheKey();
        paasDataCacheKey.setId(runningLog.getId().toString());
        paasDataCacheKey.setPaas_table("running_log");
        paasDataCacheKey.setPaas_schema(tenant + "_" + schemaName);
        paasDataCacheVo.setKey(JsonUtils.toJson(paasDataCacheKey));
        return paasDataCacheVo;
    }

    /**
     * 价值计算结果同步（目标 schema 按配置主库名拼接，含环境后缀；因依赖注入字段改为实例方法）
     *
     * @param groupCode 集团编码
     * @param rcCalculateResult 价值计算结果
     * @param tenantUpper 租户库名是否大小写敏感
     * @return kafka 消息实体
     */
    public PaasDataCacheVo getKafkaMessage(String groupCode, RcCalculateResult rcCalculateResult, Boolean tenantUpper) {
        PaasDataCacheVo paasDataCacheVo = new PaasDataCacheVo();

        // key
        String tenant = BooleanUtil.isTrue(tenantUpper) ? groupCode : groupCode.toLowerCase();
        PaasDataCacheVo.PaasDataCacheKey paasDataCacheKey = new PaasDataCacheVo.PaasDataCacheKey();
        paasDataCacheKey.setId(rcCalculateResult.getId());
        paasDataCacheKey.setPaas_table("rc_calculate_result");
        paasDataCacheKey.setPaas_schema(tenant + "_" + schemaName);
        paasDataCacheKey.setJson_columns("work_time,calculate_result,extend_info");
        paasDataCacheVo.setKey(JsonUtils.toJson(paasDataCacheKey));

        Map<String, Object> valueMap = new HashMap<>();
        valueMap.put("id", rcCalculateResult.getId());
        valueMap.put("group_code", rcCalculateResult.getGroupCode());
        valueMap.put("project_id", rcCalculateResult.getProjectId());
        valueMap.put("system_id", rcCalculateResult.getSystemId());
        valueMap.put("space_id", rcCalculateResult.getSpaceId());
        valueMap.put("space_local_id", rcCalculateResult.getSpaceLocalId());
        valueMap.put("space_local_name", rcCalculateResult.getSpaceLocalName());
        valueMap.put("work_date", rcCalculateResult.getWorkDate());
        valueMap.put("work_time", rcCalculateResult.getWorkTime());
        valueMap.put("season", rcCalculateResult.getSeason());
        valueMap.put("calculate_type", rcCalculateResult.getCalculateType());
        valueMap.put("calculate_result", rcCalculateResult.getCalculateResult());
        valueMap.put("extend_info", rcCalculateResult.getExtendInfo());
        valueMap.put("create_time", rcCalculateResult.getCreateTime());
        valueMap.put("update_time", rcCalculateResult.getUpdateTime());
        paasDataCacheVo.setValue(JsonUtils.toJson(valueMap));

        return paasDataCacheVo;
    }

    /**
     * 转换为kafka所需要的实体类（目标 schema 按配置主库名拼接，含环境后缀；因依赖注入字段改为实例方法）
     *
     * @param groupCode 集团编码
     * @param runningLog 运行日志
     * @param tenantUpper 租户库名是否大小写敏感
     * @return kafka 消息实体
     */
    public PaasDataCacheVo getKafkaMessage(String groupCode, RcRunningLog runningLog, Boolean tenantUpper) {
        PaasDataCacheVo paasDataCacheVo = new PaasDataCacheVo();

        // key
        String tenant = BooleanUtil.isTrue(tenantUpper) ? groupCode : groupCode.toLowerCase();
        PaasDataCacheVo.PaasDataCacheKey paasDataCacheKey = new PaasDataCacheVo.PaasDataCacheKey();
        paasDataCacheKey.setId(runningLog.getId());
        paasDataCacheKey.setPaas_table("rc_running_log");
        paasDataCacheKey.setPaas_schema(tenant + "_" + schemaName);
        paasDataCacheVo.setKey(JsonUtils.toJson(paasDataCacheKey));

        // value
        Map<String, Object> valueMap = new HashMap<>();
        valueMap.put("id", runningLog.getId());
        valueMap.put("project_id", runningLog.getProjectId());
        valueMap.put("system_id", runningLog.getSystemId());
        valueMap.put("object_id", runningLog.getObjectId());
        valueMap.put("object_name", runningLog.getObjectName());
        valueMap.put("class_code", runningLog.getClassCode());
        valueMap.put("object_category", runningLog.getObjectCategory() == null ? null : runningLog.getObjectCategory().getCode());
        valueMap.put("first_level_category", runningLog.getFirstLevelCategory() == null ? null : runningLog.getFirstLevelCategory().getCode());
        valueMap.put("second_level_category", runningLog.getSecondLevelCategory() == null ? null : runningLog.getSecondLevelCategory().getCode());
        valueMap.put("third_level_category", runningLog.getThirdLevelCategory() == null ? null : runningLog.getThirdLevelCategory().getCode());
        valueMap.put("type", runningLog.getType());
        valueMap.put("key_word", runningLog.getKeyWord());
        valueMap.put("content", runningLog.getContent() == null ? null : JsonUtils.toJson(runningLog.getContent()));
        valueMap.put("detail", runningLog.getDetail() == null ? null : runningLog.getDetail().toJSONString());
        valueMap.put("effect_start_time", runningLog.getEffectStartTime());
        valueMap.put("effect_end_time", runningLog.getEffectEndTime());
        valueMap.put("reason", runningLog.getReason());
        valueMap.put("create_user", runningLog.getCreateUser());
        valueMap.put("create_time", runningLog.getCreateTime());
        valueMap.put("syn_time", runningLog.getSynTime());
        paasDataCacheVo.setValue(JsonUtils.toJson(valueMap));

        return paasDataCacheVo;
    }
    
    /**
     * 同步运行日志到kafka，进而写入数据到云边数据库
     *
     * @param runningLog
     */
    public void sendLogDataToKafka(RunningLog runningLog) {
        if (runningLog != null) {
            try {
                PaasDataCacheVo kafkaMessage = getKafkaMessage(ContextUtil.getGroupCode(), runningLog, this.mysqlCfgProperties.getDatabase().getTenantCaseSensitive());
                if (optRunningLogUploader != null && optRunningLogUploader.enabled()) {
                    optRunningLogUploader.offer(Lists.newArrayList(kafkaMessage));
                    return;
                }
                this.paasDatatransferClient.sendDataToKafka(Lists.newArrayList(kafkaMessage));
            } catch (Exception e) {
                log.error("运行日志云边同步异常，异常数据: {}", JsonUtils.toJson(runningLog), e);
            }
        }
    }

    public void sendLogDataToKafkaUpdate(RunningLog runningLog) {
        if (runningLog != null) {
            try {
                //先删除
                PaasDataCacheVo kafkaMessageDelete = getKafkaMessageDelete(ContextUtil.getGroupCode(), runningLog, this.mysqlCfgProperties.getDatabase().getTenantCaseSensitive());
                if (optRunningLogUploader != null && optRunningLogUploader.enabled()) {
                    // 先删后增两条按顺序入队，由单线程按序发送
                    optRunningLogUploader.offer(Lists.newArrayList(kafkaMessageDelete,
                            getKafkaMessage(ContextUtil.getGroupCode(), runningLog, this.mysqlCfgProperties.getDatabase().getTenantCaseSensitive())));
                    return;
                }
                this.paasDatatransferClient.sendDataToKafka(Lists.newArrayList(kafkaMessageDelete));
                //新增
                PaasDataCacheVo kafkaMessage = getKafkaMessage(ContextUtil.getGroupCode(), runningLog, this.mysqlCfgProperties.getDatabase().getTenantCaseSensitive());
                this.paasDatatransferClient.sendDataToKafka(Lists.newArrayList(kafkaMessage));
            } catch (Exception e) {
                log.error("运行日志云边同步异常，异常数据: {}", JsonUtils.toJson(runningLog), e);
            }
        }
    }

}
