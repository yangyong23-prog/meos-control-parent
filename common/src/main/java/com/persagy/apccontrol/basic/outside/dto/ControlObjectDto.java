package com.persagy.apccontrol.basic.outside.dto;

import com.persagy.apccontrol.basic.utils.JSONArray;
import lombok.Data;

@Data
public class ControlObjectDto {

    private String objectId;

    private String classCode;

    private String systemId;

    private JSONArray points;
}
