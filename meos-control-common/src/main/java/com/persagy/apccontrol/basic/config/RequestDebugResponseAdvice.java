package com.persagy.apccontrol.basic.config;

import com.persagy.apccontrol.basic.config.aspect.RequestDebugAspect;
import com.persagy.framework.common.entity.R;
import org.apache.commons.lang3.tuple.Pair;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.springframework.core.MethodParameter;
import org.springframework.http.MediaType;
import org.springframework.http.converter.HttpMessageConverter;
import org.springframework.http.server.ServerHttpRequest;
import org.springframework.http.server.ServerHttpResponse;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.RequestAttributes;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;
import org.springframework.web.servlet.mvc.method.annotation.ResponseBodyAdvice;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * 请求调试信息响应增强
 *
 * <p>正常返回时调试信息由 {@link RequestDebugAspect} 直接写入响应体; 抛出异常时切面走不到该逻辑,
 * 只能先把调试信息快照暂存到请求上, 由本类在异常响应体写出前补写,
 * 保证带 {@code outputDebugMessage} 请求头的请求在报错时同样能看到调试信息</p>
 *
 * @since v7.261210.0
 */
@RestControllerAdvice
public class RequestDebugResponseAdvice implements ResponseBodyAdvice<Object> {

    /**
     * 是否支持该响应
     *
     * @param returnType    返回类型
     * @param converterType 消息转换器类型
     * @return 固定返回 {@code true}, 由 {@link #beforeBodyWrite} 按响应体类型过滤
     * @since v7.261210.0
     */
    @Override
    public boolean supports(@NonNull MethodParameter returnType,
                            @NonNull Class<? extends HttpMessageConverter<?>> converterType) {
        return true;
    }

    /**
     * 写出响应体前补写请求调试信息
     *
     * @param body                  响应体
     * @param returnType            返回类型
     * @param selectedContentType   选中的内容类型
     * @param selectedConverterType 选中的消息转换器类型
     * @param request               请求
     * @param response              响应
     * @return 补写调试信息后的响应体
     * @since v7.261210.0
     */
    @Override
    @SuppressWarnings({"rawtypes", "unchecked"})
    public @Nullable Object beforeBodyWrite(@Nullable Object body, @NonNull MethodParameter returnType,
                                            @NonNull MediaType selectedContentType,
                                            @NonNull Class<? extends HttpMessageConverter<?>> selectedConverterType,
                                            @NonNull ServerHttpRequest request, @NonNull ServerHttpResponse response) {
        // 仅统一响应体需要补写, 其余类型（SSE/文件流等）原样返回
        if (!(body instanceof R tempResult)) {
            return body;
        }
        Map extra = Optional.ofNullable(tempResult.getExtra()).orElseGet(HashMap::new);
        // 正常返回路径已由切面写入, 这里只补异常路径缺失的部分, 避免覆盖已有调试信息
        if (extra.containsKey(RequestDebugAspect.REQUEST_DEBUG_KEY)) {
            return body;
        }
        List<Pair<String, Object>> requestDebug = this.resolveRequestDebug();
        if (Objects.isNull(requestDebug)) {
            return body;
        }
        // 复制一份再写入, 避免响应体自带的 extra 是不可变实现导致写入失败
        Map newExtra = new HashMap(extra);
        newExtra.put(RequestDebugAspect.REQUEST_DEBUG_KEY, requestDebug);
        tempResult.setExtra(newExtra);
        return tempResult;
    }

    /**
     * 获取请求上的调试信息快照
     *
     * @return 调试信息快照, 无快照时返回 {@code null}
     * @since v7.261210.0
     */
    @SuppressWarnings("unchecked")
    private @Nullable List<Pair<String, Object>> resolveRequestDebug() {
        RequestAttributes requestAttributes = RequestContextHolder.getRequestAttributes();
        if (!(requestAttributes instanceof ServletRequestAttributes servletRequestAttributes)) {
            return null;
        }
        // 快照由请求调试切面写入, 类型固定为调试信息列表
        return (List<Pair<String, Object>>) servletRequestAttributes.getRequest()
                .getAttribute(RequestDebugAspect.REQUEST_DEBUG_KEY);
    }
}
