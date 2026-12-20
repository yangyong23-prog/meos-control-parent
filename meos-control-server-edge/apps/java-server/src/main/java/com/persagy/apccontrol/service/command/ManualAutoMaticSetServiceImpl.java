package com.persagy.apccontrol.service.command;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.date.DatePattern;
import com.persagy.apccontrol.basic.config.ProjectCfg;
import com.persagy.apccontrol.basic.config.RedisCacheExpUtil;
import com.persagy.apccontrol.basic.config.RedisKey;
import com.persagy.apccontrol.basic.executor.log.LogExecutor;
import com.persagy.apccontrol.basic.model.enumtype.AutoMaticInfoCodeEnum;
import com.persagy.apccontrol.basic.structure.demand.enumeration.DemandTypeEnum;
import com.persagy.apccontrol.basic.model.enumtype.strategy.StrategyInfoCodeEnum;
import com.persagy.apccontrol.basic.service.EquipRecordService;
import com.persagy.apccontrol.model.dto.CommandExecuteDTO;
import com.persagy.apccontrol.service.command.batch.dto.CommandBatchExecuteDTO;
import com.persagy.framework.redis.cache.RedisCacheUtil;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.tuple.Pair;
import org.springframework.stereotype.Service;

import jakarta.annotation.Resource;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

/**
 * @Description: 获取手自动查询设置
 * @Author: laixingqi
 * @Date: 2023/12/22 15:18
 * @param:
 * @return:
 **/
@Service
@Slf4j
public class ManualAutoMaticSetServiceImpl implements ManualAutoMaticSetService {

    @Resource
    private RedisCacheUtil redisCacheUtil;
    @Resource
    private RedisCacheExpUtil redisCacheExpUtil;
    @Resource
    private EquipRecordService equipRecordService;

    @Resource
    private ProjectCfg projectCfg;

    private static final String LOG_TAG = "手自动设置";

    /**
     * @Description: 获取手自动
     * @Author: laixingqi
     * @Date: 2023/12/22 15:18
     * @param: [objectId, infoCode]
     * @return: int
     **/
    @Override
    public boolean getManualAutoMatic(String objectId, String infoCode) {
        String key = RedisKey.getAutomatic(objectId, infoCode);
        Object value = redisCacheUtil.get(key);

        boolean auto = value != null;
        //如果不是开关机信息点 判断是否存在人工干预，没有人工干预 补偿为自动模式
        if (!AutoMaticInfoCodeEnum.switchState(infoCode)) {
            LocalDateTime e = queryManualIntervention(objectId, infoCode);

            //不存在人工干预数据 并且不是自动 返回自动
            if (e == null && !auto) {
                //状态恢复为自动
                setManualAutoMatic(objectId, infoCode, true);
                return true;
            }
        }
        return auto;
    }


    @Override
    public Set<String> getManualAutoMaticByInfoCode(String infoCode) {
        return redisCacheExpUtil.scanKeys(RedisKey.APC_AUTOMATIC_KEY + "*" + infoCode + "*");
    }

    /**
     * @Description: 设置手自动
     * @Author: laixingqi
     * @Date: 2023/12/22 15:18
     * @param: [objectId, infoCode]
     * @return: int
     **/
    @Override
    public void setManualAutoMatic(String objectId, String infoCode, boolean ai) {
        //大小机信息点特殊处理
        infoCode = StrategyInfoCodeEnum.getChillerNumByInfoCode(infoCode);

        String key = RedisKey.getAutomatic(objectId, infoCode);
        if (ai) {
            redisCacheUtil.set(key, 1);
        } else {
            //切换为手动的时候需要把未来为执行的自动指令删除
            String expireTime = LocalDateTime.now().format(DateTimeFormatter.ofPattern(DatePattern.PURE_DATETIME_PATTERN));
            equipRecordService.deleteEquipRecordByAiDemandExpireTime(projectCfg.getGroupCode(), projectCfg.getProjectId(), objectId, expireTime, Collections.singletonList(infoCode));
            //删除自动标识
            redisCacheUtil.del(key);
        }

        LogExecutor.instance().info(log, LOG_TAG, "设置手自动状态", Arrays.asList(
                Pair.of("objectId", objectId),
                Pair.of("infoCode", infoCode),
                Pair.of("ai", ai)
        ));
    }

    @Override
    public LocalDateTime queryManualIntervention(String obj, String infoCode) {

        //大小机信息点特殊处理
        infoCode = StrategyInfoCodeEnum.getChillerNumByInfoCode(infoCode);

        String key = RedisKey.systemIntervene(obj, infoCode);
        Object o = redisCacheUtil.get(key);

        return getManualInterventionLocalDateTime(o);
    }

    /**
     * @param o redis 缓存对象
     * @return
     * @Description: 获取人工干预时间
     */
    private LocalDateTime getManualInterventionLocalDateTime(Object o) {

        if (o == null) {
            return null;
        }

        //对历史数据进行是配置
        if (o instanceof String) {
            return LocalDateTime.parse(o.toString(), DatePattern.NORM_DATETIME_FORMATTER);
        }
        CommandExecuteDTO d = BeanUtil.toBean(o, CommandExecuteDTO.class);
        return d.getTimeDuration();
    }

    @Override
    public void manualIntervention(CommandBatchExecuteDTO dto) {
        //大小机信息点特殊处理
        String infoCode = StrategyInfoCodeEnum.getChillerNumByInfoCode(dto.getInfoCode());

        String key = RedisKey.systemIntervene(dto.getObjectId(), infoCode);

        if (!dto.getAi()) {
            //先删除 redis 的数据
            redisCacheUtil.del(key);
            //解除干预
            if (dto.getReleaseIntervention()) {
                return;
            }
            redisCacheUtil.set(key, dto.getTimeDuration());
        }

        LogExecutor.instance().info(log, LOG_TAG, "设置人工干预", Arrays.asList(
                Pair.of("key", key),
                Pair.of("dto", dto)
        ));
    }

    @Override
    public void relieveManualIntervention(String objectId, String infoCode) {
        //大小机信息点特殊处理
        infoCode = StrategyInfoCodeEnum.getChillerNumByInfoCode(infoCode);
        String key = RedisKey.systemIntervene(objectId, infoCode);
        //进行删除
        redisCacheUtil.del(key);

        LogExecutor.instance().info(log, LOG_TAG, "解除干预", Arrays.asList(
                Pair.of("objectId", objectId),
                Pair.of("infoCode", infoCode)
        ));
    }

    @Override
    public Set<String> getAllManualInterventionKeyByInfoCode(String infoCode) {
        return redisCacheExpUtil.scanKeys(RedisKey.APC_SYSTEM_INTERVENE_KEY + "*" + infoCode + "*");
    }

    @Override
    public void resetArtificialType(DemandTypeEnum type) {

        switch (type) {
            case AIRCONDITIONING:

                //删除redis手自动 只删除开关机状态
                Set<String> rs = redisCacheExpUtil.scanKeys(RedisKey.APC_AUTOMATIC_KEY + "*" + AutoMaticInfoCodeEnum.RUN_STATUS.getPracticalCode());
                Set<String> ec = redisCacheExpUtil.scanKeys(RedisKey.APC_AUTOMATIC_KEY + "*" + AutoMaticInfoCodeEnum.ENABLE_CTRL.getPracticalCode());
                Set<String> ch = redisCacheExpUtil.scanKeys(RedisKey.APC_AUTOMATIC_KEY + "*" + AutoMaticInfoCodeEnum.COLD_HOT_SYS_SWITCH_SET.getPracticalCode());
                if (CollectionUtil.isNotEmpty(rs)) {
                    redisCacheUtil.del(rs);
                }
                if (CollectionUtil.isNotEmpty(ec)) {
                    redisCacheUtil.del(ec);
                }
                if (CollectionUtil.isNotEmpty(ch)) {
                    redisCacheUtil.del(ch);
                }
                break;
            case LIGHTING:
                Set<String> cd = redisCacheExpUtil.scanKeys(RedisKey.APC_AUTOMATIC_KEY + "*" + AutoMaticInfoCodeEnum.CONTROL_DEMAND.getPracticalCode());
                if (CollectionUtil.isNotEmpty(cd)) {
                    redisCacheUtil.del(cd);
                }
                break;
            default:
        }

        LogExecutor.instance().info(log, LOG_TAG, "重置需求为人工状态", Arrays.asList(
                Pair.of("type", type)));

    }

}
