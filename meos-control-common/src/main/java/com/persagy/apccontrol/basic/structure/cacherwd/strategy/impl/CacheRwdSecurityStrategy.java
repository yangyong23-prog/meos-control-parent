package com.persagy.apccontrol.basic.structure.cacherwd.strategy.impl;

import com.persagy.apccontrol.basic.model.dto.rwd.DtpRwdObjectDTO;
import com.persagy.apccontrol.basic.model.dto.rwd.DtpRwdSpaceDTO;
import com.persagy.apccontrol.basic.model.dto.rwd.SecurityDtpRwdEquipmentDTO;
import com.persagy.apccontrol.basic.model.enumtype.RunningMonitorTypeEnum;
import com.persagy.apccontrol.basic.model.enumtype.dtprwd.DtpRwdClassCodeEnum;
import com.persagy.apccontrol.basic.model.enumtype.dtprwd.DtpRwdRelationTypeEnum;
import com.persagy.apccontrol.basic.outside.feign.model.param.rwd.DtpRwdObjectQueryParam;
import com.persagy.apccontrol.basic.outside.feign.service.DtpRwdClientService;
import com.persagy.apccontrol.basic.structure.cache.enumeration.CacheObjectRelSubjectSideEnum;
import com.persagy.apccontrol.basic.structure.cacherwd.key.CacheObjectModelKeyConfig;
import com.persagy.apccontrol.basic.structure.cacherwd.projection.CacheObjectExtensionFieldConfig;
import com.persagy.apccontrol.basic.structure.cacherwd.repository.CacheObjectRepository;
import com.persagy.apccontrol.basic.structure.cacherwd.service.CacheObjectModelWriteService;
import com.persagy.apccontrol.basic.structure.cacherwd.strategy.BaseCacheRwdStrategy;
import com.persagy.framework.common.context.ContextUtil;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.tuple.Triple;
import org.jspecify.annotations.NonNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * 安防静态对象、空间和设备空间关系缓存构建策略。
 *
 * @author JiYinchuan
 * @since v7.260802.0
 */
@Component(CacheRwdSecurityStrategy.BEAN_NAME)
@RequiredArgsConstructor(onConstructor_ = @Autowired)
public class CacheRwdSecurityStrategy extends BaseCacheRwdStrategy {

    /**
     * Spring Bean 名称。
     *
     * @since v7.260802.0
     */
    public static final @NonNull String BEAN_NAME = "cacheRwdSecurityStrategy";

    /**
     * 安防设备固定缓存范围。
     *
     * @since v7.260802.0
     */
    private static final @NonNull List<DtpRwdClassCodeEnum> SECURITY_CLASS_CODES =
            Collections.unmodifiableList(Arrays.asList(
                    DtpRwdClassCodeEnum.CFCSDR,
                    DtpRwdClassCodeEnum.CFCSFR,
                    DtpRwdClassCodeEnum.SPEGFG,
                    DtpRwdClassCodeEnum.SPVSCM,
                    DtpRwdClassCodeEnum.WEGMCM,
                    DtpRwdClassCodeEnum.SPIACU,
                    DtpRwdClassCodeEnum.SPIAGD,
                    DtpRwdClassCodeEnum.SPIAID,
                    DtpRwdClassCodeEnum.SPIAMA,
                    DtpRwdClassCodeEnum.SPEGCU,
                    DtpRwdClassCodeEnum.SPVSVE,
                    DtpRwdClassCodeEnum.SPVSDR));

    /**
     * 需要维护设备所在空间关系的安防设备类。
     *
     * <p>三个门类用于通行空间，SPVSCM 用于布撤防空间；SPVSCM 和 WEGMCM 还用于设备
     * 响应的空间功能类型，因此两类摄像头均保留完整所在空间快照。</p>
     *
     * @since v7.260802.0
     */
    private static final @NonNull Set<String> IN_SPACE_CLASS_CODES =
            Collections.unmodifiableSet(new LinkedHashSet<>(Arrays.asList(
                    DtpRwdClassCodeEnum.CFCSDR.value(),
                    DtpRwdClassCodeEnum.CFCSFR.value(),
                    DtpRwdClassCodeEnum.SPEGFG.value(),
                    DtpRwdClassCodeEnum.SPVSCM.value(),
                    DtpRwdClassCodeEnum.WEGMCM.value())));

    /**
     * RWD 客户端，用于事务外准备对象与完整关系快照。
     *
     * @since v7.260802.0
     */
    private final @NonNull DtpRwdClientService dtpRwdClientService;

    /**
     * 新对象模型写入服务。
     *
     * @since v7.260802.0
     */
    private final @NonNull CacheObjectModelWriteService cacheObjectModelWriteService;

    /**
     * 新对象仓储，用于在完整重建前取得上一版安防设备主体范围。
     *
     * @since v7.260802.0
     */
    private final @NonNull CacheObjectRepository cacheObjectRepository;

    @Override
    public @NonNull String logTag() {
        return "物理世界缓存-安防策略";
    }

    @Override
    public @NonNull RunningMonitorTypeEnum runningMonitorType() {
        return RunningMonitorTypeEnum.SECURITY;
    }

    @Override
    public boolean buildCacheData(RunningMonitorTypeEnum runningMonitorType) {
        List<DtpRwdSpaceDTO> spaces = this.listSpaces();
        List<SecurityDtpRwdEquipmentDTO> equipments = this.listEquipments();
        List<SecurityDtpRwdEquipmentDTO> previousEquipments =
                this.cacheObjectRepository.listByCacheKey(
                        CacheObjectModelKeyConfig.SECURITY_LIST_EQUIPMENT,
                        SecurityDtpRwdEquipmentDTO.class,
                        Arrays.asList(
                                DtpRwdObjectDTO.Fields.id,
                                DtpRwdObjectDTO.Fields.classCode));
        Set<String> inSpaceEquipmentIds = equipments.stream()
                .filter(item -> CacheRwdSecurityStrategy.IN_SPACE_CLASS_CODES.contains(
                        item.getClassCode()))
                .map(DtpRwdObjectDTO::getId)
                .collect(Collectors.toCollection(LinkedHashSet::new));
        Set<String> serviceSpaceEquipmentIds = equipments.stream()
                .filter(item -> DtpRwdClassCodeEnum.SPIACU.value().equals(item.getClassCode()))
                .map(DtpRwdObjectDTO::getId)
                .collect(Collectors.toCollection(LinkedHashSet::new));
        Set<String> inSpaceCleanupOnlySubjectIds = previousEquipments.stream()
                .filter(item -> CacheRwdSecurityStrategy.IN_SPACE_CLASS_CODES.contains(
                        item.getClassCode()))
                .map(DtpRwdObjectDTO::getId)
                .collect(Collectors.toCollection(LinkedHashSet::new));
        inSpaceCleanupOnlySubjectIds.removeAll(inSpaceEquipmentIds);
        Set<String> serviceSpaceCleanupOnlySubjectIds = previousEquipments.stream()
                .filter(item -> DtpRwdClassCodeEnum.SPIACU.value().equals(
                        item.getClassCode()))
                .map(DtpRwdObjectDTO::getId)
                .collect(Collectors.toCollection(LinkedHashSet::new));
        serviceSpaceCleanupOnlySubjectIds.removeAll(serviceSpaceEquipmentIds);

        // 当前主体查询全项目真值；上一版独有主体只提交空目标清理，不能再参与 RWD 查询，
        // 否则旧主体仍存在的关系会被重新回填，导致退出安防范围的设备关系清理失效
        Map<String, Collection<? extends DtpRwdObjectDTO>> sourcesByKey =
                new LinkedHashMap<>();
        sourcesByKey.put(CacheObjectModelKeyConfig.SECURITY_LIST_SPACE, spaces);
        sourcesByKey.put(CacheObjectModelKeyConfig.SECURITY_LIST_EQUIPMENT, equipments);
        // 控制器是服务空间关系的起点，门窗摄像头是所在空间关系的起点，因此全部声明 FROM 端
        Map<DtpRwdRelationTypeEnum, Triple<CacheObjectRelSubjectSideEnum,
                Collection<String>, Collection<String>>> relationSubjectsByType = new LinkedHashMap<>();
        relationSubjectsByType.put(DtpRwdRelationTypeEnum.EQUIPMENT_SERVICE_SPACE,
                Triple.of(CacheObjectRelSubjectSideEnum.FROM, serviceSpaceEquipmentIds,
                        serviceSpaceCleanupOnlySubjectIds));
        relationSubjectsByType.put(DtpRwdRelationTypeEnum.EQUIPMENT_IN_SPACE,
                Triple.of(CacheObjectRelSubjectSideEnum.FROM, inSpaceEquipmentIds,
                        inSpaceCleanupOnlySubjectIds));
        return this.cacheObjectModelWriteService.replaceModelCacheKeysAndRelations(
                sourcesByKey, Collections.emptyList(), relationSubjectsByType, () -> true);
    }

    /**
     * 查询项目全量空间静态快照。
     *
     * @return 可直接写入新对象模型的空间列表
     * @since v7.260802.0
     */
    private @NonNull List<DtpRwdSpaceDTO> listSpaces() {
        DtpRwdObjectQueryParam queryParam = new DtpRwdObjectQueryParam();
        queryParam.setClassCodeEnum(DtpRwdClassCodeEnum.SPACE);
        queryParam.addWithColumn(CacheObjectExtensionFieldConfig.listRwdQueryFields(
                DtpRwdClassCodeEnum.SPACE.value()).toArray(new String[0]));
        return this.dtpRwdClientService.listSpace(queryParam);
    }

    /**
     * 一次查询安防固定十二类设备及其对象和模型视图字段。
     *
     * @return 安防设备完整静态快照
     * @since v7.260802.0
     */
    private @NonNull List<SecurityDtpRwdEquipmentDTO> listEquipments() {
        Set<String> fields = new LinkedHashSet<>();
        for (DtpRwdClassCodeEnum classCode : CacheRwdSecurityStrategy.SECURITY_CLASS_CODES) {
            fields.addAll(CacheObjectExtensionFieldConfig.listRwdQueryFields(classCode.value()));
        }
        DtpRwdObjectQueryParam queryParam = new DtpRwdObjectQueryParam();
        queryParam.setClassCodeEnum(CacheRwdSecurityStrategy.SECURITY_CLASS_CODES);
        queryParam.addWithColumn(fields.toArray(new String[0]));
        return this.dtpRwdClientService.listSecurityEquipment(
                false, ContextUtil.getProjectId(), queryParam);
    }
}
