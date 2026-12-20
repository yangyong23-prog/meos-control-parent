/**
 *
 */
package com.persagy.apccontrol.basic.config.xxljob;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.context.annotation.Configuration;

/**
 * @author gaoyu
 */

@Slf4j
@Configuration
@RefreshScope
@Data
public class XxlJobConfig {
    @Value("${xxl.job.admin.addresses:''}")
    private String adminAddresses;
    @Value("${xxl.job.admin.username:''}")
    private String username;
    @Value("${xxl.job.admin.password:''}")
    private String password;
    @Value("${xxl.job.executor.appname:''}")
    private String appname;
    @Value("${xxl.job.executor.title:''}")
    private String title;

    @Value("${xxl.job.executor.port:8080}")
    private int port;

    // 键名跟随公共配置的写法（log-path / log-retention-days），不要求公共配置迁就 xxl-job 官方的驼峰键名
    @Value("${xxl.job.executor.log-path:''}")
    private String logPath;
    @Value("${xxl.job.accessToken:''}")
    private String accessToken;

    @Value("${xxl.job.executor.log-retention-days:15}")
    private int logRetentionDays;


}
