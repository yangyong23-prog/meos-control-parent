package com.persagy.apccontrol.basic.config;

import org.junit.jupiter.api.Test;
import org.springframework.boot.SpringApplication;
import org.springframework.core.env.MapPropertySource;
import org.springframework.core.env.StandardEnvironment;

import java.util.HashMap;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * 旧配置键兼容测试：模拟 4.91 现网 Nacos（dynamic-datasource + spring.redis 旧格式）
 */
class LegacyPropertyCompatPostProcessorTest {

    private StandardEnvironment environmentOf(Map<String, Object> nacos) {
        StandardEnvironment environment = new StandardEnvironment();
        environment.getPropertySources().addLast(new MapPropertySource("nacos", nacos));
        new LegacyPropertyCompatPostProcessor().postProcessEnvironment(environment, new SpringApplication());
        return environment;
    }

    @Test
    void mapsLegacyRedisAndDruidPoolKeys() {
        Map<String, Object> nacos = new HashMap<>();
        nacos.put("spring.redis.host", "redis.default");
        nacos.put("spring.redis.database", "10");
        nacos.put("spring.datasource.dynamic.druid.max-active", "20");
        nacos.put("spring.datasource.dynamic.druid.filters", "stat");
        StandardEnvironment environment = environmentOf(nacos);

        assertThat(environment.getProperty("spring.data.redis.host")).isEqualTo("redis.default");
        assertThat(environment.getProperty("spring.data.redis.database")).isEqualTo("10");
        assertThat(environment.getProperty("spring.datasource.druid.max-active")).isEqualTo("20");
        assertThat(environment.getProperty("spring.datasource.druid.filters")).isEqualTo("stat");
    }

    @Test
    void mapsDynamicMasterWhenNewKeyMissing() {
        Map<String, Object> nacos = new HashMap<>();
        nacos.put("spring.datasource.dynamic.datasource.master.url", "jdbc:mysql://mysql.default:3306/meos_control");
        nacos.put("spring.datasource.dynamic.datasource.master.username", "u");
        StandardEnvironment environment = environmentOf(nacos);

        assertThat(environment.getProperty("spring.datasource.url")).isEqualTo("jdbc:mysql://mysql.default:3306/meos_control");
        assertThat(environment.getProperty("spring.datasource.username")).isEqualTo("u");
    }

    @Test
    void newKeysWin() {
        Map<String, Object> nacos = new HashMap<>();
        nacos.put("spring.data.redis.host", "new");
        nacos.put("spring.redis.host", "old");
        nacos.put("spring.datasource.druid.max-active", "50");
        nacos.put("spring.datasource.dynamic.druid.max-active", "20");
        StandardEnvironment environment = environmentOf(nacos);

        assertThat(environment.getProperty("spring.data.redis.host")).isEqualTo("new");
        assertThat(environment.getProperty("spring.datasource.druid.max-active")).isEqualTo("50");
    }

    @Test
    void blankUsernameMqttBecomesAnonymous() {
        Map<String, Object> nacos = new HashMap<>();
        nacos.put("paas.mqtt.auth-type", "USERNAME");
        nacos.put("paas.mqtt.username", "");
        StandardEnvironment environment = environmentOf(nacos);

        assertThat(environment.getProperty("paas.mqtt.auth-type")).isEqualTo("NONE");
    }

    @Test
    void mqttWithUsernameUnchanged() {
        Map<String, Object> nacos = new HashMap<>();
        nacos.put("paas.mqtt.auth-type", "USERNAME");
        nacos.put("paas.mqtt.username", "meos");
        StandardEnvironment environment = environmentOf(nacos);

        assertThat(environment.getProperty("paas.mqtt.auth-type")).isEqualTo("USERNAME");
    }
}
