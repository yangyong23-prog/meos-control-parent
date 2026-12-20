package com.persagy.apccontrol.basic.service.systemgraph.impl;
import com.persagy.apccontrol.basic.utils.i18n.LocaleMessageUtil;

import cn.hutool.core.bean.BeanUtil;
import com.persagy.apccontrol.basic.config.dao.BaseServiceImpl;
import com.persagy.apccontrol.basic.mapper.GraphLegendMapper;
import com.persagy.apccontrol.basic.model.dto.DmpQueryStringsDto;
import com.persagy.apccontrol.basic.model.dto.systemgraph.GraphIconUpdateDto;
import com.persagy.apccontrol.basic.model.dto.systemgraph.GraphLegendUpdateDto;
import com.persagy.apccontrol.basic.model.dto.systemgraph.LegendAnchor;
import com.persagy.apccontrol.basic.model.dto.systemgraph.adm.GraphTypeTreeDto;
import com.persagy.apccontrol.basic.model.dto.systemgraph.factory.GraphIconFactory;
import com.persagy.apccontrol.basic.model.dto.systemgraph.factory.GraphLegendFactory;
import com.persagy.apccontrol.basic.model.entity.systemgraph.GraphIcon;
import com.persagy.apccontrol.basic.model.entity.systemgraph.GraphLegend;
import com.persagy.apccontrol.basic.model.enumtype.systemgraph.LegendSourceStatus;
import com.persagy.apccontrol.basic.model.vo.systemgraph.GraphIconVo;
import com.persagy.apccontrol.basic.model.vo.systemgraph.GraphLegendVo;
import com.persagy.apccontrol.basic.model.vo.systemgraph.GraphTypeTreeVo;
import com.persagy.apccontrol.basic.outside.feign.client.DmpFileServiceClient;
import com.persagy.apccontrol.basic.outside.feign.client.DtpRelationalGraphClient;
import com.persagy.apccontrol.basic.outside.feign.model.param.dmpfile.DmpFileBodyDto;
import com.persagy.apccontrol.basic.outside.feign.model.param.dmpfile.DtpFileSimpleInfoDto;
import com.persagy.apccontrol.basic.outside.feign.model.response.CustomerResponse;
import com.persagy.apccontrol.basic.service.systemgraph.GraphIconService;
import com.persagy.apccontrol.basic.service.systemgraph.GraphLegendService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;


/**
 * @author persagy
 * @description 针对表【graph_legend】的数据库操作Service实现
 * @createDate 2024-07-15 15:33:14
 */
@Service
@Slf4j
@RequiredArgsConstructor(onConstructor_ = @Autowired)
public class GraphLegendServiceImpl extends BaseServiceImpl<GraphLegendMapper, GraphLegend>
        implements GraphLegendService {

    private final DtpRelationalGraphClient admRelGraphClient;
    private final DmpFileServiceClient dmpFileServiceClient;
    private final GraphIconService graphIconService;

    /**
     * 查询本地数据库中所有图例id
     *
     * @return
     */
    @Override
    public List<GraphLegendVo> queryAllGraphLegend() {
        List<GraphLegend> graphLegendPos = this.list();
        return graphLegendPos.stream().map(GraphLegendFactory::toVo).collect(Collectors.toList());
    }

    /**
     * 获取图形图例图 key->graphLegend
     *
     * @return {@link Map }<{@link String }, {@link GraphLegend }>
     */
    @Override
    public Map<String, GraphLegendVo> getGraphLegendMap() {
        List<GraphLegendVo> graphLegends = queryAllGraphLegend();
        return graphLegends.stream()
                .collect(Collectors.toMap(GraphLegendVo::getLegendId, it -> it, (v1, v2) -> v1));
    }

    @Override
    public List<GraphLegendVo> queryLegendList(String classCode) {
        if (StringUtils.isEmpty(classCode)) {
            return new LinkedList<>();
        }
        List<GraphLegend> graphLegendPos = this.lambdaQuery()
                .eq(GraphLegend::getClassCode, classCode)
                .list();
        List<GraphLegendVo> legendVos = graphLegendPos
                .stream()
                .map(GraphLegendFactory::toVo)
                .collect(Collectors.toList());
        legendVos.forEach(vo -> {
            List<GraphIcon> iconList = graphIconService.getLegendByLegendId(vo.getLegendId());
            if (CollectionUtils.isEmpty(iconList)) {
                GraphIcon graphIcon = new GraphIcon();
                graphIcon.setLegendName(LocaleMessageUtil.getMessage("key_1f44623b840d44b199b70a6239a60063"));
                graphIcon.setLegendId(vo.getLegendId());
                graphIcon.setFileUrl(vo.getFileUrl());
                graphIcon.setLegendCode(vo.getLegendCode());
                iconList.add(graphIcon);
            }
            List<GraphIconVo> graphIconVolist = iconList.stream().map(GraphIconFactory::toVo).collect(Collectors.toList());
            vo.setIconVoList(graphIconVolist);
        });
        return legendVos;
    }

    @Override
    public void updateLegend(String legendId, GraphLegendUpdateDto graphLegendUpdateDto) {
        GraphLegend graphLegendPo = this.lambdaQuery()
                .eq(GraphLegend::getLegendId, legendId)
                .one();
        if (graphLegendPo == null) {
            return;
        }

        if (StringUtils.isNotEmpty(graphLegendUpdateDto.getFileUrl())) {
            graphLegendPo.setFileUrl(graphLegendUpdateDto.getFileUrl());
            graphLegendPo.setPicUrl(queryPicUrl(graphLegendUpdateDto.getFileUrl()));
        }
        if (CollectionUtils.isNotEmpty(graphLegendUpdateDto.getAnchors())) {
            graphLegendPo.setAnchors(BeanUtil.copyToList(graphLegendUpdateDto.getAnchors(), LegendAnchor.class));
        }

        graphLegendPo.setStatus(LegendSourceStatus.DEFAULT);
        this.updateByIdIgnore(graphLegendPo);

        List<GraphIconVo> iconVoList = graphLegendUpdateDto.getIconVoList();
        if (CollectionUtils.isNotEmpty(iconVoList) && iconVoList.size() > 1) {
            for (GraphIconVo graphIconVo : iconVoList) {
                GraphIconUpdateDto dto = new GraphIconUpdateDto();
                dto.setFileUrl(graphIconVo.getFileUrl());
                dto.setPicUrl(queryPicUrl(graphIconVo.getFileUrl()));
                dto.setLegendName(graphIconVo.getLegendName());
                dto.setClassCode(graphIconVo.getClassCode());
                dto.setLegendId(graphIconVo.getLegendId());
                graphIconService.updateLegend(dto);
            }
        }
    }

    private String queryPicUrl(String fileUrl) {
        if (fileUrl.contains("http")) {
            return fileUrl;
        }
        CustomerResponse<List<DtpFileSimpleInfoDto>> response = dmpFileServiceClient.querySimpleFiles(new DmpQueryStringsDto(), new DmpFileBodyDto().setFileIds(fileUrl));
        List<DtpFileSimpleInfoDto> dtos = CustomerResponse.handleResult(response);
        if (CollectionUtils.isNotEmpty(dtos)) {
            return dtos.get(0).getPersisFileDownloadUrl();
        }
        return null;
    }

    @Override
    public List<GraphTypeTreeVo> typeTree() {
        List<GraphTypeTreeDto> graphTypeTreeDtos = CustomerResponse.handleResult(admRelGraphClient.graphCommonTree());

        //查询所有需要修改的对象类
        List<String> updateClassCodes = this.lambdaQuery()
                .isNull(GraphLegend::getFileUrl)
                .or()
                .in(GraphLegend::getStatus, Arrays.asList(LegendSourceStatus.UPDATED, LegendSourceStatus.DELETED))
                .list().stream().map(GraphLegend::getClassCode).distinct().collect(Collectors.toList());

        List<GraphTypeTreeVo> results = new LinkedList<>();
        graphTypeTreeDtos.forEach(dto -> {
            results.add(traversalTypeTree(dto, updateClassCodes));
        });

        return results;

    }

    public GraphTypeTreeVo traversalTypeTree(GraphTypeTreeDto graphTypeTreeDto, List<String> updateClassCodes) {
        GraphTypeTreeVo vo = BeanUtil.copyProperties(graphTypeTreeDto, GraphTypeTreeVo.class);
        if (updateClassCodes.contains(vo.getClassCode())) {
            vo.setUpdateMark(true);
        }

        if (CollectionUtils.isNotEmpty(graphTypeTreeDto.getChildren())) {
            List<GraphTypeTreeVo> children = new LinkedList<>();
            graphTypeTreeDto.getChildren().forEach(child -> {
                children.add(traversalTypeTree(child, updateClassCodes));
            });
            vo.setChildren(null);
            vo.setChildrenVo(children);
        }

        return vo;
    }

}




