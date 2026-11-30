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
 * 只要配置了新键（{@code spring.data.redis.*}、{@code spring.datasource.*}、{@code spring.datasource.druid.*}），新键优先。
 * Nacos 改为新键后，本类不再产生任何映射。
 */
public class LegacyPropertyCompatPostProcessor implements EnvironmentPostProcessor, Ordered {

    static final String SOURCE_NAME = "meosLegacyPropertyCompat";
    static final String MQTT_SOURCE_NAME = "meosMqttAnonymousCompat";

    private static final String REDIS_OLD = "spring.redis.";
    private static final String REDIS_NEW = "spring.data.redis.";

    private static final String[][] DATASOURCE_BASIC = {
            {"url", "spring.datasource.url"},
            {"username", "spring.datasource.username"},
            {"password", "spring.datasource.password"},
            {"driver-class-name", "spring.datasource.driver-class-name"},
    };

    private static final String DYNAMIC_DRUID = "spring.datasource.dynamic.druid.";
    private static final String DRUID = "spring.datasource.druid.";

    @Override
    public void postProcessEnvironment(ConfigurableEnvironment environment, SpringApplication application) {
        Map<String, Object> mapped = new LinkedHashMap<>();
        mapRedis(environment, mapped);
        mapDatasource(environment, mapped);
        if (!mapped.isEmpty()) {
            environment.getPropertySources().remove(SOURCE_NAME);
            environment.getPropertySources().addLast(new MapPropertySource(SOURCE_NAME, mapped));
        }
        fixAnonymousMqtt(environment);
    }

    /**
     * 现网 Nacos 用 auth-type: USERNAME + 空用户名表示匿名接入（旧框架空用户名不发送）。
     * ys-mqtt-common 2026.11.1 在 USERNAME 分支无条件发送用户名，空串会被 EMQX 内置库认证拒绝（not_authorized），
     * 这里在用户名为空时改为 NONE，保持匿名接入语义（以最高优先级覆盖这一个键）。
     */
    private static void fixAnonymousMqtt(ConfigurableEnvironment environment) {
        String authType = firstNonNull(environment.getProperty("paas.mqtt.auth-type"),
                environment.getProperty("paas.mqtt.authType"));
        String username = environment.getProperty("paas.mqtt.username");
        if (!"USERNAME".equalsIgnoreCase(authType == null ? null : authType.trim())
                || (username != null && !username.isBlank())) {
            return;
        }
        Map<String, Object> override = new LinkedHashMap<>();
        override.put("paas.mqtt.auth-type", "NONE");
        override.put("paas.mqtt.authType", "NONE");
        environment.getPropertySources().remove(MQTT_SOURCE_NAME);
        environment.getPropertySources().addFirst(new MapPropertySource(MQTT_SOURCE_NAME, override));
    }

    private static String firstNonNull(String first, String second) {
        return first != null ? first : second;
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
        // 连接池由 ys-databases 以 new DruidDataSource() + @ConfigurationProperties("spring.datasource.druid") 创建，
        // 旧配置的池参数写在 dynamic-datasource 的 spring.datasource.dynamic.druid.* 下，原样平移过去
        for (PropertySource<?> source : environment.getPropertySources()) {
            if (!(source instanceof EnumerablePropertySource<?> enumerable) || SOURCE_NAME.equals(source.getName())) {
                continue;
            }
            for (String name : enumerable.getPropertyNames()) {
                if (name.startsWith(DYNAMIC_DRUID)) {
                    putIfAbsent(environment, mapped, DRUID + name.substring(DYNAMIC_DRUID.length()),
                            environment.getProperty(name));
                }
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
