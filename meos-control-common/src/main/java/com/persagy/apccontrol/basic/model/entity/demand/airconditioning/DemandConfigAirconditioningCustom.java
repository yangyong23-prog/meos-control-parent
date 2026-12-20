package com.persagy.apccontrol.basic.model.entity.demand.airconditioning;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.handlers.Jackson3TypeHandler;
import com.persagy.apccontrol.basic.model.base.BaseAssignIdDO;
import com.persagy.apccontrol.basic.model.dto.demand.airconditioning.DemandConfigAirconditioningCustomDTO;
import com.persagy.apccontrol.basic.structure.demand.enumeration.DemandInstanceTypeEnum;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.io.Serializable;
import java.io.Serial;

/**
 * 需求配置-空调需求配置-定制功能配置表
 *
 * @author JiYinchuan
 * @since 24Q1 T3S1-5.17.0
 */
@Data
@ToString(callSuper = true)
@EqualsAndHashCode(callSuper = true)
@TableName(value = "demand_config_airconditioning_custom", autoResultMap = true)
public class DemandConfigAirconditioningCustom extends BaseAssignIdDO implements Serializable {

    @Serial
    private static final long serialVersionUID = 7807084415904943337L;

    /**
     * 项目ID
     */
    @TableField(value = "project_id")
    private String projectId;

    /**
     * 需求实例类型
     */
    @TableField(value = "demand_instance_type")
    private DemandInstanceTypeEnum demandInstanceType;

    /**
     * 需求实例ID
     */
    @TableField(value = "demand_instance_id")
    private String demandInstanceId;

    /**
     * 需求实例
     */
    @TableField(exist = false)
    private String demandInstanceName;

    /**
     * 配置数据
     */
    @TableField(value = "config_data", typeHandler = Jackson3TypeHandler.class)
    private DemandConfigAirconditioningCustomDTO configData;

    /**
     * 关联需求模版ID
     */
    @TableField(value = "rel_template_id")
    private String relTemplateId;

    /**
     * 关联需求场景ID
     */
    @TableField(value = "rel_scene_id")
    private String relSceneId;

}