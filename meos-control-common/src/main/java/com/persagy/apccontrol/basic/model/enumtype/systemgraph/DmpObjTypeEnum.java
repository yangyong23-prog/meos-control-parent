package com.persagy.apccontrol.basic.model.enumtype.systemgraph;

import com.alibaba.fastjson.annotation.JSONCreator;
import com.alibaba.fastjson.annotation.JSONField;
import com.baomidou.mybatisplus.annotation.EnumValue;
import com.persagy.apccontrol.basic.utils.i18n.LocaleMessageUtil;
import lombok.Getter;

public enum DmpObjTypeEnum {
    @JSONField(name = "project")
    PROJECT("project", "key_c8ff811cb5234f69b587f5dd1fa73141"),
    @JSONField(name = "building")
    BUILDING("building", "key_e977b930027f4fcfbf29bdf9ed47663f"),
    @JSONField(name = "floor")
    FLOOR("floor", "key_860f403627e4419496e3711477912a39"),
    @JSONField(name = "space")
    SPACE("space", "key_93930e54e51b4dbda89417183881b172"),
    @JSONField(name = "equipment")
    EQUIPMENT("equipment", "key_b057517385f34aca901cb69c4f64433d"),
    @JSONField(name = "shaft")
    SHAFT("shaft", "key_f4acdd3c2ec34905a6f8e61554a0553c"),
    /**
     * @deprecated
     */
    @JSONField(name = "component")
    COMPONENT("component", "key_b8d9aff4c22a4240bc711b1efa8bd66f"),
    @JSONField(name = "major")
    MAJOR("major", "key_6e80daf33a6244babfc254251d0d81d2"),
    @JSONField(name = "virtual")
    VIRTUAL("virtual", "key_fb2a1a271fca48319db5cd934fc4f46e"),
    @JSONField(name = "tool")
    TOOL("tool", "key_2000d842b09949d7a60cefa38ec8ae2c"),
    @JSONField(name = "material")
    MATERIAL("material", "key_4170acf519f84f0f85c796696adbb929"),
    @JSONField(name = "system")
    SYSTEM("system", "key_1beac127519a46aa8fdb59317ec4a9a3"),
    @JSONField(name = "shaftclass")
    SHAFT_CLASS("shaftclass", "key_d50790e64be14f93abf94ad1361ace86") {
    },
    /**
     * @deprecated
     */
    @JSONField(name = "componentclass")
    COMPONENT_CLASS("componentclass", "key_84ae1e3f142345e89c365db82df3462d") {
    },
    @JSONField(name = "virtualclass")
    VIRTUAL_CLASS("virtualclass", "key_cf5d111a9d904863afbe54f79010d838") {
    },
    @JSONField(name = "toolclass")
    TOOL_CLASS("toolclass", "key_a7eccdf12864426a93c924122a1f6990") {
    },
    @JSONField(name = "materialclass")
    MATERIAL_CLASS("materialclass", "key_a605ac4a8d2b4cd99ddf18ec177a156e") {
    },
    @JSONField(name = "funcid")
    FUNCID("funcid", "key_2a72c39ef8064500ab88831d62456481") {
    },
    @JSONField(name = "businessTag")
    BUSINESS_TAG("businessTag", "key_360ca682a70744c9a9fe621b28a49dcd"),
    @JSONField(name = "pipe")
    PIPE("pipe", "key_3c600b69d0704b3db0cffa57de6f4a86"),
    @JSONField(name = "undefined")
    UNDEFINED("undefined", "key_167363685e864e949bc8cee45b5b61c3") {
        public DmpObjTypeEnum getClassEnum() {
            return UNDEFINED;
        }

    };

    @Getter
    @EnumValue
    private final String value;
    private final String desc;


    DmpObjTypeEnum(String value, String desc) {
        this.value = value;
        this.desc = desc;
    }

    public String getDesc() {
        return LocaleMessageUtil.getMessage(this.desc);
    }

    @JSONCreator
    public static DmpObjTypeEnum getEnum(String value) {
        DmpObjTypeEnum[] var1 = values();

        for (DmpObjTypeEnum item : var1) {
            if (item.getValue().equals(value)) {
                return item;
            }
        }

        return UNDEFINED;
    }
}
