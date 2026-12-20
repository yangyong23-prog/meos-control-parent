package com.persagy.apccontrol.config;

import cn.hutool.core.collection.ListUtil;
import com.persagy.apccontrol.basic.config.NacosSwitchConfig;
import com.persagy.apccontrol.basic.config.xxljob.XxlJobConfig;
import com.persagy.apccontrol.basic.config.xxljob.XxlJobService;
import com.persagy.apccontrol.basic.config.xxljob.XxlJobVo;
import com.persagy.apccontrol.basic.opt.OptEdgeScope;
import com.persagy.apccontrol.basic.utils.i18n.LocaleMessageUtil;
import com.persagy.apccontrol.config.SystemInitService;
import com.xxl.job.core.constant.ExecutorBlockStrategyEnum;
import com.xxl.job.core.executor.impl.XxlJobSpringExecutor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;

import jakarta.annotation.Resource;
import java.util.List;

/**
 * @Author : yuyao
 * @Date : 2022/9/11 16:17
 * @Description ：初始化定时任务
 */
@Slf4j
@Component
// 与云端保持一致：开关放在类上。放在方法上只管得住 executor bean，init() 仍会被 InitRunner 执行，
// 继续往调度中心注册/更新任务（本地启动会改 QA 环境调度中心的任务配置）
@ConditionalOnProperty(prefix = "xxl.job", value = "enabled", matchIfMissing = true, havingValue = "true")
public class InitXxlJob implements SystemInitService {

    @Resource
    private XxlJobService xxlJobService;

    @Resource
    private XxlJobConfig xxlJobConfig;

    @Resource
    private NacosSwitchConfig nacosSwitchConfig;

    @Bean
    public XxlJobSpringExecutor xxlJobExecutor() {
        log.info(">>>>>>>>>>> xxl-job config init.");
        XxlJobSpringExecutor xxlJobSpringExecutor = new XxlJobSpringExecutor();
        xxlJobSpringExecutor.setAdminAddresses(xxlJobConfig.getAdminAddresses());
        xxlJobSpringExecutor.setAppname(xxlJobConfig.getAppname());
        xxlJobSpringExecutor.setPort(xxlJobConfig.getPort());
        xxlJobSpringExecutor.setLogPath(xxlJobConfig.getLogPath());
        xxlJobSpringExecutor.setLogRetentionDays(xxlJobConfig.getLogRetentionDays());
        xxlJobSpringExecutor.setAccessToken(xxlJobConfig.getAccessToken());
        return xxlJobSpringExecutor;
    }

    /**
     * XxlJob自动配置任务
     *
     * @author yuyao
     * @date 2022/4/25 17:29
     * @Return void
     */
    @Override
    public void init() {
        log.info("初始 XxlJob自动配置任务 开始........");

        //重新创建任务
        List<XxlJobVo> list = ListUtil.toList();
        // meos-ai 平台无上游服务，蓄冷蓄热历史存储任务在注册时即排除（不注册），而非执行时跳过；
        // opt：边缘盒子不部署 ai-au（switch.opt.edgeNoAiAu=true）时同样不注册，
        // 已存在的任务会被下面的 removeJob(list) 当作“不在列表中”删除
        if (!Boolean.TRUE.equals(nacosSwitchConfig.getMeosAi()) && !OptEdgeScope.noAiAu()) {
            list.add(new XxlJobVo(LocaleMessageUtil.getMessage("key_7050bf83c2e24116a819c1bc5795282e"), "0 5 0 * * ?", "historyStorageHandler"
                    , ExecutorBlockStrategyEnum.DISCARD_LATER, ""));
        }
        // rcRunStatus补偿任务，每30秒执行一次
        list.add(new XxlJobVo(LocaleMessageUtil.getMessage("key_rc_runstatus_compensation_task"), "0/30 * * * * ?", "rcRunStatusCompensationHandler"
                , ExecutorBlockStrategyEnum.DISCARD_LATER, ""));

        //清除错误任务
        xxlJobService.removeJob(list);

        for (XxlJobVo vo : list) {
            xxlJobService.addJob(vo);
        }
        log.info("初始化 XxlJob自动配置任务 结束........");


    }
    
    @Override
    public String getName() {
        return LocaleMessageUtil.getMessage("key_2f149612faff4f088ef040845e8187d3");
    }
}
