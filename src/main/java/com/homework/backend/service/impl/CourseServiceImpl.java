package com.homework.backend.service.impl;

import com.homework.backend.dto.PageDTO;
import com.homework.backend.dto.Result;
import com.homework.backend.entity.Course;
import com.homework.backend.exception.BusinessException;
import com.homework.backend.mapper.CourseMapper;
import com.homework.backend.service.CourseService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 课程服务实现类
 */
@Service
public class CourseServiceImpl implements CourseService {
    
    private static final Logger log = LoggerFactory.getLogger(CourseServiceImpl.class);
    
    @Autowired
    private CourseMapper courseMapper;
    
    @Override
    public Result<Course> getById(Long id) {
        Course course = courseMapper.selectById(id);
        if (course == null) {
            throw new BusinessException("课程不存在");
        }
        return Result.success(course);
    }
    
    @Override
    public Result<List<Course>> getList(PageDTO pageDTO) {
        int offset = (pageDTO.getPageNum() - 1) * pageDTO.getPageSize();
        List<Course> courses = courseMapper.selectList(pageDTO.getKeyword(), pageDTO.getTeacherId(), offset, pageDTO.getPageSize());
        Long total = courseMapper.countList(pageDTO.getKeyword(), pageDTO.getTeacherId());
        return Result.success(courses, total);
    }
    
    @Override
    public Result<List<Course>> getAll() {
        List<Course> courses = courseMapper.selectAll();
        return Result.success(courses);
    }
    
    @Override
    public Result<List<Course>> getByTeacherId(Long teacherId) {
        List<Course> courses = courseMapper.selectByTeacherId(teacherId);
        return Result.success(courses);
    }
    
    @Override
    public Result<Void> add(Course course) {
        log.info("添加课程: {}", course.getCourseName());
        course.setStatus(1);
        courseMapper.insert(course);
        log.info("添加课程成功: {}", course.getCourseName());
        return Result.success();
    }
    
    @Override
    public Result<Void> update(Course course) {
        log.info("更新课程: {}", course.getId());
        Course existCourse = courseMapper.selectById(course.getId());
        if (existCourse == null) {
            throw new BusinessException("课程不存在");
        }
        courseMapper.update(course);
        log.info("更新课程成功: {}", course.getId());
        return Result.success();
    }
    
    @Override
    public Result<Void> delete(Long id) {
        log.info("删除课程: {}", id);
        courseMapper.delete(id);
        log.info("删除课程成功: {}", id);
        return Result.success();
    }
}
