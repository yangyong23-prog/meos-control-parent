package com.persagy.apccontrol.websocket;

import com.persagy.apccontrol.basic.model.enumtype.FunctionTypeEnum;
import lombok.Getter;
import org.springframework.util.Assert;
import org.springframework.web.socket.TextMessage;
import org.springframework.web.socket.WebSocketSession;
import org.springframework.web.socket.handler.ConcurrentWebSocketSessionDecorator;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.util.Objects;

/**
 * 客户端封装
 *
 * @author shaohongbo
 * @date 2023/3/28 21:44
 */
@Getter
public class WSClient {

    /** 单个客户端发送超时（毫秒）与缓冲上限（字节），超出后关闭该会话 */
    private static final int SEND_TIME_LIMIT_MS = 10_000;
    private static final int BUFFER_SIZE_LIMIT = 4 * 1024 * 1024;

    private final String projectId;

    private final FunctionTypeEnum functionType;

    private final String channelId;

    private final WebSocketSession session;


    public WSClient(String projectId, FunctionTypeEnum functionType, WebSocketSession session) {
        this.projectId = projectId;
        this.functionType = functionType;
        this.channelId = session.getId();
        // 推送来自多个线程，WebSocketSession 本身不支持并发发送
        this.session = new ConcurrentWebSocketSessionDecorator(session, SEND_TIME_LIMIT_MS, BUFFER_SIZE_LIMIT);
    }

    /**
     *
     */
    public void send(String message) {
        Assert.notNull(message, "message cat not be null");
        try {
            session.sendMessage(new TextMessage(message));
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        WSClient wsClient = (WSClient) o;
        return Objects.equals(channelId, wsClient.channelId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(channelId);
    }
}
