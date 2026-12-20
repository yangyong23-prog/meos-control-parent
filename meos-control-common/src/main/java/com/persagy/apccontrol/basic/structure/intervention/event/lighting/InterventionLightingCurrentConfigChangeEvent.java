package com.persagy.apccontrol.basic.structure.intervention.event.lighting;

import com.persagy.apccontrol.basic.structure.intervention.event.BaseInterventionConfigChangeEvent;
import com.persagy.apccontrol.basic.structure.intervention.model.InterventionConfigData;
import com.persagy.apccontrol.basic.structure.intervention.model.domain.InterventionConfigModel;
import com.persagy.apccontrol.basic.structure.intervention.model.dto.ReleaseInterventionCommand;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

import java.util.Collection;
import java.util.Collections;
import java.util.Optional;

/**
 * 照明干预当前生效配置变动事件
 *
 * @author JiYinchuan
 * @since 5.240702.0
 */
@Getter
@ToString(callSuper = true)
@EqualsAndHashCode(callSuper = true)
public class InterventionLightingCurrentConfigChangeEvent<T extends InterventionConfigData>
        extends BaseInterventionConfigChangeEvent<T> {

    /**
     * 解除干预指令
     */
    private final Collection<ReleaseInterventionCommand> releaseCommands;

    public InterventionLightingCurrentConfigChangeEvent(
            InterventionConfigModel<T> source,
            Collection<ReleaseInterventionCommand> releaseCommands) {
        super(source);
        this.releaseCommands = Optional.ofNullable(releaseCommands).orElse(Collections.emptyList());
    }

}
