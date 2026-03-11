package com.homework.backend.controller;

import com.homework.backend.dto.PageDTO;
import com.homework.backend.dto.Result;
import com.homework.backend.entity.Homework;
import com.homework.backend.service.HomeworkService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 作业控制器
 * 处理作业管理相关请求
 */
@Tag(name = "作业管理", description = "作业管理相关接口")
@RestController
@RequestMapping("/api/homework")
public class HomeworkController {
    
    @Autowired
    private HomeworkService homeworkService;
    
    /**
     * 分页查询作业列表
     */
    @Operation(summary = "分页查询作业", description = "分页查询作业列表")
    @GetMapping("/list")
    public Result<List<Homework>> getHomeworkList(PageDTO pageDTO) {
        return homeworkService.getList(pageDTO);
    }
    
    /**
     * 获取学生的作业列表
     */
    @Operation(summary = "获取学生作业", description = "获取学生的作业列表")
    @GetMapping("/student")
    public Result<List<Homework>> getStudentHomework(PageDTO pageDTO, HttpServletRequest request) {
        Long studentId = (Long) request.getAttribute("userId");
        pageDTO.setStudentId(studentId);
        return homeworkService.getByStudentId(pageDTO);
    }
    
    /**
     * 获取教师的作业列表
     */
    @Operation(summary = "获取教师作业", description = "获取教师发布的作业列表")
    @GetMapping("/teacher")
    public Result<List<Homework>> getTeacherHomework(PageDTO pageDTO, HttpServletRequest request) {
        Long teacherId = (Long) request.getAttribute("userId");
        pageDTO.setTeacherId(teacherId);
        return homeworkService.getList(pageDTO);
    }
    
    /**
     * 获取作业详情
     */
    @Operation(summary = "获取作业详情", description = "根据ID获取作业详情")
    @GetMapping("/{id}")
    public Result<Homework> getHomeworkById(@PathVariable Long id) {
        return homeworkService.getById(id);
    }
    
    /**
     * 添加作业
     */
    @Operation(summary = "添加作业", description = "添加新作业")
    @PostMapping
    public Result<Void> addHomework(@RequestBody Homework homework, HttpServletRequest request) {
        Long teacherId = (Long) request.getAttribute("userId");
        homework.setTeacherId(teacherId);
        return homeworkService.add(homework);
    }
    
    /**
     * 更新作业
     */
    @Operation(summary = "更新作业", description = "更新作业信息")
    @PutMapping
    public Result<Void> updateHomework(@RequestBody Homework homework) {
        return homeworkService.update(homework);
    }
    
    /**
     * 删除作业
     */
    @Operation(summary = "删除作业", description = "删除指定作业")
    @DeleteMapping("/{id}")
    public Result<Void> deleteHomework(@PathVariable Long id) {
        return homeworkService.delete(id);
    }
}
