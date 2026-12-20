package com.persagy.apccontrol.service.impl;

import com.persagy.apccontrol.basic.model.param.log.PageBroadcastQueryParam;
import com.persagy.apccontrol.basic.model.vo.FeedbackInfoMsgMqttVO;
import com.persagy.apccontrol.basic.model.vo.log.TodayLogSummaryVo;
import com.persagy.apccontrol.basic.service.common.PageBroadcastMsgQueryService;
import com.persagy.apccontrol.basic.service.runninglog.NowRunningLogService;
import com.persagy.apccontrol.service.RunningLogEdgeService;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;

import jakarta.annotation.Resource;
import java.util.List;

/**
 * 页面播报本地服务
 *
 * @author JiYinchuan
 * @since 5.241201.0
 */
@Service
public class PageBroadcastMsgQueryEdgeServiceImpl implements PageBroadcastMsgQueryService {

    // 延迟注入打断循环依赖：RunningLogEdgeServiceImpl -> PageBroadcastMsgServiceImpl -> 本类 -> RunningLogEdgeServiceImpl。
    // 本类只是转发调用，两个方法都在运行时才用到 runningLogEdgeService，启动时不需要真实实例。
    @Resource
    @Lazy
    private RunningLogEdgeService runningLogEdgeService;
    @Resource
    private NowRunningLogService nowRunningLogService;
    
    @Override
    public List<FeedbackInfoMsgMqttVO.PageBroadcastContent> listPageBroadcastMsg(PageBroadcastQueryParam param) {
        return runningLogEdgeService.listPageBroadcastMsg(param);
    }

    @Override
    public TodayLogSummaryVo todayLogSummary() {
        TodayLogSummaryVo todayLogSummaryVo = runningLogEdgeService.todayLogSummary();
        //新版统计
        TodayLogSummaryVo logSummaryVo = nowRunningLogService.todayLogSummary();
        //合并结果
        todayLogSummaryVo.combinedResult(logSummaryVo);
        return todayLogSummaryVo;
    }
}
