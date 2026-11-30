package com.persagy.apccontrol.websocket.config;

import com.persagy.apccontrol.websocket.NettyWebsocketServer;
import org.apache.catalina.connector.Connector;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.tomcat.servlet.TomcatServletWebServerFactory;
import org.springframework.boot.web.server.WebServerFactoryCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.socket.config.annotation.EnableWebSocket;
import org.springframework.web.socket.config.annotation.WebSocketConfigurer;
import org.springframework.web.socket.config.annotation.WebSocketHandlerRegistry;

/**
 * WebSocket 配置。
 * <p>
 * 原 netty-websocket 在独立端口 {@code paas.websocketPort}（默认 8849）上监听
 * {@code /meos-control-server-edge/webSocketServer/{projectId}}，前端通过 {@code /cfg} 接口取端口直连。
 * 改为 Spring WebSocket 后，为不改前端与部署，额外开一个 Tomcat 连接器监听同一端口；
 * 两种路径写法都注册，无论 context-path 是否为 {@code /meos-control-server-edge} 都能命中。
 */
@Configuration
@EnableWebSocket
public class WebsocketConfiguration implements WebSocketConfigurer {

    @Value("${paas.websocketPort:8849}")
    private int websocketPort;

    @Value("${server.port:8080}")
    private int serverPort;

    @Bean
    public NettyWebsocketServer nettyWebsocketServer() {
        return new NettyWebsocketServer();
    }

    @Override
    public void registerWebSocketHandlers(WebSocketHandlerRegistry registry) {
        registry.addHandler(nettyWebsocketServer(),
                        "/webSocketServer/{projectId}",
                        "/meos-control-server-edge/webSocketServer/{projectId}")
                .setAllowedOriginPatterns("*");
    }

    @Bean
    public WebServerFactoryCustomizer<TomcatServletWebServerFactory> websocketPortCustomizer() {
        return factory -> {
            if (websocketPort > 0 && websocketPort != serverPort) {
                Connector connector = new Connector(TomcatServletWebServerFactory.DEFAULT_PROTOCOL);
                connector.setPort(websocketPort);
                factory.addAdditionalConnectors(connector);
            }
        };
    }
}
