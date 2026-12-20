package com.persagy.apccontrol.basic.config;

import tools.jackson.core.json.JsonReadFeature;
import tools.jackson.databind.json.JsonMapper;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSON;
import tools.jackson.core.JacksonException;
import tools.jackson.core.type.TypeReference;
import org.apache.velocity.Template;
import org.apache.velocity.VelocityContext;
import org.apache.velocity.app.VelocityEngine;
import org.apache.velocity.runtime.RuntimeConstants;
import org.apache.velocity.runtime.resource.loader.StringResourceLoader;
import org.apache.velocity.runtime.resource.util.StringResourceRepository;

import java.io.StringWriter;
import java.util.Map;

public class VelocityConfig {
    /**
     * 模板 JSON 容错读取器；此处需要独立开启读取特性，不能修改共享 mapper。
     *
     * @since v7.261102.0
     */
    private static final JsonMapper TEMPLATE_MAPPER = JsonMapper.builder()
            .enable(JsonReadFeature.ALLOW_UNQUOTED_PROPERTY_NAMES)
            .enable(JsonReadFeature.ALLOW_SINGLE_QUOTES)
            .build();

    private static VelocityEngine velocityEngine;
    static {
        //初始化模板引擎
        velocityEngine = new VelocityEngine();
        velocityEngine.setProperty(RuntimeConstants.RESOURCE_LOADER, "string");
        velocityEngine.addProperty("string.resource.loader.repository.static", "false");
        velocityEngine.addProperty("string.resource.loader.class", StringResourceLoader.class.getName());
        velocityEngine.setProperty(RuntimeConstants.INPUT_ENCODING, "UTF8");
        // Velocity 2.x 移除了 OUTPUT_ENCODING 常量，改用底层属性 key（2.x 仍识别）
        velocityEngine.setProperty("output.encoding", "UTF8");
        velocityEngine.init();
    }
    /**
     * 根据模板数据获取播报内容
     *
     * @param msgDto
     * @param templateMsg
     * @return
     * @throws JacksonException
     */
    public static <T> String getMessageByTemplate(T msgDto, String templateMsg) throws JacksonException {
        //模板
        if(StrUtil.isBlank(templateMsg)) {
            return templateMsg;
        }
        StringResourceRepository repo = (StringResourceRepository) velocityEngine
                .getApplicationAttribute(StringResourceLoader.REPOSITORY_NAME_DEFAULT);
        repo.putStringResource(templateMsg, templateMsg);
        Template template = velocityEngine.getTemplate(templateMsg);
        Map<String, Object> map = TEMPLATE_MAPPER.readValue(JSON.toJSONString(msgDto), new TypeReference<Map<String, Object>>() {});
        VelocityContext context = new VelocityContext(map);
        StringWriter writer = new StringWriter();
        template.merge(context, writer);
        String content = writer.toString();
        return content;
    }
}
