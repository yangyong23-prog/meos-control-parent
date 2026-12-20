package com.persagy.apccontrol.basic.service.shellconfig;

import com.persagy.apccontrol.basic.controller.shellconfig.param.*;
import com.persagy.apccontrol.basic.model.base.BasicsConfigTypeEnum;
import com.persagy.apccontrol.basic.model.entity.RcBasicsConfig;
import com.persagy.apccontrol.basic.model.entity.ShellConfigItem;
import com.persagy.apccontrol.basic.model.vo.WeatherStationVO;

import java.util.List;
import java.util.Map;
import java.util.Set;

public interface ShellConfigService {

    /**
     * 改变项目的算法开关
     *
     * @param groupCode
     * @param projectId
     * @return
     */
    boolean changeAlgorithmConfig(String groupCode, String projectId, Boolean status);

    /**
     * 时序大模型策略开关
     *
     * @param param
     * @return
     */
    boolean changeLtsmConfig(LtsmConfigParam param);

    /**
     * 获取算法开关
     *
     * @param groupCode
     * @param projectId
     * @return
     */
    boolean getAlgorithmConfig(String groupCode, String projectId);

    List<LtsmConfigParam> listLtsmConfig();

    List<ShellConfigVO> query(String groupCode, QueryShellConfigParam param);

    Boolean save(String groupCode, SaveShellConfigParam param);

    ShellConfigItem queryByInfoCode(String groupCode, QueryShellConfigByInfoCodeParam param);

    List<ShellConfigItem> batchQueryConfigByObjectId(String groupCode, BatchQueryShellConfigParam param);

    EfficiencyVO queryEfficiency(BasicsAnalysisParam param);
    
    void mpcAgentCfg(List<MpcAgentCfgParam> param);
    
    List<MpcAgentCfgParam> queryMpcAgentCfg();

    /**
     * 查询项目中的气象监测站列表
     * <p>
     * 返回WESEMS设备列表，按设备名称汉字升序排序
     * </p>
     *
     * @return 气象站列表，包含设备ID和名称
     * @since 7.260501.0
     */
    List<WeatherStationVO> queryWeatherStations();

    /**
     * 按对象 + 分组获取 MPC 智能体配置（供控制服务接口化调用）
     *
     * <p>逻辑与控制服务原有本地实现一致：先批量取壳配置，按 {@code mpc_app_mode}
     * 区分"响应式 AI"/"全时 AI"，再按对应阶段抽取启用 AI 计算策略的集合。</p>
     *
     * @param groupCode 集团编码（框架注入）
     * @param projectId 项目ID
     * @param objectId  对象ID
     * @param group     壳配置分组
     * @return key 为壳配置 code，value 为对应启用的集合；模式为 no 时返回空 Map
     * @since 7.261102.0
     */
    Map<String, Set<String>> getMPCAgentConfig(
            String groupCode, String projectId, String objectId, String group);

    /**
     * 按类型查询基础配置（供控制服务接口化调用）
     *
     * @param projectId 项目ID
     * @param type      配置类型（对应 {@code rc_basics_config.type}）
     * @param systemId  系统ID，可为空（空则按项目维度查）
     * @return 配置列表
     * @since 7.261102.0
     */
    List<RcBasicsConfig> listRcBasicsConfig(
            String projectId,
            BasicsConfigTypeEnum type,
            String systemId);

}
