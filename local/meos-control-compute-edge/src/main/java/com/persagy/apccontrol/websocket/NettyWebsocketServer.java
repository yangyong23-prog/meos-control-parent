package com.persagy.apccontrol.websocket;

import com.persagy.apccontrol.basic.executor.log.LogComponent;
import com.persagy.apccontrol.basic.model.enumtype.FunctionTypeEnum;
import com.persagy.apccontrol.basic.utils.ControlLogUtil;
import org.jspecify.annotations.Nullable;
import org.springframework.web.socket.CloseStatus;
import org.springframework.web.socket.TextMessage;
import org.springframework.web.socket.WebSocketSession;
import org.springframework.web.socket.handler.TextWebSocketHandler;
import org.springframework.web.util.UriComponentsBuilder;
import org.springframework.web.util.UriTemplate;

import java.net.URI;
import java.util.Map;
import java.util.Objects;

/**
 * 运行监控 WebSocket 推送端点。
 * <p>
 * 原实现基于 netty-websocket-spring-boot-starter（独立 Netty 端口），升级 Spring Boot 4 后改为 Spring WebSocket；
 * 路径与端口（{@code paas.websocketPort}，默认 8849）保持不变，见 {@code WebsocketConfiguration}。
 *
 * @author shaohongbo
 */
public class NettyWebsocketServer extends TextWebSocketHandler implements LogComponent {

    /** 会话属性：项目ID */
    static final String ATTR_PROJECT_ID = "projectId";

    private static final UriTemplate PATH = new UriTemplate("{prefix}/webSocketServer/{projectId}");

    @Override
    public String logTag() {
        return "NettyWebsocketServer";
    }

    @Override
    public void afterConnectionEstablished(WebSocketSession session) {
        URI uri = Objects.requireNonNull(session.getUri());
        String projectId = projectIdOf(uri);
        FunctionTypeEnum functionType = functionTypeOf(
                UriComponentsBuilder.fromUri(uri).build().getQueryParams().getFirst("functionType"));
        session.getAttributes().put(ATTR_PROJECT_ID, projectId);
        ControlLogUtil.info("有新的客户端建立连接，编号: [{}],项目id：[{}],注册的消息类型", session.getId(), projectId);

        //冷热源和冷源是同一个订阅进行适配
        if (FunctionTypeEnum.ACCI.equals(functionType)) {
            functionType = FunctionTypeEnum.AC;
        }

        WSClient client = new WSClient(projectId, functionType, session);
        //将新用户存入在线的组
        WSClientCache.register(projectId, client);
    }

    @Override
    public void afterConnectionClosed(WebSocketSession session, CloseStatus status) {
        String projectId = (String) session.getAttributes().get(ATTR_PROJECT_ID);
        //将掉线的用户移除在线的组里
        WSClientCache.cancel(projectId, session);
        ControlLogUtil.info("移除项目：{}下的，客户端：{}", projectId, session.getId());
    }

    @Override
    public void handleTransportError(WebSocketSession session, Throwable throwable) {
        logInstance().warn("客户端出错", throwable);
        ControlLogUtil.warn("客户端出错", throwable);
    }

    @Override
    protected void handleTextMessage(WebSocketSession session, TextMessage message) throws Exception {
        if ("closeSession".equals(message.getPayload())) {
            session.close(CloseStatus.NORMAL);
        }
    }

    private static String projectIdOf(URI uri) {
        String path = uri.getPath();
        Map<String, String> vars = PATH.match(path);
        String projectId = vars.get("projectId");
        if (projectId == null) {
            projectId = path.substring(path.lastIndexOf('/') + 1);
        }
        return projectId;
    }

    /**
     * 与原 starter 的参数绑定保持一致：按枚举名匹配，兼容按编码传值。
     */
    private static @Nullable FunctionTypeEnum functionTypeOf(@Nullable String raw) {
        if (raw == null || raw.isEmpty()) {
            return null;
        }
        for (FunctionTypeEnum e : FunctionTypeEnum.values()) {
            if (e.name().equalsIgnoreCase(raw) || Objects.equals(String.valueOf(e.getCode()), raw)) {
                return e;
            }
        }
        return null;
    }
}
