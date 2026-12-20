package com.persagy.apccontrol.basic.structure.cacherwd.service;

import com.google.common.collect.Iterables;
import com.persagy.apccontrol.basic.exception.CacheObjectModelExceptionFactory;
import com.persagy.apccontrol.basic.executor.log.LogComponent;
import com.persagy.apccontrol.basic.model.base.CacheLockKey;
import com.persagy.apccontrol.basic.model.dto.rwd.DtpRwdObjectDTO;
import com.persagy.apccontrol.basic.model.entity.cache.CacheObject;
import com.persagy.apccontrol.basic.model.entity.cache.CacheObjectModelView;
import com.persagy.apccontrol.basic.model.enumtype.dtprwd.DtpRwdRelationTypeEnum;
import com.persagy.apccontrol.basic.outside.feign.model.param.rwd.DtpRwdObjectQueryParam;
import com.persagy.apccontrol.basic.outside.feign.model.param.rwd.DtpRwdObjectRelationQueryParam;
import com.persagy.apccontrol.basic.outside.feign.service.DtpRwdClientService;
import com.persagy.apccontrol.basic.resource.cache.param.CacheObjectRelReplaceScope;
import com.persagy.apccontrol.basic.service.cache.RedissonDistributedLockerService;
import com.persagy.apccontrol.basic.structure.cache.enumeration.CacheObjectRelSubjectSideEnum;
import com.persagy.apccontrol.basic.structure.cacherwd.projection.CacheObjectModelViewRecordConverter;
import com.persagy.apccontrol.basic.structure.cacherwd.projection.CacheObjectRecordConverter;
import com.persagy.apccontrol.basic.structure.cacherwd.repository.CacheObjectModelViewRepository;
import com.persagy.apccontrol.basic.structure.cacherwd.repository.CacheObjectRelRepository;
import com.persagy.apccontrol.basic.structure.cacherwd.repository.CacheObjectRepository;
import com.persagy.apccontrol.basic.task.BusinessThreadPoolExecutor;
import com.persagy.apccontrol.basic.utils.ObjectMapperUtils;
import com.persagy.framework.common.exception.BusinessException;
import lombok.RequiredArgsConstructor;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.tuple.Pair;
import org.apache.commons.lang3.tuple.Triple;
import org.jspecify.annotations.NonNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.support.TransactionTemplate;
import org.springframework.validation.annotation.Validated;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.function.BooleanSupplier;
import java.util.stream.Collectors;

/**
 * 云端缓存对象模型短事务提交实现。
 *
 * <p>对象入口在事务前一次投影完整快照；批量关系入口在锁与事务前按当前主体
 * 查询完整真值，仅清理主体保留空目标，独立关系入口提交调用方准备的完整快照。</p>
 *
 * @author JiYinchuan
 * @since v7.260701.0
 */
@Service
@Validated
@RequiredArgsConstructor(onConstructor_ = @Autowired)
public class CacheObjectModelWriteServiceImpl implements CacheObjectModelWriteService, LogComponent {

    /**
     * 单次关系真值查询的主体数量上限。
     *
     * <p>全量主体一次性塞入单个请求会撑爆 BDTP 请求体与内存，且响应分页会让每一页
     * 请求都重复携带全量主体过滤条件；按固定大小切片查询，控制单请求体量。</p>
     *
     * @since v7.261102.0
     */
    private static final int RELATION_SUBJECT_BATCH_SIZE = 1000;

    /**
     * 关系真值查询的切片并发上限，组内并行、组间串行。
     *
     * <p>切片查询共用全局业务线程池，限制并发避免缓存构建瞬间占满线程、
     * 挤占 SSE 推送等其它异步业务。</p>
     *
     * @since v7.261102.0
     */
    private static final int RELATION_SUBJECT_PARALLELISM = 8;

    /**
     * 新对象主表与 Key 关联仓储。
     *
     * @since v7.260701.0
     */
    private final @NonNull CacheObjectRepository cacheObjectRepository;

    /**
     * 新模型视图仓储。
     *
     * @since v7.260701.0
     */
    private final @NonNull CacheObjectModelViewRepository cacheObjectModelViewRepository;

    /**
     * 新对象关系仓储。
     *
     * @since v7.260701.0
     */
    private final @NonNull CacheObjectRelRepository cacheObjectRelRepository;

    /**
     * RWD 客户端，用于按主体查询关系全项目真值。
     *
     * @since v7.261001.0
     */
    private final @NonNull DtpRwdClientService dtpRwdClientService;

    /**
     * 对象记录转换器。
     *
     * @since v7.260701.0
     */
    private final @NonNull CacheObjectRecordConverter cacheObjectRecordConverter;

    /**
     * 模型视图记录转换器。
     *
     * @since v7.260701.0
     */
    private final @NonNull CacheObjectModelViewRecordConverter
            cacheObjectModelViewRecordConverter;

    /**
     * 当前事务管理器。
     *
     * @since v7.260701.0
     */
    private final @NonNull PlatformTransactionManager transactionManager;

    /**
     * 对象模型项目级保存锁服务。
     *
     * @since v7.260802.0
     */
    private final @NonNull RedissonDistributedLockerService redissonDistributedLockerService;

    @Override
    public @NonNull String logTag() {
        return "CacheObjectModelWriteServiceImpl";
    }

    @Override
    public boolean replaceModelCacheKey(
            @NonNull String modelCacheKey,
            @NonNull Collection<? extends DtpRwdObjectDTO> sourceObjects) {
        return this.replaceModelCacheKey(
                modelCacheKey, sourceObjects, Collections.emptyList());
    }

    @Override
    public boolean replaceModelCacheKey(
            @NonNull String modelCacheKey,
            @NonNull Collection<? extends DtpRwdObjectDTO> sourceObjects,
            @NonNull Collection<CacheWriteAction> writeActions) {
        return this.replaceModelCacheKey(
                modelCacheKey, sourceObjects, writeActions, () -> true);
    }

    @Override
    public boolean replaceModelCacheKey(
            @NonNull String modelCacheKey,
            @NonNull Collection<? extends DtpRwdObjectDTO> sourceObjects,
            @NonNull Collection<CacheWriteAction> writeActions,
            @NonNull BooleanSupplier afterReplaceAction) {
        return this.replaceModelCacheKeyInternal(
                modelCacheKey, sourceObjects, writeActions, afterReplaceAction);
    }

    @Override
    public boolean replaceModelCacheKeys(
            @NonNull Map<String, ? extends Collection<? extends DtpRwdObjectDTO>>
                    sourceObjectsByKey,
            @NonNull Collection<CacheWriteAction> writeActions) {
        Map<String, PreparedObjectRows> preparedRowsByKey =
                this.prepareAllObjectRows(sourceObjectsByKey);
        boolean replaced = this.executeWithObjectModelWriteLock(() -> {
            this.upsertAllKeys(preparedRowsByKey);
            this.executeWriteActions(writeActions);
            return true;
        });
        if (!replaced) {
            this.logProjectInstance().error("缓存对象模型多 Key 替换未提交",
                    Pair.of("modelCacheKeys", preparedRowsByKey.keySet()));
        }
        return replaced;
    }

    @Override
    public boolean replaceModelCacheKeysAndRelations(
            @NonNull Map<String, ? extends Collection<? extends DtpRwdObjectDTO>> sourceObjectsByKey,
            @NonNull Collection<CacheWriteAction> writeActions,
            @NonNull Map<DtpRwdRelationTypeEnum, Triple<CacheObjectRelSubjectSideEnum,
                    Collection<String>, Collection<String>>> relationSubjectsByType,
            @NonNull BooleanSupplier afterReplaceAction) {
        Map<String, PreparedObjectRows> preparedRowsByKey =
                this.prepareAllObjectRows(sourceObjectsByKey);
        // 关系快照在加锁与事务之前查完：远程查询不能进入本地短事务
        Map<DtpRwdRelationTypeEnum, List<CacheObjectRelReplaceScope>> relationScopesByType =
                this.prepareAllRelations(relationSubjectsByType);

        boolean replaced = this.executeWithObjectModelWriteLock(() -> {
            this.upsertAllKeys(preparedRowsByKey);
            this.replaceAllRelations(relationScopesByType);
            this.executeWriteActions(writeActions);
            return afterReplaceAction.getAsBoolean();
        });
        if (!replaced) {
            this.logProjectInstance().error("缓存对象模型多 Key 含关系替换未提交",
                    Pair.of("modelCacheKeys", preparedRowsByKey.keySet()));
        }
        return replaced;
    }

    @Override
    public void replaceObjectRelations(
            @NonNull DtpRwdRelationTypeEnum relationType,
            @NonNull CacheObjectRelSubjectSideEnum subjectSide,
            @NonNull Collection<? extends DtpRwdObjectDTO> relationObjects) {
        // 关系写入已由外层调用方提供锁保护（如 CacheRwdBuild 或 CacheRebuild.byType），
        // 此处不再重复加锁。
        // 快照里 id = 主体、relObjIds = 目标，但主体落在哪一列由调用方声明，写服务不推断
        List<CacheObjectRelReplaceScope> relationScopes =
                this.toRelationScopes(relationType, subjectSide, relationObjects);
        if (relationScopes.isEmpty()) {
            return;
        }
        this.executeTransaction(() -> {
            this.cacheObjectRelRepository.replaceRelations(relationScopes);
            return true;
        });
    }

    @Override
    public boolean replaceObjectClassCodes(
            @NonNull Collection<String> classCodes,
            @NonNull Collection<? extends DtpRwdObjectDTO> sourceObjects) {
        if (CollectionUtils.isEmpty(classCodes)) {
            throw CacheObjectModelExceptionFactory.requiredValue("classCodes");
        }
        Set<String> normalizedClassCodes = new LinkedHashSet<>(classCodes);
        if (normalizedClassCodes.stream().anyMatch(StringUtils::isBlank)) {
            throw CacheObjectModelExceptionFactory.requiredValue("classCode");
        }
        PreparedObjectRows preparedRows = this.prepareObjectRows(sourceObjects);
        if (preparedRows.objects.stream()
                .anyMatch(object -> !normalizedClassCodes.contains(object.getClassCode()))) {
            throw CacheObjectModelExceptionFactory.invalidStructure("classCode");
        }
        return this.executeWithObjectModelWriteLock(() -> {
            this.cacheObjectRepository.removeObjectsByClassCodes(normalizedClassCodes);
            this.cacheObjectModelViewRepository.removeModelViewsByClassCodes(normalizedClassCodes);
            this.cacheObjectRepository.upsertObjects(preparedRows.objects);
            this.cacheObjectModelViewRepository.upsertModelViews(preparedRows.modelViews);
            return true;
        });
    }

    @Override
    public void removeCacheKeys(@NonNull Collection<String> cacheKeys) {
        this.removeCacheKeys(cacheKeys, Collections.emptyList());
    }

    @Override
    public void removeCacheKeys(
            @NonNull Collection<String> cacheKeys,
            @NonNull Collection<CacheWriteAction> writeActions) {
        if (CollectionUtils.isEmpty(cacheKeys)) {
            return;
        }
        // 新版 Key 没有主表所有权，删除配置时只移除关联和调用方明确拥有的扩展范围。
        this.executeTransaction(() -> {
            this.cacheObjectRepository.removeObjectKeyRelations(cacheKeys);
            this.executeWriteActions(writeActions);
            return true;
        });
    }

    @Override
    public boolean removeCacheKeys(
            @NonNull Collection<String> cacheKeys,
            @NonNull BooleanSupplier beforeRemoveAction) {
        if (CollectionUtils.isEmpty(cacheKeys)) {
            return true;
        }
        return this.executeTransaction(() -> {
            if (!beforeRemoveAction.getAsBoolean()) {
                return false;
            }
            this.cacheObjectRepository.removeObjectKeyRelations(cacheKeys);
            return true;
        });
    }

    // ==================== 内部辅助方法 ====================

    /**
     * 替换单个模型缓存键的完整对象快照。
     *
     * @param modelCacheKey     模型缓存键
     * @param sourceObjects     当前缓存键的完整对象快照
     * @param writeActions      已准备的本地写入动作
     * @param afterReplaceAction 替换完成后的追加动作
     * @return 是否完成替换并提交
     * @since v7.260802.0
     */
    private boolean replaceModelCacheKeyInternal(
            @NonNull String modelCacheKey,
            @NonNull Collection<? extends DtpRwdObjectDTO> sourceObjects,
            @NonNull Collection<CacheWriteAction> writeActions,
            @NonNull BooleanSupplier afterReplaceAction) {
        PreparedObjectRows preparedRows = this.prepareObjectRows(sourceObjects);
        boolean replaced = this.executeWithObjectModelWriteLock(() -> {
            this.cacheObjectRepository.upsertObjects(preparedRows.objects);
            this.cacheObjectModelViewRepository.upsertModelViews(preparedRows.modelViews);
            this.cacheObjectRepository.replaceObjectIds(
                    modelCacheKey, preparedRows.objectIds);
            this.executeWriteActions(writeActions);
            return afterReplaceAction.getAsBoolean();
        });
        if (!replaced) {
            this.logProjectInstance().error("缓存对象模型 Key 替换未提交",
                    Pair.of("modelCacheKey", modelCacheKey));
        }
        return replaced;
    }

    /**
     * 批量准备多个缓存 Key 的对象投影。
     *
     * @param sourceObjectsByKey 缓存 Key 到完整对象快照的映射
     * @return 缓存 Key 到预处理对象行的映射
     * @since v7.260802.0
     */
    private @NonNull Map<String, PreparedObjectRows> prepareAllObjectRows(
            @NonNull Map<String, ? extends Collection<? extends DtpRwdObjectDTO>> sourceObjectsByKey) {
        Map<String, PreparedObjectRows> preparedRowsByKey = new LinkedHashMap<>();
        for (Map.Entry<String, ? extends Collection<? extends DtpRwdObjectDTO>> entry
                : sourceObjectsByKey.entrySet()) {
            if (StringUtils.isBlank(entry.getKey())) {
                throw CacheObjectModelExceptionFactory.requiredValue("modelCacheKey");
            }
            preparedRowsByKey.put(entry.getKey(), this.prepareObjectRows(entry.getValue()));
        }
        return preparedRowsByKey;
    }

    /**
     * 批量准备多个关系类型的关系替换范围。
     *
     * <p>不同关系类型之间没有依赖，按类型并行查询；每个类型内部按固定主体切片、
     * 固定并发分组批量查询（组内并行、组间串行）。快照必须取主体在该关系类型下的全项目真值，否则整片替换会把缺的目标当成已失效删掉。</p>
     *
     * @param relationSubjectsByType 关系类型到「主体所在端 + 当前主体 ID + 仅清理主体 ID」的映射
     * @return 关系类型到关系替换范围的映射，顺序与入参一致
     * @since v7.260802.0
     */
    private @NonNull Map<DtpRwdRelationTypeEnum, List<CacheObjectRelReplaceScope>> prepareAllRelations(
            @NonNull Map<DtpRwdRelationTypeEnum, Triple<CacheObjectRelSubjectSideEnum,
                    Collection<String>, Collection<String>>> relationSubjectsByType) {
        Map<DtpRwdRelationTypeEnum, CompletableFuture<Collection<DtpRwdObjectDTO>>> futuresByType =
                new LinkedHashMap<>();
        relationSubjectsByType.forEach((relationType, subject) ->
                futuresByType.put(relationType, CompletableFuture.supplyAsync(
                        () -> this.listRelationSnapshot(
                                relationType, subject.getLeft(), subject.getMiddle(), subject.getRight()),
                        BusinessThreadPoolExecutor.ttlExecutor())));
        // 按入参顺序组装，保证关系替换顺序稳定
        Map<DtpRwdRelationTypeEnum, List<CacheObjectRelReplaceScope>> relationScopesByType =
                new LinkedHashMap<>();
        futuresByType.forEach((relationType, future) ->
                relationScopesByType.put(relationType, this.toRelationScopes(
                        relationType, relationSubjectsByType.get(relationType).getLeft(),
                        future.join())));
        return relationScopesByType;
    }

    /**
     * 查询当前主体在指定关系类型下的全项目真值，并附加仅清理主体的空快照。
     *
     * <p>当前主体未命中 RWD 时同样保留空目标；仅清理主体不参与查询和回填，避免上一版
     * 独有主体在 RWD 中仍存在的关系被重新写回。同一主体重复声明时以当前真值为准。</p>
     *
     * @param relationType 关系类型
     * @param subjectSide 主体所在的一端
     * @param currentSubjectIds 当前需要查询完整真值的主体 ID
     * @param cleanupOnlySubjectIds 只需删除旧关系的上一版独有主体 ID
     * @return 当前主体真值与仅清理主体空目标组成的完整替换快照
     * @since v7.261001.0
     */
    private @NonNull Collection<DtpRwdObjectDTO> listRelationSnapshot(
            @NonNull DtpRwdRelationTypeEnum relationType,
            @NonNull CacheObjectRelSubjectSideEnum subjectSide,
            @NonNull Collection<String> currentSubjectIds,
            @NonNull Collection<String> cleanupOnlySubjectIds) {
        Set<String> currentSubjectIdSet = new LinkedHashSet<>(currentSubjectIds);
        Set<String> cleanupOnlySubjectIdSet = new LinkedHashSet<>(cleanupOnlySubjectIds);
        // 当前主体已有最新真值，重复声明必须移除清理标记，否则同一主体会形成冲突范围
        cleanupOnlySubjectIdSet.removeAll(currentSubjectIdSet);
        if (currentSubjectIdSet.isEmpty() && cleanupOnlySubjectIdSet.isEmpty()) {
            return Collections.emptyList();
        }
        Map<String, DtpRwdObjectDTO> relationObjectsById = this.listCurrentRelationSnapshots(
                relationType, subjectSide, currentSubjectIdSet);
        // 清理与重建是两个独立步骤：先完成当前主体回填，再追加只删不写所需的空快照
        this.appendCleanupOnlyRelationSnapshots(relationObjectsById, cleanupOnlySubjectIdSet);
        return relationObjectsById.values();
    }

    /**
     * 查询并回填当前主体的完整关系真值。
     *
     * <p>没有当前主体时直接返回空索引，不发起 RWD 请求；仅清理主体由独立步骤处理，
     * 防止旧主体仍存在于 RWD 的关系混入当前快照。主体按 {@link #RELATION_SUBJECT_BATCH_SIZE}
     * 切片、{@link #RELATION_SUBJECT_PARALLELISM} 片一组有界并行查询，避免全量主体单请求打爆 BDTP。</p>
     *
     * @param relationType 关系类型
     * @param subjectSide 主体所在的一端
     * @param currentSubjectIds 已去重的当前主体 ID
     * @return 以当前主体 ID 为索引的关系快照
     * @since v7.261001.0
     */
    private @NonNull Map<String, DtpRwdObjectDTO> listCurrentRelationSnapshots(
            @NonNull DtpRwdRelationTypeEnum relationType,
            @NonNull CacheObjectRelSubjectSideEnum subjectSide,
            @NonNull Set<String> currentSubjectIds) {
        Map<String, DtpRwdObjectDTO> relationObjectsById = new LinkedHashMap<>();
        for (String subjectId : currentSubjectIds) {
            relationObjectsById.put(subjectId, DtpRwdObjectDTO.emptyRelationObject(subjectId));
        }
        if (currentSubjectIds.isEmpty()) {
            // 空端点集合会被判定为无效参数并静默返回空结果，因此不能发起远程请求
            return relationObjectsById;
        }
        // 切片间主体不重叠，各片命中的目标直接归并到同一索引；索引在查询前已预建，
        // 并行片只做读取和各自主体 DTO 的追加，无跨片共享 mutation
        for (List<List<String>> partitionGroup : Iterables.partition(
                Iterables.partition(currentSubjectIds, RELATION_SUBJECT_BATCH_SIZE),
                RELATION_SUBJECT_PARALLELISM)) {
            List<CompletableFuture<Void>> futures = new ArrayList<>(partitionGroup.size());
            for (List<String> subjectIdPartition : partitionGroup) {
                futures.add(CompletableFuture.runAsync(() -> this.fillRelationSnapshotPartition(
                                relationObjectsById, relationType, subjectSide, subjectIdPartition),
                        BusinessThreadPoolExecutor.ttlExecutor()));
            }
            CompletableFuture.allOf(futures.toArray(new CompletableFuture[0])).join();
        }
        return relationObjectsById;
    }

    /**
     * 查询一个主体切片的关系真值并归并进主体索引。
     *
     * <p>只回填本片主体：并行切片下即使响应携带别片主体的脏数据，也不会跨片写同一主体 DTO。</p>
     *
     * @param relationObjectsById 以当前主体 ID 为索引的关系快照
     * @param relationType 关系类型
     * @param subjectSide 主体所在的一端
     * @param subjectIds 当前切片的主体 ID
     * @since v7.261102.0
     */
    private void fillRelationSnapshotPartition(
            @NonNull Map<String, DtpRwdObjectDTO> relationObjectsById,
            @NonNull DtpRwdRelationTypeEnum relationType,
            @NonNull CacheObjectRelSubjectSideEnum subjectSide,
            @NonNull List<String> subjectIds) {
        Set<String> partitionSubjectIds = new LinkedHashSet<>(subjectIds);
        DtpRwdObjectQueryParam queryParam = new DtpRwdObjectQueryParam();
        DtpRwdObjectRelationQueryParam relationParam =
                new DtpRwdObjectRelationQueryParam(relationType);
        // 当前主体已知、另一端集合无法枚举：FROM 查 to 侧，TO 查 from 侧
        if (subjectSide == CacheObjectRelSubjectSideEnum.FROM) {
            queryParam.setRelationTo(relationParam.setObjFrom(subjectIds));
        } else {
            queryParam.setRelationFrom(relationParam.setObjTo(subjectIds));
        }
        // 不限定另一端 classCode：类型由关系本身约束，白名单会在新增类型时漏目标
        queryParam.addWithColumn(
                DtpRwdObjectDTO.Fields.id, DtpRwdObjectDTO.Fields.relObjIds);
        // 响应是「另一端对象 → 命中的主体」，只回填当前主体；范围外对象忽略
        for (DtpRwdObjectDTO otherEnd : this.dtpRwdClientService.listObject(queryParam)) {
            if (otherEnd.getRelObjIds() == null) {
                continue;
            }
            for (String subjectId : otherEnd.getRelObjIds()) {
                // 只回填本片主体，范围外对象忽略；本片主体必然已预建进索引
                if (partitionSubjectIds.contains(subjectId)) {
                    relationObjectsById.get(subjectId).addRelObjId(otherEnd.getId());
                }
            }
        }
    }

    /**
     * 为仅清理主体追加空关系快照。
     *
     * <p>空目标会让后续替换只删除旧行、不插入新行。该步骤必须在当前主体回填后执行，
     * 且不得覆盖当前主体已经取得的关系真值。</p>
     *
     * @param relationObjectsById 已完成当前主体回填的快照索引
     * @param cleanupOnlySubjectIds 已去重并排除当前主体的仅清理主体 ID
     * @since v7.261001.0
     */
    private void appendCleanupOnlyRelationSnapshots(
            @NonNull Map<String, DtpRwdObjectDTO> relationObjectsById,
            @NonNull Set<String> cleanupOnlySubjectIds) {
        for (String subjectId : cleanupOnlySubjectIds) {
            relationObjectsById.putIfAbsent(
                    subjectId, DtpRwdObjectDTO.emptyRelationObject(subjectId));
        }
    }

    /**
     * 在事务内逐 Key UPSERT 对象、模型视图和键关联。
     *
     * @param preparedRowsByKey 缓存 Key 到预处理对象行的映射
     * @since v7.260802.0
     */
    private void upsertAllKeys(
            @NonNull Map<String, PreparedObjectRows> preparedRowsByKey) {
        for (Map.Entry<String, PreparedObjectRows> entry : preparedRowsByKey.entrySet()) {
            PreparedObjectRows preparedRows = entry.getValue();
            this.cacheObjectRepository.upsertObjects(preparedRows.objects);
            this.cacheObjectModelViewRepository.upsertModelViews(preparedRows.modelViews);
            this.cacheObjectRepository.replaceObjectIds(
                    entry.getKey(), preparedRows.objectIds);
        }
    }

    /**
     * 在事务内替换所有关系类型的完整关系快照。
     *
     * @param relationScopesByType 关系类型到关系替换范围的映射
     * @since v7.260802.0
     */
    private void replaceAllRelations(
            @NonNull Map<DtpRwdRelationTypeEnum, List<CacheObjectRelReplaceScope>>
                    relationScopesByType) {
        for (Map.Entry<DtpRwdRelationTypeEnum, List<CacheObjectRelReplaceScope>> entry
                : relationScopesByType.entrySet()) {
            List<CacheObjectRelReplaceScope> scopes = entry.getValue();
            if (!scopes.isEmpty()) {
                this.cacheObjectRelRepository.replaceRelations(scopes);
            }
        }
    }

    /**
     * 在事务开始前把完整 RWD 快照投影为对象和模型视图记录。
     *
     * <p>每个源对象只序列化一次，同一字段 Map 同时交给两个投影转换器。</p>
     *
     * @param sourceObjects 当前缓存 Key 的完整对象快照
     * @return 已完成校验和投影的本地记录
     * @throws BusinessException RWD 对象无法转换时抛出
     * @since v7.260701.0
     */
    private @NonNull PreparedObjectRows prepareObjectRows(
            @NonNull Collection<? extends DtpRwdObjectDTO> sourceObjects) {
        List<CacheObject> objects = new ArrayList<>(sourceObjects.size());
        List<CacheObjectModelView> modelViews = new ArrayList<>(sourceObjects.size());
        for (DtpRwdObjectDTO sourceObject : sourceObjects) {
            String objectJson = ObjectMapperUtils.writeValueAsStringFailSafe(sourceObject);
            if (StringUtils.isBlank(objectJson)) {
                throw CacheObjectModelExceptionFactory.invalidStructure("rwdObject");
            }
            Map<String, Object> actualFields = ObjectMapperUtils.readMapFailSafe(objectJson);
            if (actualFields == null) {
                throw CacheObjectModelExceptionFactory.invalidStructure("rwdObject");
            }
            objects.add(this.cacheObjectRecordConverter.toCacheObject(actualFields));
            modelViews.add(this.cacheObjectModelViewRecordConverter.toModelView(actualFields));
        }
        List<String> objectIds = objects.stream()
                .map(CacheObject::getId)
                .collect(Collectors.toList());
        return new PreparedObjectRows(objectIds, objects, modelViews);
    }

    /**
     * 在事务开始前校验关系 DTO，并转换为资源层替换范围。
     *
     * <p>同一关系类型下每个主体只能出现一次，因为每个 DTO 都声明该主体的完整目标集合；
     * 重复主体无法判定哪一份是权威快照，必须在删除旧关系前拒绝。</p>
     *
     * @param relationType 关系类型
     * @param subjectSide  主体所在的一端，决定从哪一侧反查目标
     * @param relationObjects 调用方准备的完整关系对象快照，{@code id} 是主体
     * @return 已校验的资源层替换范围
     * @throws BusinessException 主体、目标或完整范围冲突时抛出
     * @since v7.260701.0
     */
    private @NonNull List<CacheObjectRelReplaceScope> toRelationScopes(
            @NonNull DtpRwdRelationTypeEnum relationType,
            @NonNull CacheObjectRelSubjectSideEnum subjectSide,
            @NonNull Collection<? extends DtpRwdObjectDTO> relationObjects) {
        if (CollectionUtils.isEmpty(relationObjects)) {
            return Collections.emptyList();
        }
        List<CacheObjectRelReplaceScope> result = new ArrayList<>(relationObjects.size());
        Set<String> subjectIds = new LinkedHashSet<>();
        for (DtpRwdObjectDTO relationObject : relationObjects) {
            if (relationObject == null || StringUtils.isBlank(relationObject.getId())) {
                throw CacheObjectModelExceptionFactory.requiredValue("relationObject.id");
            }
            if (!subjectIds.add(relationObject.getId())) {
                throw CacheObjectModelExceptionFactory.invalidStructure(
                        "relationObject.scope");
            }
            List<String> targetIds = relationObject.getRelObjIds() == null
                    ? Collections.emptyList()
                    : new ArrayList<>(relationObject.getRelObjIds());
            if (targetIds.stream().anyMatch(StringUtils::isBlank)) {
                throw CacheObjectModelExceptionFactory.requiredValue(
                        "relationObject.relObjId");
            }
            result.add(new CacheObjectRelReplaceScope(
                    relationObject.getId(),
                    relationType.value().getLeft(),
                    relationType.value().getRight(),
                    targetIds,
                    subjectSide));
        }
        return result;
    }

    /**
     * 按调用方给定顺序执行已准备的本地扩展动作。
     *
     * @param writeActions 已准备的有序本地写入动作
     * @since v7.260701.0
     */
    private void executeWriteActions(
            @NonNull Collection<CacheWriteAction> writeActions) {
        for (CacheWriteAction writeAction : writeActions) {
            writeAction.execute();
        }
    }

    /**
     * 执行短事务。SQL、连接和事务错误继续上抛，返回 {@code false} 时显式回滚。
     *
     * @param callback 本地事务操作
     * @return 是否完成事务操作并提交
     * @since v7.260701.0
     */
    private boolean executeTransaction(@NonNull BooleanSupplier callback) {
        TransactionTemplate transactionTemplate = new TransactionTemplate(this.transactionManager);
        Boolean completed = transactionTemplate.execute(status -> {
            boolean callbackCompleted = callback.getAsBoolean();
            if (!callbackCompleted) {
                status.setRollbackOnly();
            }
            return callbackCompleted;
        });
        return Boolean.TRUE.equals(completed);
    }

    /**
     * 在项目级保存锁内完成一次数据库事务，锁等待超时最多重试两次。
     *
     * @param callback 本地事务动作
     * @return 是否提交成功
     * @since v7.260802.0
     */
    private boolean executeWithObjectModelWriteLock(@NonNull BooleanSupplier callback) {
        CacheLockKey.Key key = CacheLockKey.CacheObjectModelWrite.cache();
        return this.redissonDistributedLockerService.executeWithLock(
                key.getKey(), key.getExpire().getSeconds(),
                () -> this.executeTransaction(callback), 5000L, 10000L);
    }

    /**
     * 事务开始前已经准备好的对象写入记录。
     *
     * @since v7.260701.0
     */
    private static final class PreparedObjectRows {

        /**
         * 当前 Key 的完整对象 ID。
         *
         * @since v7.260701.0
         */
        private final @NonNull List<String> objectIds;

        /**
         * 已完成投影的对象主表记录。
         *
         * @since v7.260701.0
         */
        private final @NonNull List<CacheObject> objects;

        /**
         * 已完成投影的模型视图记录。
         *
         * @since v7.260701.0
         */
        private final @NonNull List<CacheObjectModelView> modelViews;

        /**
         * 创建一个已完成事务外投影的对象写入范围。
         *
         * @param objectIds 当前 Key 的完整对象 ID
         * @param objects 对象主表记录
         * @param modelViews 模型视图记录
         * @since v7.260701.0
         */
        private PreparedObjectRows(
                @NonNull List<String> objectIds,
                @NonNull List<CacheObject> objects,
                @NonNull List<CacheObjectModelView> modelViews) {
            super();
            this.objectIds = objectIds;
            this.objects = objects;
            this.modelViews = modelViews;
        }
    }
}
