package com.persagy.apccontrol.basic.handler;

import com.baomidou.mybatisplus.extension.handlers.Jackson3TypeHandler;
import tools.jackson.core.type.TypeReference;
import com.persagy.apccontrol.basic.outside.feign.model.param.SyncHistoryStorageParam;

import java.util.ArrayList;
import java.util.List;

public class RecordContentHandler extends Jackson3TypeHandler {

    public RecordContentHandler(Class<?> type) {
        super(type);
    }


    @Override
    public List<SyncHistoryStorageParam.RecordContent> parse(String json) {
        List<SyncHistoryStorageParam.RecordContent> jsons = new ArrayList<>();
        try {
            jsons = getObjectMapper().readValue(json, new TypeReference<List<SyncHistoryStorageParam.RecordContent>>(){});
        } catch (Exception ignored) {
        }
        return jsons;
    }
}
