package com.persagy.apccontrol.basic.config.properties;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.cloud.context.config.annotation.RefreshScope;

/**
 * 外部服务地址配置文件
 *
 * <p>Feign 客户端的 url 仍由注解占位符读取，此处只登记应用内直接读取的地址。</p>
 *
 * @since v7.261102.0
 */
@Data
@ConfigurationProperties(prefix = UrlProperties.KEY)
@RefreshScope
public class UrlProperties {

    public static final String KEY = "external-url";

    private Bdtp bdtp = new Bdtp();

    /**
     * BDTP 外部服务地址
     */
    @Data
    public static class Bdtp {

        private DtpFile dtpFile = new DtpFile();

        /**
         * 云端文件服务地址
         */
        @Data
        public static class DtpFile {

            private String service = "";
        }
    }
}
