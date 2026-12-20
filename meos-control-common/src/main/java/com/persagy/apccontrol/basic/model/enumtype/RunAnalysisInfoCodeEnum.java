package com.persagy.apccontrol.basic.model.enumtype;

import com.baomidou.mybatisplus.annotation.EnumValue;
import com.baomidou.mybatisplus.annotation.IEnum;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.persagy.apccontrol.basic.utils.i18n.LocaleMessageUtil;
import com.persagy.validate.utility.enumeration.base.BaseEnum;
import lombok.AllArgsConstructor;

/**
 * 运行分析信息点枚举
 */
@AllArgsConstructor
public enum RunAnalysisInfoCodeEnum implements BaseEnum<String>, IEnum<String> {

    SPACE_TDB("tdb", "key_7274b502eecc4af1ac679f90941dfcbe"),
    SPACE_CO2("cO2", "key_f4b2a3540e1543c9a24f9c15c564caaa"),
    ;
    @EnumValue
    private final String code;
    private final String desc;

    @Override
    public String getValue() {
        return code;
    }

    @Override
    public String value() {
        return code;
    }

    @Override
    public String getReasonPhrase() {
        return LocaleMessageUtil.getMessage(desc);
    }

    public String getDesc() {
        return LocaleMessageUtil.getMessage(desc);
    }

    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static RunAnalysisInfoCodeEnum analyze(String value) {
        return BaseEnum.analyze(value, RunAnalysisInfoCodeEnum.class);
    }
}
