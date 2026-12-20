package com.persagy.apccontrol.outside.feign;

import com.alibaba.fastjson.JSONObject;
import com.persagy.apccontrol.basic.outside.feign.model.response.CustomerResponse;
import com.persagy.apccontrol.outside.model.param.HistoryStorageParam;
import com.persagy.apccontrol.outside.model.response.HistoryStorageResponse;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

/**
 * ai-au 算法服务客户端。
 *
 * <p>原先按 name 拆成两个客户端（ai-au-server-edge / chiller-plant），但两者 url 配的是同一个键
 * {@code inner-url.bdtp.ai-au.service}，拆开只是多一份声明，故合并为一个。</p>
 *
 * @author zhangqiankun
 * @version 1.0.0
 * @company persagy
 * @date 2023/9/21 11:00
 */
@RefreshScope
@FeignClient(name = "ai-au-server-edge", url = "${inner-url.bdtp.ai-au.service:}")
public interface AlgorithmFeignClient {

    /**
     * 获取历史蓄冷蓄热标签
     *
     * @param param param
     * @return {@code CustomerResponse }<{@code List }<{@code HistoryStorageResponse }>>
     */
    @PostMapping("/tag/getHistoryStorage")
    CustomerResponse<List<HistoryStorageResponse>> getHistoryStorage(@RequestBody HistoryStorageParam param);

    /**
     * 检查ai策略是否靠谱
     *
     * @param param 策略查询参数
     * @return 是否支持 AI 策略
     */
    @PostMapping(value = {"/ai-au-server-edge/model_eval_result"})
    CustomerResponse<Boolean> modelEvalResult(@RequestBody JSONObject param);

}