package com.persagy.apccontrol.controller.cfg;

import org.apache.fesod.sheet.EasyExcel;
import org.apache.fesod.sheet.enums.CellExtraTypeEnum;
import com.persagy.apccontrol.basic.utils.JSON;
import com.persagy.apccontrol.basic.controller.cfg.excel.InfoCodeConfigExcel;
import com.persagy.apccontrol.basic.controller.cfg.excel.InfoCodeConfigExcelListener;
import com.persagy.apccontrol.basic.model.enumtype.FunctionTypeEnum;
import com.persagy.apccontrol.basic.resource.RcInfoCodeCfgService;
import com.persagy.apccontrol.basic.resource.WebsocketConfigService;
import com.persagy.apccontrol.basic.utils.i18n.LocaleMessageUtil;
import com.persagy.apccontrol.common.handle.ResetLocalRedisCacheHandler;
import com.persagy.apccontrol.controller.cfg.excel.WebsocketConfigExcel;
import com.persagy.apccontrol.controller.cfg.excel.WebsocketConfigExcelListener;
import com.persagy.framework.common.entity.R;
import com.persagy.framework.common.enums.ResponseCode;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.util.ArrayList;
import java.util.List;

/**
 * excel导入
 *
 * @author zhangqiankun
 * @version 1.0.0
 * @company persagy
 * @date 2023/8/17 14:49
 */
@Slf4j
@RestController
@RequestMapping(value = "/running-excel")
@Tag(name = "EXCEL导入-内部接口")
@RequiredArgsConstructor(onConstructor_ = @Autowired)
public class ExportExcelEdgeController {

    private final WebsocketConfigService websocketConfigService;
    private final RcInfoCodeCfgService rcInfoCodeCfgService;
    private final ResetLocalRedisCacheHandler resetLocalRedisCacheHandler;

    @Operation(summary = "导入信息点配置数据")
    @PostMapping(value = "/uploadWebsocketConfig")
    public R<String> uploadWebsocketConfig(@RequestParam("file") MultipartFile file, @RequestParam("functionType") FunctionTypeEnum functionType) {
        try {
            WebsocketConfigExcelListener websocketConfigExcelListener = new WebsocketConfigExcelListener(websocketConfigService, functionType);
            EasyExcel.read(file.getInputStream(), WebsocketConfigExcel.class, websocketConfigExcelListener).extraRead(CellExtraTypeEnum.MERGE).doReadAll();
        } catch (Exception e) {
            log.error("导入项目信息点管理范围配置出现异常", e);
        }
        return R.success(LocaleMessageUtil.getMessage("key_2a35069ae93d42e7aa04fa4f10d9e0f4"));
    }

    @Operation(summary = "导入信息点配置数据")
    @PostMapping(value = "/uploadInfoCodeCfg")
    public R<String> uploadInfoCodeCfg(@RequestParam("file") List<MultipartFile> file) {
        if (CollectionUtils.isEmpty(file)) {
            return R.fail(ResponseCode.SERVICE_ERROR_C0400.getCode(), "file is null");
        }
        List<String> errorMessages = new ArrayList<>();
        file.forEach(multipartFile -> {
            try {
                InfoCodeConfigExcelListener infoCodeConfigExcelListener = new InfoCodeConfigExcelListener(rcInfoCodeCfgService);
                EasyExcel.read(multipartFile.getInputStream(), InfoCodeConfigExcel.class, infoCodeConfigExcelListener).extraRead(CellExtraTypeEnum.MERGE).doReadAll();
            } catch (Exception e) {
                log.error("导入项目信息点管理范围配置出现异常", e);
                String msg = "[" + multipartFile.getOriginalFilename() + "]" + LocaleMessageUtil.getMessage("key_a1e92efd2da847f598847f47df3f8625");
                errorMessages.add(msg);
            }
        });
        this.resetLocalRedisCacheHandler.resetLocalRedisCache(true);
        if (CollectionUtils.isNotEmpty(errorMessages)) {
            return R.success(JSON.toJSONString(errorMessages));
        }
        return R.success(LocaleMessageUtil.getMessage("key_2a35069ae93d42e7aa04fa4f10d9e0f4"));
    }

}
