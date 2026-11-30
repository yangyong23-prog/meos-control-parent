package com.persagy.apccontrol.basic.model.enumtype;

import com.baomidou.mybatisplus.annotation.EnumValue;
import com.baomidou.mybatisplus.annotation.IEnum;
import com.fasterxml.jackson.annotation.JsonCreator;
import tools.jackson.core.JacksonException;
import tools.jackson.core.JsonGenerator;
import tools.jackson.core.JsonParser;
import tools.jackson.databind.DeserializationContext;
import tools.jackson.databind.SerializationContext;
import tools.jackson.databind.deser.std.StdDeserializer;
import tools.jackson.databind.ser.std.StdSerializer;
import com.persagy.apccontrol.basic.utils.i18n.LocaleMessageUtil;
import com.persagy.validate.utility.enumeration.base.BaseEnum;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.HashMap;
import java.util.Map;

/**
 * 手自动状态，0-人工，1-自动
 * @author yuecaipu
 * @date 2024/8/13 9:47
 * @since v5.240801
 */
@Getter
@AllArgsConstructor
@NoArgsConstructor
public enum ManualAutoSetEnum implements BaseEnum<Integer>, IEnum<Integer> {

    /**
     * 手自动状态，0-人工，1-自动
     */
    AUTO(1, "key_e31ea221b6e74c5898d5ed6208968a54"),
    MANUAL(0, "key_c0293c3c5576420c9989dd329fd8ce09");


    @EnumValue
    private Integer code;

    private String desc;

    ManualAutoSetEnum(int value,String desc) {
        this.code = value;
        this.desc = desc;
    }

    @Override
    public Integer getValue() {
        return this.code;
    }

    @Override
    public Integer value() {
        return this.code;
    }

    @Override
    public String getReasonPhrase() {
        return LocaleMessageUtil.getMessage(this.desc);
    }

    public String getDesc() {
        return LocaleMessageUtil.getMessage(this.desc);
    }

    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static ManualAutoSetEnum resolve(Integer value) {
        if (value == null) {
            return null;
        }
        return BaseEnum.analyze(value, ManualAutoSetEnum.class);
    }

    public static Map<String, String> getRunningLogTypeMap() {
        ManualAutoSetEnum[] values = ManualAutoSetEnum.values();
        Map<String, String> resultMap = new HashMap<>();
        for (ManualAutoSetEnum runningLogTypeEnum : values) {
            resultMap.put(runningLogTypeEnum.getCode() + "", runningLogTypeEnum.getDesc());
        }
        return  resultMap;
    }

    /**
     * 序列化为 code（Jackson 3，替代原 fastjson ObjectSerializer）
     */
    public static class ManualAutoSetSerializer extends StdSerializer<ManualAutoSetEnum> {

        public ManualAutoSetSerializer() {
            super(ManualAutoSetEnum.class);
        }

        @Override
        public void serialize(ManualAutoSetEnum value, JsonGenerator gen, SerializationContext ctxt)
                throws JacksonException {
            gen.writeNumber(value.getCode());
        }
    }

    /**
     * 按 code 反序列化，匹配不到返回 null（Jackson 3，替代原 fastjson ObjectDeserializer）
     */
    public static class ManualAutoSetDeserializer extends StdDeserializer<ManualAutoSetEnum> {

        public ManualAutoSetDeserializer() {
            super(ManualAutoSetEnum.class);
        }

        @Override
        public ManualAutoSetEnum deserialize(JsonParser p, DeserializationContext ctxt) throws JacksonException {
            Integer value = p.getValueAsInt();
            for (ManualAutoSetEnum manualAutoSetEnum : ManualAutoSetEnum.values()) {
                if (manualAutoSetEnum.getCode().equals(value)) {
                    return manualAutoSetEnum;
                }
            }
            return null;
        }
    }
}
