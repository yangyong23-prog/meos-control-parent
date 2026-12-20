package com.persagy.apccontrol.basic.abstracts;

import com.persagy.apccontrol.basic.executor.log.LogComponent;
import com.persagy.apccontrol.basic.model.dto.EnergyDataQueryParam;
import com.persagy.apccontrol.basic.outside.dto.DmpResult;
import com.persagy.apccontrol.basic.outside.dto.EnergyDataResponse;
import com.persagy.apccontrol.basic.outside.dto.QueryIPDataInPeriodDTO;
import com.persagy.apccontrol.basic.outside.feign.model.response.CustomerResponse;

import java.util.List;

public abstract class AbstractDtpPersistServer implements LogComponent {

    public abstract List<EnergyDataResponse> listIpDataInPeriod(EnergyDataQueryParam param);

    public abstract CustomerResponse<List<EnergyDataResponse>> listIpDataInPeriod(String groupCode, String projectId, EnergyDataQueryParam param);

    public abstract DmpResult<List<EnergyDataResponse>> queryIPDataOnMoment(String groupCode, String projectId, String appId, String userId, QueryIPDataInPeriodDTO criteria);

}
