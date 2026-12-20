package com.persagy.apccontrol.basic.controller;

import com.persagy.apccontrol.basic.config.cache.provider.redis.RedisCacheTemplate;
import com.persagy.apccontrol.basic.config.properties.ProjectProperties;
import com.persagy.apccontrol.basic.constant.VersionConstant;
import com.persagy.apccontrol.basic.model.param.DebugBeanParam;
import com.persagy.framework.common.entity.R;
import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.*;

/**
 * 调试控制器
 *
 * @author JiYinchuan
 * @since v5.7.0
 */
@RestController
@RequestMapping("/debug")
@RequiredArgsConstructor(onConstructor_ = @Autowired)
@SuppressWarnings({"SpringJavaInjectionPointsAutowiringInspection", "rawtypes"})
public class DebugController {

    private final ProjectProperties projectProperties;
    private final RedisCacheTemplate redisCacheTemplate;

    @PostMapping("/beanDebug")
    public R<Object> beanDebug(@RequestBody DebugBeanParam param) {
        return R.success(param.process());
    }

    @PostMapping("/properties")
    public ProjectProperties properties() {
        return projectProperties;
    }

    @PostMapping("/delRwdCache")
    public void delRwdCache() {
        redisCacheTemplate.dataUpdatingDelCache();
    }

}
