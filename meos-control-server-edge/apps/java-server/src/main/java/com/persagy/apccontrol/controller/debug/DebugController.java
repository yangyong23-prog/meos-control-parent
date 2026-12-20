package com.persagy.apccontrol.controller.debug;

import com.persagy.apccontrol.task.lighting.LightingFeedbackAdjustTask;
import com.persagy.framework.common.entity.R;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Objects;

/**
 * 照明调试控制器
 *
 * @author JiYinchuan
 * @since 7.250602.0
 */
@RestController("edgeComputeDebugController")
@RequestMapping(value = "/debugg")
@RequiredArgsConstructor(onConstructor_ = @Autowired)
public class DebugController {

    private final ObjectProvider<LightingFeedbackAdjustTask> lightingFeedbackAdjustTask;

    @PostMapping("/lightingFeedbackAdjustTask")
    public R<Object> lightingFeedbackAdjustTask() {
        if (Objects.nonNull(lightingFeedbackAdjustTask.getIfAvailable())) {
            lightingFeedbackAdjustTask.getIfAvailable().execute();
        }
        return R.success(true);
    }

}
