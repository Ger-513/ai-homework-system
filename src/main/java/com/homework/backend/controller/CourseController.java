package com.homework.backend.controller;

import com.homework.backend.dto.PageDTO;
import com.homework.backend.dto.Result;
import com.homework.backend.entity.Course;
import com.homework.backend.service.CourseService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 课程控制器
 * 处理课程管理相关请求
 */
@Tag(name = "课程管理", description = "课程管理相关接口")
@RestController
@RequestMapping("/api/course")
public class CourseController {
    
    @Autowired
    private CourseService courseService;
    
    /**
     * 分页查询课程列表
     */
    @Operation(summary = "分页查询课程", description = "分页查询课程列表")
    @GetMapping("/list")
    public Result<List<Course>> getCourseList(PageDTO pageDTO) {
        return courseService.getList(pageDTO);
    }
    
    /**
     * 获取所有课程
     */
    @Operation(summary = "获取所有课程", description = "获取所有启用的课程")
    @GetMapping("/all")
    public Result<List<Course>> getAllCourses() {
        return courseService.getAll();
    }
    
    /**
     * 获取教师的课程
     */
    @Operation(summary = "获取教师课程", description = "获取指定教师的课程列表")
    @GetMapping("/teacher")
    public Result<List<Course>> getTeacherCourses(HttpServletRequest request) {
        Long teacherId = (Long) request.getAttribute("userId");
        return courseService.getByTeacherId(teacherId);
    }
    
    /**
     * 获取课程详情
     */
    @Operation(summary = "获取课程详情", description = "根据ID获取课程详情")
    @GetMapping("/{id}")
    public Result<Course> getCourseById(@PathVariable Long id) {
        return courseService.getById(id);
    }
    
    /**
     * 添加课程
     */
    @Operation(summary = "添加课程", description = "添加新课程")
    @PostMapping
    public Result<Void> addCourse(@RequestBody Course course, HttpServletRequest request) {
        Long teacherId = (Long) request.getAttribute("userId");
        course.setTeacherId(teacherId);
        return courseService.add(course);
    }
    
    /**
     * 更新课程
     */
    @Operation(summary = "更新课程", description = "更新课程信息")
    @PutMapping
    public Result<Void> updateCourse(@RequestBody Course course) {
        return courseService.update(course);
    }
    
    /**
     * 删除课程
     */
    @Operation(summary = "删除课程", description = "删除指定课程")
    @DeleteMapping("/{id}")
    public Result<Void> deleteCourse(@PathVariable Long id) {
        return courseService.delete(id);
    }
}
