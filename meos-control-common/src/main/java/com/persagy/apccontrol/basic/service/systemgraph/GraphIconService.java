package com.persagy.apccontrol.basic.service.systemgraph;

import com.persagy.apccontrol.basic.model.dto.systemgraph.GraphIconUpdateDto;
import com.persagy.apccontrol.basic.model.entity.systemgraph.GraphIcon;
import com.baomidou.mybatisplus.spring.service.IService;
import com.persagy.apccontrol.basic.model.vo.systemgraph.GraphIconVo;

import java.util.List;
import java.util.Map;

/**
* @author persagy
* @description 针对表【graph_icon(图标库)】的数据库操作Service
* @createDate 2024-07-15 15:33:07
*/
public interface GraphIconService extends IService<GraphIcon> {

    List<GraphIconVo> queryAllGraphIcon();

    Map<String, List<GraphIconVo>> getGraphIconMap();

    void updateLegend(GraphIconUpdateDto graphIconUpdateDto);

    List<GraphIcon> getLegendByLegendId(String legendId);
}
