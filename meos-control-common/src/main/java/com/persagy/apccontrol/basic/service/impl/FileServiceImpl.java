package com.persagy.apccontrol.basic.service.impl;

import com.persagy.apccontrol.basic.config.properties.ImageServerProperties;
import com.persagy.apccontrol.basic.config.properties.UrlProperties;
import com.persagy.apccontrol.basic.service.FileService;
import com.persagy.apccontrol.basic.utils.HttpUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Service;

import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;

@Service("FileService")
@Scope("prototype")
public class FileServiceImpl implements FileService  {
    private static final Logger logger = LoggerFactory.getLogger(FileServiceImpl.class);
    // 服务器地址
    @Autowired
    private UrlProperties urlProperties;
    // 服务器用户名与密码
    @Autowired
    private ImageServerProperties imageServerProperties;

    @Override
    public String uploadFileToImageService(InputStream is, String fileId) throws Exception {
        String url = assembleUploadUrl(fileId);
        logger.error("url:{}",url);
        if (is != null) {
            try {
                is.close();
            } catch (Exception e) {
                logger.error("up------------{}",e.getStackTrace());
            }
        }
        return HttpUtils.httpPostRequest(url, is);
    }

    private String assembleUploadUrl(String fileId) throws UnsupportedEncodingException {
        StringBuffer sb = new StringBuffer("");
        // 地址键跟公共配置对齐后是 external-url.bdtp.dtp-file.service，属性类按该结构嵌套绑定
        sb.append(this.urlProperties.getBdtp().getDtpFile().getService()).append("/common/file_upload?&overwrite=true&systemId=")
                .append(this.imageServerProperties.getSystemId()).append("&secret=").append(this.imageServerProperties.getSecret())
                .append("&key=").append(URLEncoder.encode(fileId,"UTF-8"));
        return sb.toString();
    }

    @Override
    public String initFileId(String fileName, String fileSuffix) {
        long time = System.currentTimeMillis();
        String randomStr = Double.toString(Math.random()).substring(2);
        String key = time + randomStr;
        if (key.length() > 30) {
            key = key.substring(0, 30);
        } else {
            int middle = 30 - key.length();
            for (int i = 0; i < middle; i++) {
                key = key + "1";
            }
        }

        key += (fileName) + '.' + (fileSuffix);
        return key;
    }


}
