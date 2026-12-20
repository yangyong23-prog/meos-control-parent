package com.persagy.apccontrol.basic.outside.feign.client;

import com.alibaba.fastjson.JSONObject;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;

/**
 * @Description: 后评估报告
 * @Author: laixingqi
 * @Date: 2023/10/12 14:19
 * @param:
 * @return:
 **/
// 键名跟公共配置对齐：x-common-edge.yml 里配的是 external-url.energy.energy-ddp.service
@FeignClient(name = "energy-ddp-server", url = "${external-url.energy.energy-ddp.service:}")
public interface EnergyDdpServerClient {

    @PostMapping("/meetingReportConfig/queryEfficiencyResultByProjectId")
    String queryByProjectId(@RequestHeader String groupCode, @RequestBody JSONObject projectId);

}
