package com.persagy.apccontrol.basic.resource.cache.impl;

import com.google.common.collect.Iterables;
import com.persagy.apccontrol.basic.config.dao.BaseServiceImpl;
import com.persagy.apccontrol.basic.mapper.cache.CacheObjectRelMapper;
import com.persagy.apccontrol.basic.model.entity.cache.CacheObjectRel;
import com.persagy.apccontrol.basic.resource.cache.CacheObjectRelService;
import com.persagy.apccontrol.basic.resource.cache.param.CacheObjectRelQueryDaoParam;
import com.persagy.apccontrol.basic.resource.cache.param.CacheObjectRelReplaceScope;
import com.persagy.apccontrol.basic.resource.cache.support.CacheBatchExecutor;
import com.persagy.apccontrol.basic.structure.cache.enumeration.CacheObjectRelSubjectSideEnum;
import com.persagy.framework.common.context.ContextUtil;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.tuple.Pair;
import org.jspecify.annotations.NonNull;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * 缓存对象关系资源服务实现。
 *
 * @author JiYinchuan
 * @since v7.260701.0
 */
@Service
@Validated
public class CacheObjectRelServiceImpl
        extends BaseServiceImpl<CacheObjectRelMapper, CacheObjectRel>
        implements CacheObjectRelService {

    /**
     * 单次关系范围删除数量上限。
     *
     * @since v7.260701.0
     */
    private static final int DELETE_SCOPE_BATCH_SIZE = 2000;

    @Override
    public @NonNull List<CacheObjectRel> listForward(@NonNull CacheObjectRelQueryDaoParam param) {
        if (CollectionUtils.isEmpty(param.getObjectIds())) {
            return Collections.emptyList();
        }
        return super.getBaseMapper().listByFrom(
                ContextUtil.getProjectId(), param, param.toSelectColumns());
    }

    @Override
    public @NonNull List<CacheObjectRel> listReverse(@NonNull CacheObjectRelQueryDaoParam param) {
        if (CollectionUtils.isEmpty(param.getRelObjectIds())) {
            return Collections.emptyList();
        }
        return super.getBaseMapper().listByTo(
                ContextUtil.getProjectId(), param, param.toSelectColumns());
    }

    @Override
    public void addRelations(@NonNull Collection<CacheObjectRel> relations) {
        String projectId = ContextUtil.getProjectId();
        for (CacheObjectRel relation : relations) {
            relation.setProjectId(projectId);
            // 手写 XML 插入不会触发 MyBatis-Plus 的主键和审计字段自动填充。
            super.fillInsertDefaultValue(relation);
        }
        CacheBatchExecutor.execute(
                relations, partition -> super.getBaseMapper().insertBatch(partition));
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void replaceRelations(@NonNull Collection<CacheObjectRelReplaceScope> scopes) {
        if (CollectionUtils.isEmpty(scopes)) {
            return;
        }
        // 替换 = 先按主体把旧行删干净，再插新行。两个方向的删除条件不同，所以分开两步。
        String projectId = ContextUtil.getProjectId();
        this.deleteForwardScopes(projectId, scopes);
        this.deleteReverseScopes(projectId, scopes);
        this.addRelations(this.toRelations(scopes));
    }

    @Override
    public void removeForwardRelations(
            @NonNull Collection<String> objectIds,
            @NonNull String graphCode,
            @NonNull String relCode) {
        if (CollectionUtils.isEmpty(objectIds)) {
            return;
        }
        String projectId = ContextUtil.getProjectId();
        // 复用缓存 DML 统一分片，限制万级回路生成的单条 IN SQL 长度。
        CacheBatchExecutor.execute(objectIds, partition ->
                super.getBaseMapper().deleteForward(
                        projectId, partition, graphCode, relCode));
    }

    @Override
    public void removeReverseRelations(
            @NonNull Collection<String> relObjectIds,
            @NonNull String graphCode,
            @NonNull String relCode) {
        if (CollectionUtils.isEmpty(relObjectIds)) {
            return;
        }
        String projectId = ContextUtil.getProjectId();
        CacheBatchExecutor.execute(relObjectIds, partition ->
                super.getBaseMapper().deleteReverse(
                        projectId, partition, graphCode, relCode));
    }

    /**
     * 删除主体落在起点（FROM）的旧关系。
     *
     * <p>这个方向每条关系自带 graph/rel，直接把范围交给 Mapper 按
     * {@code object_id + graph/rel} 整片删除即可。</p>
     *
     * @param projectId 项目 ID
     * @param scopes    待替换的关系范围，方向不匹配的会被跳过
     * @since v7.261001.0
     */
    private void deleteForwardScopes(
            @NonNull String projectId,
            @NonNull Collection<CacheObjectRelReplaceScope> scopes) {
        List<CacheObjectRelReplaceScope> forwardScopes = new ArrayList<>();
        for (CacheObjectRelReplaceScope scope : scopes) {
            if (scope.getSubjectSide() == CacheObjectRelSubjectSideEnum.FROM) {
                forwardScopes.add(scope);
            }
        }
        for (List<CacheObjectRelReplaceScope> partition : Iterables.partition(
                forwardScopes, CacheObjectRelServiceImpl.DELETE_SCOPE_BATCH_SIZE)) {
            super.getBaseMapper().deleteScopes(projectId, partition);
        }
    }

    /**
     * 删除主体落在终点（TO）的旧关系。
     *
     * <p>{@code deleteReverse} 一次只接受一种 graph/rel，所以先按关系类型把主体归并，
     * 再按主体分批删；否则同一关系类型的主体会重复发起删除。</p>
     *
     * @param projectId 项目 ID
     * @param scopes    待替换的关系范围，方向不匹配的会被跳过
     * @since v7.261001.0
     */
    private void deleteReverseScopes(
            @NonNull String projectId,
            @NonNull Collection<CacheObjectRelReplaceScope> scopes) {
        Map<Pair<String, String>, Set<String>> subjectIdsByRelation = new LinkedHashMap<>();
        for (CacheObjectRelReplaceScope scope : scopes) {
            if (scope.getSubjectSide() != CacheObjectRelSubjectSideEnum.TO) {
                continue;
            }
            subjectIdsByRelation
                    .computeIfAbsent(Pair.of(scope.getGraphCode(), scope.getRelCode()),
                            key -> new LinkedHashSet<>())
                    .add(scope.getObjectId());
        }
        subjectIdsByRelation.forEach((relationKey, subjectIds) -> {
            for (List<String> partition : Iterables.partition(
                    subjectIds, CacheObjectRelServiceImpl.DELETE_SCOPE_BATCH_SIZE)) {
                super.getBaseMapper().deleteReverse(projectId, partition,
                        relationKey.getLeft(), relationKey.getRight());
            }
        });
    }

    /**
     * 把替换范围展开成待插入的关系行。
     *
     * <p>{@code scope.objectId} 恒为主体：主体在起点时直接写 {@code object_id}，
     * 主体在终点时交换两列，让主体落在 {@code rel_object_id}，读侧才能按关系方向命中。</p>
     *
     * @param scopes 待替换的关系范围
     * @return 待插入的关系行
     * @since v7.261001.0
     */
    private @NonNull List<CacheObjectRel> toRelations(
            @NonNull Collection<CacheObjectRelReplaceScope> scopes) {
        List<CacheObjectRel> relations = new ArrayList<>();
        for (CacheObjectRelReplaceScope scope : scopes) {
            boolean subjectIsFrom = scope.getSubjectSide() == CacheObjectRelSubjectSideEnum.FROM;
            for (String relObjectId : scope.getRelObjectIds()) {
                relations.add(subjectIsFrom
                        ? this.newRelation(scope.getObjectId(), scope.getGraphCode(),
                                scope.getRelCode(), relObjectId)
                        : this.newRelation(relObjectId, scope.getGraphCode(),
                                scope.getRelCode(), scope.getObjectId()));
            }
        }
        return relations;
    }

    /**
     * 创建一条物理方向的关系行。
     *
     * @param objectId    起点对象 ID
     * @param graphCode   图谱编码
     * @param relCode     关系编码
     * @param relObjectId 终点对象 ID
     * @return 待插入的关系行
     * @since v7.261001.0
     */
    private @NonNull CacheObjectRel newRelation(
            @NonNull String objectId,
            @NonNull String graphCode,
            @NonNull String relCode,
            @NonNull String relObjectId) {
        CacheObjectRel relation = new CacheObjectRel();
        relation.setObjectId(objectId);
        relation.setGraphCode(graphCode);
        relation.setRelCode(relCode);
        relation.setRelObjectId(relObjectId);
        return relation;
    }
}
