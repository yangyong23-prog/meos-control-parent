package com.persagy.apccontrol.basic.outside.dto.riskevent;

import com.persagy.apccontrol.basic.outside.enums.ExceptionEventStatus;
import com.persagy.apccontrol.basic.outside.enums.abnormalevent.ImportanceDegreeEnum;
import com.persagy.apccontrol.basic.outside.feign.model.response.exceptionevent.ExceptionEventProblemResponse;
import com.persagy.apccontrol.basic.outside.vo.riskevent.ExceptionEventBaseInfoVO;
import com.persagy.apccontrol.basic.outside.vo.riskevent.SimpleRiskEventDTO;
import com.persagy.apccontrol.basic.outside.vo.riskevent.SolveProcessEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;

/**
 * 异常事件队列消息
 *
 * @author LiuYang
 * @version 1.0.0
 * @date 2024/10/18 11:31
 * @since v5.241002.0
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = false)
@Schema(name = "异常事件队列消息")
public class ExceptionEventMsgDTO {

    @Schema(description = "异常事件id")
    private Long id;

    @Schema(description = "项目id")
    private String projectId;

    @Schema(description = "集团编码")
    private String groupCode;

    @Schema(description = "一级风控目标")
    private Set<String> riskMeasureAimLevel1Collect;

    @Schema(description = "二级风控目标")
    private Set<String> riskMeasureAimLevel2Collect;

    @Schema(description = "所属异常事件状态")
    private ExceptionEventStatus exceptionEventStatus;

    @Schema(description = "对象实例列表")
    private List<ExceptionEventBaseInfoVO.ExceptionInstance> instances;

    @Schema(description = "问题列表")
    private List<ExceptionEventBaseInfoVO.ExceptionProblem> problems;

    @Schema(description = "始发时间")
    private String exceptionStartTime;

    @Schema(description = "结束时间")
    private String exceptionEndTime;

    @Schema(description = "状态更新时间")
    private String exceptionStatusUpdateTime;

    @Schema(description = "已解决问题数量")
    private Integer resolvedProblemCount;

    @Schema(description = "所有问题数量")
    private Integer allProblemCount;

    @Schema(description = "严重程度")
    private ImportanceDegreeEnum importanceDegree;

    @Schema(description = "持续时间,单位分钟")
    private Long duration;

    //--------------------------250701新增字段start----------------------
    @Schema(description = "始发问题")
    private ExceptionEventProblemResponse originalProblem;

    @Schema(description = "最早要求解决时间")
    private LocalDateTime minRequireSolveTime;

    @Schema(description = "最晚要求解决时间")
    private LocalDateTime maxRequireSolveTime;

    @Schema(description = "异常事件是否已逾期")
    private boolean overdue;

    @Schema(description = "关联风险事件")
    private List<SimpleRiskEventDTO> relatedRiskEvents;

    @Schema(description = "处理进程")
    private SolveProcessEnum solveProcess;

    /**
     * 事件编号
     */
    private String eventNumber;
    //--------------------------250701新增字段end----------------------

}
