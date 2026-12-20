package com.persagy.apccontrol.basic.controller.infocodesetextend;

import com.persagy.apccontrol.basic.constant.ExternalServerConstant;
import com.persagy.apccontrol.basic.constant.VersionConstant;
import com.persagy.apccontrol.basic.model.entity.InfoCodeSetExtend;
import com.persagy.apccontrol.basic.model.enumtype.ManualAutoSetEnum;
import com.persagy.apccontrol.basic.service.InfoCodeSetExtendService;
import com.persagy.framework.common.entity.R;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.constraints.NotNull;
import java.util.List;

/**
 * 对象信息点设置扩展（info_code_set_extend）查询接口
 *
 * <p>控制服务原先直接查本服务维护的 {@code info_code_set_extend} 表，现改为接口调用。
 * 查询维度：按 {@code infoCode} + 手自动状态（{@code extend.manualAutoSet}）过滤。</p>
 *
 * @author JiYinchuan
 * @since 7.261102.0
 */
@Tag(name = "对象信息点设置扩展")
@RestController
@RequestMapping("/infoCodeSetExtend")
@Validated
public class InfoCodeSetExtendController {

    @Autowired
    private InfoCodeSetExtendService infoCodeSetExtendService;

    /**
     * 按 infoCode + 手自动状态查询扩展设置
     *
     * <p>对应控制服务原有的 {@code listByInfoCodeAndModel(infoCode, manualAutoSet)}，
     * 过滤条件落在 {@code extend.manualAutoSet} JSON 字段上。</p>
     *
     * @param param 查询参数
     * @return 扩展设置列表
     * @since 7.261102.0
     */
    @Operation(summary = "按infoCode+手自动状态查询扩展设置", tags = {
            VersionConstant.V7_261102_0,
            ExternalServerConstant.DTP_MEOS_SERVER})
    @PostMapping("/listByInfoCodeAndModel")
    public R<List<InfoCodeSetExtend>> listByInfoCodeAndModel(
            @RequestBody @Validated ListByInfoCodeAndModelParam param) {
        return R.success(infoCodeSetExtendService.listByInfoCodeAndModel(
                param.getInfoCode(), param.getManualAutoSet()));
    }

    /**
     * 按 infoCode + 手自动状态查询的参数
     *
     * @since 7.261102.0
     */
    @Data
    @Schema(title = "按infoCode+手自动状态查询参数")
    public static class ListByInfoCodeAndModelParam {

        @Schema(description = "信息点编码")
        private String infoCode;

        @NotNull(message = "{key_a5cd9536031f4f4e8c090154f86ef607}")
        @Schema(description = "手自动状态")
        private ManualAutoSetEnum manualAutoSet;
    }
}
