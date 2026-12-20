package com.persagy.apccontrol.outside.feign;

import com.persagy.apccontrol.basic.model.base.InterfaceUrlConst;
import com.persagy.apccontrol.basic.model.dto.demand.airconditioning.ValueSelectionTrendTableDto;
import com.persagy.apccontrol.basic.model.vo.CommonServerForwardVO;
import com.persagy.apccontrol.basic.outside.dto.riskevent.TaskInfoDTO;
import com.persagy.apccontrol.basic.service.demand.airconditioning.param.ValueSelectElecQueryParam;
import com.persagy.framework.common.entity.R;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;

import java.util.List;
import java.util.Map;

/**
 * 云端群控系统
 *
 * @author yuyao
 */
// 公共配置 x-common-edge.yml 的键是 external-url.meos.meos-control.service（原先读的 meoi 已改成 meos）
@FeignClient(name = "meos-control-server", url = "${external-url.meos.meos-control.service:}")
public interface RcSaasClient {

    @PostMapping(value = InterfaceUrlConst.DTP_RWD_SERVER_COMMON)
    String dtpRwdServerCommon(@RequestHeader(name = "groupCode") String groupCode, @RequestBody CommonServerForwardVO forwardVO);

    /**
     * 价值选择方案对应的电价
     *
     * @param groupCode
     * @param param
     * @return
     */
    @PostMapping(value = "/valueSelection/listElectricityData")
    R<ValueSelectionTrendTableDto> listElectricityData(@RequestHeader(name = "groupCode") String groupCode, @RequestBody ValueSelectElecQueryParam param);

    /**
     * 价值选择方案对应的电价
     *
     * @param groupCode
     * @param param
     * @return
     */
    @PostMapping(value = "/valueSelection/listCarbonData")
    R<ValueSelectionTrendTableDto> listCarbonData(@RequestHeader(name = "groupCode") String groupCode, @RequestBody ValueSelectElecQueryParam param);

    /**
     * 巡检信息
     *
     * @param objectIdList 对象id
     * @return 对象id->巡检信息
     */
    @PostMapping(value = InterfaceUrlConst.TASK_INFO_MAP)
    R<Map<String, TaskInfoDTO>> mapTaskInfo(@RequestHeader(name = "projectId") String groupCode, @RequestBody List<String> objectIdList);
    
}
