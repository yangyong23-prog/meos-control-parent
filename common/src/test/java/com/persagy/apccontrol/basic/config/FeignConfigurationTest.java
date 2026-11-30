package com.persagy.apccontrol.basic.config;

import feign.Request;
import feign.Response;
import feign.codec.Decoder;
import org.junit.jupiter.api.Test;
import org.springframework.cloud.openfeign.support.FeignHttpMessageConverters;
import org.springframework.cloud.openfeign.support.SpringDecoder;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.core.ParameterizedTypeReference;

import java.nio.charset.StandardCharsets;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Feign 配置测试：主上下文里必须能取到 FeignHttpMessageConverters（4.91 上曾因缺失导致全部 Feign 调用解码失败）
 */
class FeignConfigurationTest {

    @Test
    void decoderResolvesMessageConvertersFromMainContext() throws Exception {
        try (AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(FeignConfiguration.class)) {
            assertThat(context.getBeanProvider(FeignHttpMessageConverters.class).getIfAvailable()).isNotNull();
            assertThat(context.getBean(Decoder.class)).isNotNull();

            SpringDecoder springDecoder = new SpringDecoder(context.getBeanProvider(FeignHttpMessageConverters.class));
            Map<String, Collection<String>> headers = new HashMap<>();
            headers.put("Content-Type", Collections.singletonList("application/json"));
            Request request = Request.create(Request.HttpMethod.GET, "http://x/y", Collections.emptyMap(),
                    null, StandardCharsets.UTF_8, null);
            Response response = Response.builder().status(200).request(request).headers(headers)
                    .body("{\"result\":\"success\",\"count\":2}", StandardCharsets.UTF_8).build();

            Object decoded = springDecoder.decode(response,
                    new ParameterizedTypeReference<Map<String, Object>>() { }.getType());
            assertThat(decoded).isInstanceOf(Map.class);
            assertThat(((Map<?, ?>) decoded).get("result")).isEqualTo("success");
        }
    }
}
