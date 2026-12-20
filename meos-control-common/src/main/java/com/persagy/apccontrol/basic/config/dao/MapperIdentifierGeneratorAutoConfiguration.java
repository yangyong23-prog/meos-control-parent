package com.persagy.apccontrol.basic.config.dao;

import com.baomidou.mybatisplus.autoconfigure.MybatisPlusAutoConfiguration;
import com.baomidou.mybatisplus.core.incrementer.IdentifierGenerator;
import com.persagy.framework.database.config.DatabaseAutoConfiguration;
import com.persagy.framework.database.config.DatabaseMybatisAutoConfiguration;
import com.persagy.framework.database.uid.UidGenerator;
import org.jspecify.annotations.NonNull;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;

/**
 * 将框架配置的 Hutool 雪花生成器接入 MP，使普通 insert 与手工批量写入使用同一主键来源。
 *
 * @author JiYinchuan
 * @since v7.261102.0
 */
@AutoConfiguration(after = DatabaseMybatisAutoConfiguration.class,
        before = {DatabaseAutoConfiguration.class, MybatisPlusAutoConfiguration.class})
@ConditionalOnProperty(prefix = "paas.database", name = "id-type", havingValue = "HU_TOOL")
public class MapperIdentifierGeneratorAutoConfiguration {

    /**
     * 复用已有 UidGenerator，保留其 worker-id/data-center-id 及雪花序列，已有 MP 生成器优先。
     *
     * @param uidGenerator 框架配置的数值型 Hutool ID 生成器
     * @return 同时供 MP 与业务服务使用的主键生成器
     * @since v7.261102.0
     */
    @Bean
    @ConditionalOnMissingBean(IdentifierGenerator.class)
    public @NonNull IdentifierGenerator mapperIdentifierGenerator(@NonNull UidGenerator uidGenerator) {
        // HU_TOOL 返回 Long 的十进制表示；不把 DEFAULT/ULID 强行转换为数值主键。
        return _ -> Long.valueOf(uidGenerator.getUid());
    }
}
