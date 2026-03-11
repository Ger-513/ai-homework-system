package com.homework.backend.utils;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

/**
 * 文件上传工具类
 * 处理文件上传和存储
 */
@Component
public class FileUploadUtils {
    
    private static final Logger log = LoggerFactory.getLogger(FileUploadUtils.class);
    
    @Value("${file.upload-path}")
    private String uploadPath;
    
    /**
     * 上传文件
     * @param file 上传的文件
     * @param directory 存储子目录
     * @return 文件相对路径
     */
    public String uploadFile(MultipartFile file, String directory) {
        if (file == null || file.isEmpty()) {
            return null;
        }
        
        String originalFilename = file.getOriginalFilename();
        String extension = originalFilename != null && originalFilename.contains(".") 
                ? originalFilename.substring(originalFilename.lastIndexOf(".")) 
                : "";
        
        String datePath = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy/MM/dd"));
        String fileName = UUID.randomUUID().toString().replace("-", "") + extension;
        String relativePath = directory + "/" + datePath + "/" + fileName;
        
        File destFile = new File(uploadPath + relativePath);
        
        if (!destFile.getParentFile().exists()) {
            destFile.getParentFile().mkdirs();
        }
        
        try {
            file.transferTo(destFile);
            log.info("文件上传成功: {}", relativePath);
            return relativePath;
        } catch (IOException e) {
            log.error("文件上传失败: {}", e.getMessage());
            throw new RuntimeException("文件上传失败");
        }
    }
    
    /**
     * 删除文件
     * @param relativePath 文件相对路径
     * @return 是否删除成功
     */
    public boolean deleteFile(String relativePath) {
        if (relativePath == null || relativePath.isEmpty()) {
            return false;
        }
        
        File file = new File(uploadPath + relativePath);
        if (file.exists()) {
            boolean deleted = file.delete();
            if (deleted) {
                log.info("文件删除成功: {}", relativePath);
            } else {
                log.warn("文件删除失败: {}", relativePath);
            }
            return deleted;
        }
        return false;
    }
    
    /**
     * 获取文件的完整路径
     * @param relativePath 文件相对路径
     * @return 完整路径
     */
    public String getFullPath(String relativePath) {
        return uploadPath + relativePath;
    }
}
