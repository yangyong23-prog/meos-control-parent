package com.persagy.apccontrol.basic.config.properties;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.NestedConfigurationProperty;
import org.springframework.cloud.context.config.annotation.RefreshScope;

/**
 * 内部服务地址配置文件
 *
 * <p>Feign 客户端的 url 仍由注解占位符读取，此处只登记应用内直接读取的地址。</p>
 *
 * @since v7.261102.0
 */
@Data
@ConfigurationProperties(prefix = InnerUrlProperties.KEY)
@RefreshScope
public class InnerUrlProperties {

    public static final String KEY = "inner-url";

    /**
     * BDTP 服务地址
     */
    @NestedConfigurationProperty
    private Bdtp bdtp = new Bdtp();

    /**
     * MEOI 服务地址
     */
    @NestedConfigurationProperty
    private Meoi meoi = new Meoi();

    /**
     * BDTP 服务地址
     */
    @Data
    public static class Bdtp {

        /**
         * 需求服务地址
         */
        @NestedConfigurationProperty
        private DtpRwd dtpRwd = new DtpRwd();

        /**
         * 需求服务地址
         */
        @Data
        public static class DtpRwd {

            /**
             * 需求服务 URL
             */
            private String service = "";
        }
    }

    /**
     * MEOI 服务地址
     */
    @Data
    public static class Meoi {

        /**
         * MEOI AIM 服务地址
         */
        @NestedConfigurationProperty
        private MeoiAim meoiAim = new MeoiAim();

        /**
         * MEOI AIM 服务地址
         */
        @Data
        public static class MeoiAim {

            /**
             * MEOI AIM 服务 URL
             */
            private String service = "";
        }
    }
}
