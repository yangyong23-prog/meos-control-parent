package com.persagy.apccontrol.controller;

import com.persagy.apccontrol.basic.constant.VersionConstant;
import com.persagy.apccontrol.handle.ResetLocalRedisCacheHandler;
import com.persagy.framework.common.entity.R;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * 转发meoi-ai-server服务接口
 *
 * @author zhangqiankun
 * @version 1.0.0
 * @company persagy
 * @date 2024/2/20 16:40
 */
@Slf4j
@RestController
@Tag(name = "meoi-aim-server")
@RequestMapping(value = "/meoi-aim-server")
public class MeoiAimServerController {

    @Autowired
    private ResetLocalRedisCacheHandler resetLocalRedisCacheHandler;

    @Operation(summary = "刷新本地缓存", tags = {VersionConstant.V5_7_0})
    @GetMapping("/flushConfig")
    public R<Boolean> flushConfig() throws Exception {
        this.resetLocalRedisCacheHandler.resetLocalRedisCache(true);
        return R.success(true);
    }

}
