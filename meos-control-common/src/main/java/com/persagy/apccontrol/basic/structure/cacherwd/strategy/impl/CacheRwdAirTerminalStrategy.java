package com.persagy.apccontrol.basic.structure.cacherwd.strategy.impl;

import org.apache.commons.lang3.Strings;
import com.persagy.apccontrol.basic.model.dto.rwd.DtpRwdObjectDTO;
import com.persagy.apccontrol.basic.model.enumtype.RunningMonitorTypeEnum;
import com.persagy.apccontrol.basic.model.enumtype.airterminal.AirTerminalInstanceTypeEnum;
import com.persagy.apccontrol.basic.model.enumtype.dtprwd.DtpRwdClassCodeEnum;
import com.persagy.apccontrol.basic.model.enumtype.dtprwd.DtpRwdRelationTypeEnum;
import com.persagy.apccontrol.basic.model.param.airterminal.AirTerminalSpaceWithStatusQueryParam;
import com.persagy.apccontrol.basic.model.vo.airterminal.AirTerminalSpaceWithStatusVO;
import com.persagy.apccontrol.basic.service.airterminal.AirTerminalService;
import com.persagy.apccontrol.basic.structure.cache.enumeration.CacheObjectRelSubjectSideEnum;
import com.persagy.apccontrol.basic.structure.cacherwd.key.CacheObjectModelKeyConfig;
import com.persagy.apccontrol.basic.structure.cacherwd.service.CacheObjectModelWriteService;
import com.persagy.apccontrol.basic.structure.cacherwd.strategy.BaseCacheRwdStrategy;
import com.persagy.framework.common.context.ContextUtil;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.tuple.Triple;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * 物理世界对象缓存-空调末端策略实现
 *
 * @author wxf
 * @since 7.260302.0
 */
@Component(CacheRwdAirTerminalStrategy.BEAN_NAME)
@RequiredArgsConstructor(onConstructor_ = @Autowired)
public class CacheRwdAirTerminalStrategy extends BaseCacheRwdStrategy {

    public static final String BEAN_NAME = "cacheRwdAirTerminalStrategy";

    private final AirTerminalService airTerminalService;

    /**
     * 新版对象模型写入服务，不修改历史缓存数据。
     *
     * @since v7.260701.0
     */
    private final @NonNull CacheObjectModelWriteService cacheObjectModelWriteService;

    @Override
    public String logTag() {
        return "物理世界缓存-空调末端策略";
    }

    @Override
    public RunningMonitorTypeEnum runningMonitorType() {
        return RunningMonitorTypeEnum.AIR_TERMINAL;
    }

    @Override
    public boolean buildCacheData(RunningMonitorTypeEnum runningMonitorType) {
        AirTerminalSpaceWithStatusQueryParam queryParam = new AirTerminalSpaceWithStatusQueryParam();
        queryParam.setProjectId(ContextUtil.getProjectId());
        queryParam.setInstanceType(AirTerminalInstanceTypeEnum.PROJECT);
        queryParam.setInstanceId(ContextUtil.getProjectId());
        AirTerminalSpaceWithStatusVO spaceWithStatusVO =
                this.airTerminalService.listFullSpaceEquipmentForCacheBuild(queryParam);
        // 末端已经切换到新版对象模型，构建链路不再读写历史缓存表。
        return this.cacheNewObjectModel(spaceWithStatusVO);
    }

    /**
     * 按同一次空间设备查询范围构建新版对象模型缓存。
     *
     * <p>空间设备查询按目标 classCode 字段配置取得完整 RWD 快照，策略只声明需要维护的
     * 关系主体，关系目标由写服务统一查询全项目真值。</p>
     *
     * @param spaceWithStatusVO 空间设备查询结果
     * @return 空间和设备两个新版缓存 Key 是否均替换成功
     * @since v7.260701.0
     */
    private boolean cacheNewObjectModel(
            @Nullable AirTerminalSpaceWithStatusVO spaceWithStatusVO) {
        List<DtpRwdObjectDTO> spaces;
        List<DtpRwdObjectDTO> equipments;
        if (spaceWithStatusVO == null) {
            this.logProjectInstance().debug("末端空间和设备均为空，按空结果清理新版缓存");
            spaces = Collections.emptyList();
            equipments = Collections.emptyList();
        } else {
            spaces = new ArrayList<>(spaceWithStatusVO.getRwdSpaces());
            equipments = new ArrayList<>(spaceWithStatusVO.getRwdEquipments());
        }

        Set<String> equipmentIds = equipments.stream()
                .map(DtpRwdObjectDTO::getId)
                .collect(Collectors.toCollection(LinkedHashSet::new));
        Set<String> acahgIds = equipments.stream()
                .filter(item -> Strings.CS.equals(
                        DtpRwdClassCodeEnum.ACAHG_GROUP.value(), item.getClassCode()))
                .map(DtpRwdObjectDTO::getId)
                .collect(Collectors.toCollection(LinkedHashSet::new));

        String spaceKey = CacheObjectModelKeyConfig.AIR_TERMINAL_LIST_SPACE;
        String equipmentKey = CacheObjectModelKeyConfig.AIR_TERMINAL_LIST_EQUIPMENT;
        Map<String, Collection<? extends DtpRwdObjectDTO>> sourcesByKey = new LinkedHashMap<>();
        sourcesByKey.put(spaceKey, spaces);
        sourcesByKey.put(equipmentKey, equipments);
        // 三类关系都只声明主体，目标由写服务统一查全项目真值：不能只限定本策略的冷源/需求/服务空间，
        // 否则会把其它策略（机房、通风）写入的、不在这批空间里的目标删掉。
        // 设备是两类设备关系的起点、设备组是 Eg2Eq 的起点，因此全部声明 FROM 端
        // 本策略不维护上一版独有主体，仅清理集合为空，保持既有主体范围不变
        Map<DtpRwdRelationTypeEnum, Triple<CacheObjectRelSubjectSideEnum,
                Collection<String>, Collection<String>>> relationSubjectsByType = new LinkedHashMap<>();
        relationSubjectsByType.put(DtpRwdRelationTypeEnum.EQUIPMENT_SERVICE_SPACE,
                Triple.of(CacheObjectRelSubjectSideEnum.FROM, equipmentIds, Collections.emptyList()));
        relationSubjectsByType.put(DtpRwdRelationTypeEnum.EQUIPMENT_IN_SPACE,
                Triple.of(CacheObjectRelSubjectSideEnum.FROM, equipmentIds, Collections.emptyList()));
        relationSubjectsByType.put(DtpRwdRelationTypeEnum.EQUIP_IN_GROUP,
                Triple.of(CacheObjectRelSubjectSideEnum.FROM, acahgIds, Collections.emptyList()));
        return this.cacheObjectModelWriteService.replaceModelCacheKeysAndRelations(
                sourcesByKey, Collections.emptyList(), relationSubjectsByType, () -> true);
    }
}
