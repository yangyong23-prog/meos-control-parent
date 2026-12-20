package com.persagy.apccontrol.basic.config;


import com.persagy.apccontrol.basic.config.properties.ProjectProperties;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

/**
 * 本地项目基础项目信息
 *
 * <p>项目信息统一由 {@link ProjectProperties} 承载，此处保留原有 getter 签名。</p>
 *
 * @author yuyao
 */
@Primary
@Data
@Configuration
public class ProjectCfg {

    private final ProjectProperties projectProperties;

    @Autowired
    public ProjectCfg(ProjectProperties projectProperties) {
        this.projectProperties = projectProperties;
    }

    /**
     * 集团编码
     */
    public String getGroupCode() {
        return this.projectProperties.getGroupcode();
    }

    /**
     * 项目id
     */
    public String getProjectId() {
        return this.projectProperties.getId();
    }

    /**
     * 项目名称
     */
    public String getProjectName() {
        return this.projectProperties.getProjectName();
    }

    /**
     * 本地服务IP地址
     */
    private String localityIp;
    /**
     * 本地服务端口
     */
    private String localityPort;
}
