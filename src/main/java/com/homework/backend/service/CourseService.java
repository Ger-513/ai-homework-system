package com.homework.backend.service;

import com.homework.backend.dto.PageDTO;
import com.homework.backend.dto.Result;
import com.homework.backend.entity.Course;

import java.util.List;

/**
 * 课程服务接口
 */
public interface CourseService {
    
    Result<Course> getById(Long id);
    
    Result<List<Course>> getList(PageDTO pageDTO);
    
    Result<List<Course>> getAll();
    
    Result<List<Course>> getByTeacherId(Long teacherId);
    
    Result<Void> add(Course course);
    
    Result<Void> update(Course course);
    
    Result<Void> delete(Long id);
}
