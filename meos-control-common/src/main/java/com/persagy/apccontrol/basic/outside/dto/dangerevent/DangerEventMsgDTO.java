package com.persagy.apccontrol.basic.outside.dto.dangerevent;

import com.persagy.apccontrol.basic.model.enumtype.dangerevent.StatusEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.io.Serial;
import java.time.LocalDateTime;
import java.util.List;

/**
 * 风险事件队列消息
 *
 * @author LiuYang
 * @version 1.0.0
 * @date 2025/02/13 11:31
 * @since 7.250201.0
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = false)
@Schema(name = "风险事件队列消息")
public class DangerEventMsgDTO {

    private List<InstanceTreeStatusDiffs> instanceTreeStatusDiffs;

    @Schema(name = "风险事件变化信息")
    @Data
    public static class InstanceTreeStatusDiffs implements Serializable {
        @Serial
        private static final long serialVersionUID = 7362506138901892592L;
        @Schema(description = "风险事件变化信息")
        private DangerEventMsgDTO.InstanceTreeStatus instanceTreeStatus;

        @Schema(description = "状态变化详情")
        private DiffDetail diffDetail;
    }

    @Schema(name = "风险事件变化信息")
    @Data
    public static class InstanceTreeStatus implements Serializable {
        @Serial
        private static final long serialVersionUID = -8194302876025617470L;

        @Schema(description = "风险事件面客状态")
        private StatusEnum displayStatus;
        @Schema(description = "风险事件id")
        private String id;
        @Schema(description = "状态更新时间")
        private LocalDateTime statusUpdateTime;
    }

    @Schema(name = "状态变化详情")
    @Data
    public static class DiffDetail implements Serializable {
        @Serial
        private static final long serialVersionUID = -8194302876025617470L;

        @Schema(description = "状态变化前后时间")
        private DiffItem statusUpdateTimeDiff;
        @Schema(description = "状态变化前后状态")
        private DiffItem currentStatusDiff;
    }

    @Schema(name = "状态变化项")
    @Data
    public static class DiffItem implements Serializable {
        @Serial
        private static final long serialVersionUID = -8194302876025617470L;

        @Schema(description = "是否变化")
        private Boolean changed;
        @Schema(description = "新数值")
        private String newValue;
        @Schema(description = "旧数值")
        private String oldValue;
    }

}
