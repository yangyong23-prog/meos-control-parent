package com.persagy.apccontrol.basic.service.systemgraph.impl;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.spring.service.impl.ServiceImpl;
import com.persagy.apccontrol.basic.model.dto.systemgraph.GraphIconUpdateDto;
import com.persagy.apccontrol.basic.model.entity.systemgraph.GraphIcon;
import com.persagy.apccontrol.basic.model.enumtype.systemgraph.LegendSourceStatus;
import com.persagy.apccontrol.basic.model.vo.systemgraph.GraphIconVo;
import com.persagy.apccontrol.basic.service.systemgraph.GraphIconService;
import com.persagy.apccontrol.basic.mapper.GraphIconMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import static com.persagy.apccontrol.basic.model.dto.systemgraph.factory.GraphIconFactory.toVo;

/**
 * @author persagy
 * @description 针对表【graph_icon(图标库)】的数据库操作Service实现
 * @createDate 2024-07-15 15:33:07
 */
@Service
@Slf4j
@RequiredArgsConstructor(onConstructor_ = @Autowired)
public class GraphIconServiceImpl extends ServiceImpl<GraphIconMapper, GraphIcon>
        implements GraphIconService {


    /**
     * 查询本地数据库中所有图例id
     *
     * @return {@link List}<{@link GraphIcon}>
     */
    @Override
    public List<GraphIconVo> queryAllGraphIcon() {
        List<GraphIcon> graphIconPos = this.list();
        return graphIconPos
                .stream()
                .map(it -> toVo(it))
                .collect(Collectors.toList());
    }

    @Override
    public Map<String, List<GraphIconVo>> getGraphIconMap() {
        List<GraphIconVo> graphIcons = queryAllGraphIcon();
        return graphIcons.stream().collect(Collectors.groupingBy(GraphIconVo::getLegendId));
    }

    @Override
    public void updateLegend(GraphIconUpdateDto graphIconUpdateDto) {
        GraphIcon graphIconPo = this.lambdaQuery()
                .eq(GraphIcon::getClassCode, graphIconUpdateDto.getClassCode())
                .eq(GraphIcon::getLegendName, graphIconUpdateDto.getLegendName())
                .eq(GraphIcon::getLegendId, graphIconUpdateDto.getLegendId())
                .one();
        if (graphIconPo == null) {
            return;
        }

        if (graphIconUpdateDto.getFileUrl() != null) {
            graphIconPo.setFileUrl(graphIconUpdateDto.getFileUrl());
            graphIconPo.setPicUrl(graphIconUpdateDto.getPicUrl());
        }

        graphIconPo.setStatus(LegendSourceStatus.DEFAULT);
        this.updateById(graphIconPo);

    }


    @Override
    public List<GraphIcon> getLegendByLegendId(String legendId) {
        List<GraphIcon> graphIconPo = this.lambdaQuery()
                .eq(GraphIcon::getLegendId, legendId)
                .list();
        return BeanUtil.copyToList(graphIconPo, GraphIcon.class);
    }

}




