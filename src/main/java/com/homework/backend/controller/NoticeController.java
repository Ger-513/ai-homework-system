package com.homework.backend.controller;

import com.homework.backend.dto.PageDTO;
import com.homework.backend.dto.Result;
import com.homework.backend.entity.Notice;
import com.homework.backend.service.NoticeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 公告控制器
 * 处理公告管理相关请求
 */
@Tag(name = "公告管理", description = "公告管理相关接口")
@RestController
@RequestMapping("/api/notice")
public class NoticeController {
    
    @Autowired
    private NoticeService noticeService;
    
    /**
     * 分页查询公告列表
     */
    @Operation(summary = "分页查询公告", description = "分页查询公告列表")
    @GetMapping("/list")
    public Result<List<Notice>> getNoticeList(PageDTO pageDTO) {
        return noticeService.getList(pageDTO);
    }
    
    /**
     * 获取最新公告
     */
    @Operation(summary = "获取最新公告", description = "获取最新公告列表")
    @GetMapping("/latest")
    public Result<List<Notice>> getLatestNotices(@RequestParam(defaultValue = "5") Integer limit) {
        return noticeService.getLatest(limit);
    }
    
    /**
     * 获取公告详情
     */
    @Operation(summary = "获取公告详情", description = "根据ID获取公告详情")
    @GetMapping("/{id}")
    public Result<Notice> getNoticeById(@PathVariable Long id) {
        return noticeService.getById(id);
    }
    
    /**
     * 添加公告
     */
    @Operation(summary = "添加公告", description = "添加新公告")
    @PostMapping
    public Result<Void> addNotice(@RequestBody Notice notice, HttpServletRequest request) {
        Long publisherId = (Long) request.getAttribute("userId");
        notice.setPublisherId(publisherId);
        return noticeService.add(notice);
    }
    
    /**
     * 更新公告
     */
    @Operation(summary = "更新公告", description = "更新公告信息")
    @PutMapping
    public Result<Void> updateNotice(@RequestBody Notice notice) {
        return noticeService.update(notice);
    }
    
    /**
     * 删除公告
     */
    @Operation(summary = "删除公告", description = "删除指定公告")
    @DeleteMapping("/{id}")
    public Result<Void> deleteNotice(@PathVariable Long id) {
        return noticeService.delete(id);
    }
}
