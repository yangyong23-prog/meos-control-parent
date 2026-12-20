package com.persagy.apccontrol.basic.outside.feign.client;

import com.persagy.apccontrol.basic.outside.dto.DmpResult;
import com.persagy.apccontrol.basic.outside.feign.model.param.ElectricityData.CarbonCategoryDataParam;
import com.persagy.apccontrol.basic.outside.feign.model.response.ElectricityData.CarbonCategoryDataResponse;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;


/**
 * 查询电力数据
 */
// 键名跟公共配置对齐：x-common-edge.yml 里配的是 external-url.bdtp.electricity.service
@FeignClient(name = "dtp-electricity-server", url = "${external-url.bdtp.electricity.service:}")
@RefreshScope
@Validated
public interface DtpElectricityDataClient {

    /**
     * 查询碳因子数据
     * @param param
     * @return
     */
    @PostMapping({"/carbon/queryCategoryData"})
    DmpResult<CarbonCategoryDataResponse> queryCarbonCategoryData(@RequestBody CarbonCategoryDataParam param);
}
