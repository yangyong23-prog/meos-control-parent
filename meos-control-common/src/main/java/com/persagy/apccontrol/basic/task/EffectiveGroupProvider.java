package com.persagy.apccontrol.basic.task;

import com.persagy.apccontrol.basic.config.properties.FlywayTenantProperties;
import com.persagy.apccontrol.basic.config.properties.TenantProperties;
import com.persagy.apccontrol.basic.executor.log.LogComponent;
import com.persagy.apccontrol.basic.model.dto.GroupDTO;
import com.persagy.apccontrol.basic.outside.feign.service.MidPermissionClientService;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.tuple.Pair;
import org.jspecify.annotations.NonNull;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * 任务遍历的统一集团范围提供者
 *
 * <p>集团范围以 flyway 建库清单（paas.flyway.multi-tenant.tenants）为准：清单内的集团才是
 * 本部署实际建库生效的集团，不再依赖运维平台返回的全量集团。清单为空（本地开发关闭迁移等场景）
 * 时回退查询运维平台有效集团，保持旧行为。tenant.data.init.assign-tenants 作为兼容过滤在此
 * 统一叠加，各遍历入口（BaseXXJob、BaseTask、启动恢复任务、debug 接口）不再各自过滤。</p>
 *
 * @since v7.261102.0
 */
@Component
public class EffectiveGroupProvider implements LogComponent {

    private final @NonNull FlywayTenantProperties flywayTenantProperties;
    private final @NonNull TenantProperties tenantProperties;
    private final @NonNull MidPermissionClientService midPermissionClientService;

    /**
     * 创建统一集团范围提供者。
     *
     * @param flywayTenantProperties   flyway 建库清单配置
     * @param tenantProperties         租户初始化配置（assign-tenants 兼容过滤）
     * @param midPermissionClientService 运维平台客户端服务，仅用于空清单回退
     * @since v7.261102.0
     */
    public EffectiveGroupProvider(
            @NonNull FlywayTenantProperties flywayTenantProperties,
            @NonNull TenantProperties tenantProperties,
            @NonNull MidPermissionClientService midPermissionClientService) {
        this.flywayTenantProperties = flywayTenantProperties;
        this.tenantProperties = tenantProperties;
        this.midPermissionClientService = midPermissionClientService;
    }

    /**
     * 列出本次任务遍历生效的集团编码。
     *
     * <p>flyway 清单非空时以清单为准，为空时回退运维平台有效集团；两种来源都会清洗空白与
     * 重复编码，并统一叠加 assign-tenants 过滤（为空保留全部）。</p>
     *
     * @return 生效集团编码列表（不可变，调用方不得修改）
     * @since v7.261102.0
     */
    public @NonNull List<String> listEffectiveGroupCodes() {
        List<String> tenants = this.flywayTenantProperties.getTenants();
        List<String> groupCodes;
        if (CollectionUtils.isNotEmpty(tenants)) {
            // 与建库清单同源：清单内集团才是本部署生效集团；清洗空白与重复编码防止 Nacos 配置手误
            groupCodes = tenants.stream()
                    .filter(StringUtils::isNotBlank)
                    .map(String::trim)
                    .distinct()
                    .toList();
            this.logInstance().info("以 flyway 建库清单为准", Pair.of("groupCodes", groupCodes));
        } else {
            // 空清单回退旧链路：本地开发关闭迁移时不配清单，仍按运维平台有效集团执行
            groupCodes = this.midPermissionClientService.listGroupOfValid(false, false).stream()
                    .map(GroupDTO::getGroupCode)
                    .filter(StringUtils::isNotBlank)
                    .distinct()
                    .toList();
            this.logInstance().info("flyway 建库清单为空，回退运维平台有效集团", Pair.of("groupCodes", groupCodes));
        }
        // assign-tenants 兼容过滤统一在此叠加；该配置逐步废弃、以 flyway 清单为准，届时只改这里
        List<String> assignTenants = this.tenantProperties.getAssignTenants();
        if (CollectionUtils.isNotEmpty(assignTenants)) {
            groupCodes = groupCodes.stream()
                    .filter(assignTenants::contains)
                    .toList();
            this.logInstance().info("按 assign-tenants 过滤集团", List.of(
                    Pair.of("assignTenants", assignTenants), Pair.of("hitGroupCodes", groupCodes)));
        }
        return groupCodes;
    }

    /**
     * 获取日志标签。
     *
     * @return 日志标签
     * @since v7.261102.0
     */
    @Override
    public String logTag() {
        return "集团范围";
    }
}