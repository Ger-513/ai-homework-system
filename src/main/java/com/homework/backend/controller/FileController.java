package com.homework.backend.controller;

import com.homework.backend.dto.Result;
import com.homework.backend.utils.FileUploadUtils;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

/**
 * 文件上传控制器
 * 处理文件上传相关请求
 */
@Tag(name = "文件管理", description = "文件上传相关接口")
@RestController
@RequestMapping("/api/file")
public class FileController {
    
    @Autowired
    private FileUploadUtils fileUploadUtils;
    
    /**
     * 上传文件
     */
    @Operation(summary = "上传文件", description = "通用文件上传接口")
    @PostMapping("/upload")
    public Result<String> uploadFile(@RequestParam("file") MultipartFile file, 
                                     @RequestParam(defaultValue = "common") String type) {
        String path = fileUploadUtils.uploadFile(file, type);
        return Result.success(path);
    }
    
    /**
     * 上传图片
     */
    @Operation(summary = "上传图片", description = "上传图片文件")
    @PostMapping("/upload/image")
    public Result<String> uploadImage(@RequestParam("file") MultipartFile file) {
        String path = fileUploadUtils.uploadFile(file, "image");
        return Result.success(path);
    }
    
    /**
     * 上传作业附件
     */
    @Operation(summary = "上传作业附件", description = "上传作业附件文件")
    @PostMapping("/upload/homework")
    public Result<String> uploadHomework(@RequestParam("file") MultipartFile file) {
        String path = fileUploadUtils.uploadFile(file, "homework");
        return Result.success(path);
    }
}
