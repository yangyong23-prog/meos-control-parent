package com.persagy.apccontrol.basic.config;

import com.baomidou.mybatisplus.core.incrementer.DefaultIdentifierGenerator;
import com.baomidou.mybatisplus.core.incrementer.IdentifierGenerator;
import com.baomidou.mybatisplus.extension.plugins.MybatisPlusInterceptor;
import com.persagy.apccontrol.basic.config.dao.partition.DynamicPartitionTableNameInnerInterceptor;
import com.persagy.framework.database.datasource.BaseMybatisConfiguration;
import com.persagy.framework.database.properties.DatabaseProperties;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * 配置一些拦截器
 * 多租户必须要配置 不然不生效
 *
 * @author
 * @date 2021-11-18 0:34
 */
@Configuration
@EnableConfigurationProperties({DatabaseProperties.class})
public class PaasMybatisAutoConfiguration extends BaseMybatisConfiguration {

    @Autowired
    private DynamicPartitionTableNameInnerInterceptor dynamicPartitionTableNameInnerInterceptor;

    public PaasMybatisAutoConfiguration(DatabaseProperties databaseProperties) {
        super(databaseProperties);
    }

    /**
     * 原 paas 框架提供 IdentifierGenerator Bean（BaseServiceImpl / DemandTemplateServiceImpl 注入生成 Long 主键），
     * ys-cloud 只提供 String 型 UidGenerator，这里补上 MyBatis Plus 默认雪花 ID 生成器。
     */
    @Bean
    @ConditionalOnMissingBean
    public IdentifierGenerator identifierGenerator() {
        return DefaultIdentifierGenerator.getInstance();
    }

    @Override
    public MybatisPlusInterceptor mybatisPlusInterceptor() {
        MybatisPlusInterceptor interceptor = super.mybatisPlusInterceptor();
        interceptor.addInnerInterceptor(dynamicPartitionTableNameInnerInterceptor);
        return interceptor;
    }
}
