package com.persagy.apccontrol.basic.service;

import java.io.InputStream;

public interface FileService {

    /**
     * 上传文件
     * @param is
     * @param fileId
     * @return
     * @throws Exception
     */
    String uploadFileToImageService(InputStream is, String fileId) throws Exception;

    /**
     * 获取文件id
     * @param fileName
     * @param fileSuffix
     * @return
     */
    String initFileId(String fileName, String fileSuffix);
}
