package com.persagy.apccontrol.basic.model.dto.systemgraph.factory;

import cn.hutool.core.bean.BeanUtil;
import com.persagy.apccontrol.basic.model.entity.systemgraph.GraphLegend;
import com.persagy.apccontrol.basic.model.vo.systemgraph.GraphLegendVo;
import com.persagy.apccontrol.basic.model.vo.systemgraph.LegendAnchorVo;
import com.persagy.apccontrol.basic.model.vo.systemgraph.LegendTextVo;
import org.apache.commons.lang3.StringUtils;

/**
 *
 * @author houyuanzhi
 * @date 2023/8/11 18:36
 */
public class GraphLegendFactory {

    public static GraphLegendVo toVo(GraphLegend po){
        GraphLegendVo result = new GraphLegendVo();
        BeanUtil.copyProperties(po,result);
        result.setAnchors(BeanUtil.copyToList(po.getAnchors(), LegendAnchorVo.class));
        result.setTexts(BeanUtil.copyToList(po.getTexts(), LegendTextVo.class));
        if (StringUtils.isNotBlank(po.getPicUrl())){
            result.setFileUrl(po.getPicUrl());
        }
        return result;
    }

}
