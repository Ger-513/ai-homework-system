package com.homework.backend.controller;

import com.homework.backend.dto.PageDTO;
import com.homework.backend.dto.Result;
import com.homework.backend.entity.Submission;
import com.homework.backend.service.SubmissionService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * 作业提交控制器
 * 处理作业提交相关请求
 */
@Tag(name = "作业提交管理", description = "作业提交相关接口")
@RestController
@RequestMapping("/api/submission")
public class SubmissionController {
    
    @Autowired
    private SubmissionService submissionService;
    
    /**
     * 分页查询提交列表
     */
    @Operation(summary = "分页查询提交", description = "分页查询作业提交列表")
    @GetMapping("/list")
    public Result<List<Submission>> getSubmissionList(PageDTO pageDTO) {
        return submissionService.getList(pageDTO);
    }
    
    /**
     * 获取学生的提交列表
     */
    @Operation(summary = "获取学生提交", description = "获取学生的作业提交列表")
    @GetMapping("/student")
    public Result<List<Submission>> getStudentSubmissions(PageDTO pageDTO, HttpServletRequest request) {
        Long studentId = (Long) request.getAttribute("userId");
        pageDTO.setStudentId(studentId);
        return submissionService.getList(pageDTO);
    }
    
    /**
     * 获取提交详情
     */
    @Operation(summary = "获取提交详情", description = "根据ID获取提交详情")
    @GetMapping("/{id}")
    public Result<Submission> getSubmissionById(@PathVariable Long id) {
        return submissionService.getById(id);
    }
    
    /**
     * 提交作业
     */
    @Operation(summary = "提交作业", description = "学生提交作业")
    @PostMapping
    public Result<Void> submitHomework(@RequestBody Submission submission, HttpServletRequest request) {
        Long studentId = (Long) request.getAttribute("userId");
        submission.setStudentId(studentId);
        return submissionService.submit(submission);
    }
    
    /**
     * 批改作业
     */
    @Operation(summary = "批改作业", description = "教师批改作业")
    @PostMapping("/grade/{id}")
    public Result<Void> gradeHomework(@PathVariable Long id, @RequestBody Map<String, Object> params) {
        Integer score = (Integer) params.get("score");
        String feedback = (String) params.get("feedback");
        return submissionService.grade(id, score, feedback);
    }
    
    /**
     * AI批改作业
     */
    @Operation(summary = "AI批改作业", description = "使用AI批改作业")
    @PostMapping("/ai-grade/{id}")
    public Result<Void> aiGradeHomework(@PathVariable Long id) {
        return submissionService.aiGrade(id);
    }
    
    /**
     * 获取统计数据
     */
    @Operation(summary = "获取统计数据", description = "获取作业提交统计数据")
    @GetMapping("/statistics")
    public Result<Map<String, Object>> getStatistics() {
        return submissionService.getStatistics();
    }
}
