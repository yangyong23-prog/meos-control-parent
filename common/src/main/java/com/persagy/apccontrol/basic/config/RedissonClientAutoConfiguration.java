package com.persagy.apccontrol.basic.config;

import org.apache.commons.lang3.StringUtils;
import org.redisson.Redisson;
import org.redisson.api.RedissonClient;
import org.redisson.config.Config;
import org.redisson.config.SingleServerConfig;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.data.redis.autoconfigure.DataRedisAutoConfiguration;
import org.springframework.boot.data.redis.autoconfigure.DataRedisProperties;
import org.springframework.context.annotation.Bean;

import java.time.Duration;

/**
 * RedissonClient（升级 ys-cloud 后补齐）。
 * <p>
 * 原框架引入 redisson-spring-boot-starter，按 {@code spring.redis.*} 自动创建 RedissonClient；
 * ys-redis-starter 只带 Redisson core，不再提供 RedissonClient Bean。业务（如 InstanceServiceImpl）直接注入 RedissonClient，
 * 这里按 {@code spring.data.redis.*} 建单机客户端。已有 RedissonClient（如 switch.opt.localRedis 的进程内实现）时不生效。
 */
@AutoConfiguration(after = DataRedisAutoConfiguration.class)
@ConditionalOnClass(Redisson.class)
public class RedissonClientAutoConfiguration {

    @Bean(destroyMethod = "shutdown")
    @ConditionalOnMissingBean(RedissonClient.class)
    public RedissonClient redissonClient(DataRedisProperties properties) {
        Config config = new Config();
        SingleServerConfig server = config.useSingleServer();
        String address = StringUtils.isNotBlank(properties.getUrl())
                ? properties.getUrl()
                : (properties.getSsl().isEnabled() ? "rediss://" : "redis://") + properties.getHost() + ":" + properties.getPort();
        server.setAddress(address).setDatabase(properties.getDatabase());
        if (StringUtils.isNotBlank(properties.getUsername())) {
            server.setUsername(properties.getUsername());
        }
        if (StringUtils.isNotBlank(properties.getPassword())) {
            server.setPassword(properties.getPassword());
        }
        Duration timeout = properties.getTimeout();
        if (timeout != null) {
            server.setTimeout((int) timeout.toMillis());
        }
        Duration connectTimeout = properties.getConnectTimeout();
        if (connectTimeout != null) {
            server.setConnectTimeout((int) connectTimeout.toMillis());
        }
        return Redisson.create(config);
    }
}
