package com.persagy.apccontrol.model.vo.client;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.List;

/**
 * @ClassName 薛涛
 * @Author Jiangnan Cui
 * @Date 2024/7/22 15:41
 * @Version 1.0
 */
@Data
public class EquipmentInfoCodes {


    private String id;

    // 字段名不动：Jackson 3 直接用字段名做 JSON 属性名，这里用 @JsonProperty 把键名固定回升级前的 localId
    // 字段级 @JsonProperty 会让输出同时带 LocalId（字段名）与 localId 两个键，前端按 localId 读
    // @JsonAlias 只管读：兼容升级后已按 LocalId 写入的数据
    @JsonProperty("localId")
    @JsonAlias("LocalId")
    private String LocalId;

    private String localName;

    private String classCode;
    private String objType;


    private String spaceLocalId;

    private String spaceId;

    private String spaceLocalName;

    private Integer floorSequenceID;

    private String floorLocalName;

    private String floorLocalId;

    private String floorId;

    private String buildingId;

    private String buildingName;

    private String buildingLocalName;

    private List<InfoCodeDataVO>  infoCodes;


}
