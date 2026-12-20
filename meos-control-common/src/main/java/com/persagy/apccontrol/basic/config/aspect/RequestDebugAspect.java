package com.persagy.apccontrol.basic.config.aspect;

import com.google.common.collect.Lists;
import com.persagy.apccontrol.basic.config.cache.LocalContextStorage;
import com.persagy.apccontrol.basic.executor.log.LogComponent;
import com.persagy.framework.common.entity.R;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.tuple.Pair;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.slf4j.event.Level;
import org.springframework.core.PriorityOrdered;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Component;

import jakarta.servlet.http.HttpServletRequest;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * 请求调试切面
 *
 * @author JiYinchuan
 * @since 5.241001.0
 */
@Aspect
@Component
public class RequestDebugAspect extends BaseAspect implements LogComponent, PriorityOrdered {

    /**
     * Header-是否输出调试信息
     */
    public static final String REQUEST_DEBUG_HEADER = "outputDebugMessage";

    /**
     * Key-调试信息键
     * <p>异常场景下该键同时作为请求属性名使用, 供响应增强读取调试信息快照, 因此对外暴露</p>
     */
    public static final String REQUEST_DEBUG_KEY = "debugMessage";

    /**
     * 异常原因链最大输出层数
     *
     * @since v7.261210.0
     */
    private static final int MAX_CAUSE_DEPTH = 5;

    /**
     * 异常堆栈最大输出行数
     *
     * @since v7.261210.0
     */
    private static final int MAX_STACK_TRACE_LINES = 20;

    @Pointcut("@within(org.springframework.stereotype.Controller) || @within(org.springframework.web.bind.annotation.RestController)")
    public void controllerMethodPointcut() {
    }

    /**
     * 请求调试环绕处理
     * <p>正常返回时把调试信息写入响应体; 抛出异常时把调试信息快照暂存到请求上,
     * 由响应增强在异常响应体写出前补写, 避免出错时拿不到任何调试信息</p>
     *
     * @param point 连接点
     * @return 方法执行结果
     * @throws Throwable 方法执行异常, 原样抛出不改变异常类型
     */
    @SuppressWarnings({"rawtypes", "unchecked"})
    @Around("controllerMethodPointcut()")
    public Object around(ProceedingJoinPoint point) throws Throwable {
        // 提到 try 外声明, 异常分支需要用同一个请求对象暂存调试信息快照
        HttpServletRequest request = null;
        try {
            request = analyzeHttpServletRequest(point);
            if (Objects.isNull(request)) {
                return point.proceed();
            }
            String level = request.getHeader(REQUEST_DEBUG_HEADER);
            if (StringUtils.isNotBlank(level)) {
                LocalContextStorage.requestDebugLevel(this.parseRequestDebugLevel(level));
                LocalContextStorage.REQUEST_DEBUG_DETAIL.set(Lists.newArrayList());
            }
            Object result = point.proceed();
            if (LocalContextStorage.containsRequestDebug() && result instanceof R tempResult) {
                Map extra = Optional.ofNullable(tempResult.getExtra()).orElseGet(HashMap::new);
                extra.put(REQUEST_DEBUG_KEY, LocalContextStorage.getRequestDebug());
                tempResult.setExtra(extra);
                return tempResult;
            }
            return result;
        } catch (Throwable throwable) {
            // 异常路径走不到上面的塞值逻辑, 且 finally 会清空线程上下文,
            // 必须在此处先把快照存到请求上, 否则异常响应体里拿不到任何调试信息;
            // 判定条件与正常返回路径保持一致, 未带调试请求头时不产出调试信息
            if (Objects.nonNull(request) && LocalContextStorage.containsRequestDebug()) {
                request.setAttribute(REQUEST_DEBUG_KEY, this.snapshotRequestDebug(throwable));
            }
            throw throwable;
        } finally {
            LocalContextStorage.clearRequestDebug();
        }
    }

    /**
     * 解析请求调试级别
     *
     * @param level 请求调试级别
     * @return 请求调试级别
     * @since 5.241201.0
     */
    private Level parseRequestDebugLevel(@Nullable String level) {
        if (StringUtils.isBlank(level)) {
            return Level.DEBUG;
        }
        return Level.valueOf(level.toUpperCase());
    }

    /**
     * 生成请求调试信息快照
     * <p>异常场景下线程上下文会被 finally 清理, 因此需要先把已收集的调试信息连同异常条目一并复制出来,
     * 交由响应增强在异常响应体中输出</p>
     *
     * @param throwable 原始异常
     * @return 请求调试信息快照
     * @since v7.261210.0
     */
    private @NonNull List<Pair<String, Object>> snapshotRequestDebug(@NonNull Throwable throwable) {
        // 复制一份再追加异常条目, 避免 finally 清理或子线程继续写入影响已生成的快照
        List<Pair<String, Object>> snapshot = new ArrayList<>(
                Optional.ofNullable(LocalContextStorage.getRequestDebug()).orElseGet(ArrayList::new));
        snapshot.addAll(this.analyzeThrowableEntries(throwable));
        return snapshot;
    }

    /**
     * 解析异常调试条目
     * <p>拆成类型/信息/原因链/根因堆栈多条, 每条值独立, 避免全部压缩进一个字符串后在响应体里看不清</p>
     *
     * @param throwable 原始异常
     * @return 异常调试条目
     * @since v7.261210.0
     */
    private @NonNull List<Pair<String, Object>> analyzeThrowableEntries(@NonNull Throwable throwable) {
        List<Pair<String, Object>> entries = new ArrayList<>();
        entries.add(Pair.of("[异常] 异常类型", throwable.getClass().getName()));
        // 异常信息可能为空, 统一转成字符串, 避免响应体里出现 null 不好判断
        entries.add(Pair.of("[异常] 异常信息", String.valueOf(throwable.getMessage())));
        // 业务异常常把根因包在多层包装里, 只看最外层定位不到问题, 因此逐层输出原因链,
        // 同时记录最深层原因, 堆栈要取它的
        List<String> causeChain = new ArrayList<>();
        Throwable current = throwable;
        Throwable rootCause = throwable;
        int depth = 0;
        while (Objects.nonNull(current) && depth < MAX_CAUSE_DEPTH) {
            causeChain.add(current.getClass().getName() + ": " + current.getMessage());
            rootCause = current;
            current = current.getCause();
            depth++;
        }
        entries.add(Pair.of("[异常] 原因链", causeChain));
        entries.add(Pair.of("[异常] 根因堆栈", this.analyzeRootStackTrace(rootCause)));
        return entries;
    }

    /**
     * 解析根因堆栈
     * <p>外层异常的栈帧多为异步/代理框架, 截断后看不到业务代码, 因此堆栈取根因的</p>
     *
     * @param rootCause 根因异常
     * @return 堆栈帧列表, 每帧一个元素
     * @since v7.261210.0
     */
    private @NonNull List<String> analyzeRootStackTrace(@NonNull Throwable rootCause) {
        List<String> frames = new ArrayList<>();
        StackTraceElement[] stackTrace = rootCause.getStackTrace();
        if (stackTrace.length <= 0) {
            frames.add("无堆栈信息");
            return frames;
        }
        // 堆栈只保留前若干行, 避免异常响应体过大
        int limit = Math.min(stackTrace.length, MAX_STACK_TRACE_LINES);
        for (int i = 0; i < limit; i++) {
            frames.add("at " + stackTrace[i]);
        }
        if (stackTrace.length > limit) {
            frames.add("... 共 " + stackTrace.length + " 行, 已截断");
        }
        return frames;
    }

    @Override
    public String logTag() {
        return "请求调试切面";
    }

    @Override
    public int getOrder() {
        return REQUEST_DEBUG_ASPECT_ORDER;
    }
}
