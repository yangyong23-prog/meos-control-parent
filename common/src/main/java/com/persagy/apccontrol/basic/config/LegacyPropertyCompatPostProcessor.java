package com.persagy.apccontrol.basic.config;

import org.springframework.boot.EnvironmentPostProcessor;
import org.springframework.boot.SpringApplication;
import org.springframework.core.Ordered;
import org.springframework.core.env.ConfigurableEnvironment;
import org.springframework.core.env.EnumerablePropertySource;
import org.springframework.core.env.MapPropertySource;
import org.springframework.core.env.PropertySource;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * 旧配置键兼容（升级 ys-cloud / Spring Boot 4）。
 * <p>
 * Nacos 中现有的 {@code spring.redis.*}、{@code spring.datasource.druid.*}、
 * {@code spring.datasource.dynamic.datasource.<primary>.*} 在 Boot 4 下不再生效。
 * 为了升级镜像时不必同步改 Nacos，这里把旧键映射为新键，作为最低优先级的属性源追加：
 * 只要配置了新键（{@code spring.data.redis.*}、{@code spring.datasource.*}、{@code spring.datasource.hikari.*}），新键优先。
 * Nacos 改为新键后，本类不再产生任何映射。
 */
public class LegacyPropertyCompatPostProcessor implements EnvironmentPostProcessor, Ordered {

    static final String SOURCE_NAME = "meosLegacyPropertyCompat";

    private static final String REDIS_OLD = "spring.redis.";
    private static final String REDIS_NEW = "spring.data.redis.";

    private static final String[][] DATASOURCE_BASIC = {
            {"url", "spring.datasource.url"},
            {"username", "spring.datasource.username"},
            {"password", "spring.datasource.password"},
            {"driver-class-name", "spring.datasource.driver-class-name"},
    };

    private static final String[][] DRUID_POOL = {
            {"min-idle", "spring.datasource.hikari.minimum-idle"},
            {"max-active", "spring.datasource.hikari.maximum-pool-size"},
            {"max-wait", "spring.datasource.hikari.connection-timeout"},
            {"validation-query", "spring.datasource.hikari.connection-test-query"},
    };

    @Override
    public void postProcessEnvironment(ConfigurableEnvironment environment, SpringApplication application) {
        Map<String, Object> mapped = new LinkedHashMap<>();
        mapRedis(environment, mapped);
        mapDatasource(environment, mapped);
        if (!mapped.isEmpty()) {
            environment.getPropertySources().remove(SOURCE_NAME);
            environment.getPropertySources().addLast(new MapPropertySource(SOURCE_NAME, mapped));
        }
    }

    private static void mapRedis(ConfigurableEnvironment environment, Map<String, Object> mapped) {
        for (PropertySource<?> source : environment.getPropertySources()) {
            if (!(source instanceof EnumerablePropertySource<?> enumerable) || SOURCE_NAME.equals(source.getName())) {
                continue;
            }
            for (String name : enumerable.getPropertyNames()) {
                if (!name.startsWith(REDIS_OLD) || "spring.redis.enabled".equals(name)) {
                    continue;
                }
                String target = REDIS_NEW + name.substring(REDIS_OLD.length());
                putIfAbsent(environment, mapped, target, environment.getProperty(name));
            }
        }
    }

    private static void mapDatasource(ConfigurableEnvironment environment, Map<String, Object> mapped) {
        String primary = environment.getProperty("spring.datasource.dynamic.primary", "master");
        String[] prefixes = {
                "spring.datasource.dynamic.datasource." + primary + ".",
                "spring.datasource.druid.",
        };
        for (String prefix : prefixes) {
            for (String[] pair : DATASOURCE_BASIC) {
                putIfAbsent(environment, mapped, pair[1], environment.getProperty(prefix + pair[0]));
            }
        }
        for (String prefix : new String[]{"spring.datasource.dynamic.druid.", "spring.datasource.druid."}) {
            for (String[] pair : DRUID_POOL) {
                putIfAbsent(environment, mapped, pair[1], environment.getProperty(prefix + pair[0]));
            }
        }
    }

    private static void putIfAbsent(ConfigurableEnvironment environment, Map<String, Object> mapped,
                                    String target, String value) {
        if (value == null || mapped.containsKey(target) || environment.containsProperty(target)) {
            return;
        }
        mapped.put(target, value);
    }

    @Override
    public int getOrder() {
        // 在 ConfigData（含 Nacos import）之后执行
        return Ordered.LOWEST_PRECEDENCE;
    }
}
