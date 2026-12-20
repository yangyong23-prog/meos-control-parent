package com.persagy.apccontrol.basic.config;

import org.apache.commons.lang3.StringUtils;
import org.redisson.Redisson;
import org.redisson.api.RedissonClient;
import org.redisson.config.Config;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * 业务分布式锁 Redisson 客户端配置。
 *
 * <p>框架升级后 ys-redis-starter 仅引入 Redisson 核心包，锁能力经 {@code paas.lock.*} 独立装配，
 * 不再向容器注册 {@link RedissonClient} Bean；而本服务业务代码（锁服务、InstanceServiceImpl、
 * BaseEvent 等）仍直接注入 {@link RedissonClient}。此处沿用旧 redisson-spring-boot-starter 的行为，
 * 基于 {@code spring.data.redis.*} 连接配置显式提供一个客户端，与 RedisTemplate 共用同一 Redis，
 * 云端边缘两端通用，不依赖 {@code paas.lock.enabled}。</p>
 *
 * @author JiYinchuan
 * @since v7.261102.0
 */
@Configuration
public class RedissonClientConfig {

    /**
     * 构建单机模式 Redisson 客户端，连接参数取自 application-redis.yml 的 spring.data.redis.*。
     *
     * @param host     Redis 主机
     * @param port     Redis 端口
     * @param username Redis 用户名，空则不设置
     * @param password Redis 密码，空则不设置
     * @param database Redis 库索引
     * @return Redisson 客户端
     */
    @Bean(destroyMethod = "shutdown")
    public RedissonClient redissonClient(
            @Value("${spring.data.redis.host:127.0.0.1}") String host,
            @Value("${spring.data.redis.port:6379}") int port,
            @Value("${spring.data.redis.username:}") String username,
            @Value("${spring.data.redis.password:}") String password,
            @Value("${spring.data.redis.database:0}") int database) {
        Config config = new Config();
        config.useSingleServer()
                .setAddress("redis://" + host + ":" + port)
                .setDatabase(database);
        // Redisson 4.x 将 username/password 设置从 SingleServerConfig 上移到顶层 Config（旧位置已弃用）。
        if (StringUtils.isNotBlank(username)) {
            config.setUsername(username);
        }
        if (StringUtils.isNotBlank(password)) {
            config.setPassword(password);
        }
        return Redisson.create(config);
    }
}