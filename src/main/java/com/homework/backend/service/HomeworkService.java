package com.homework.backend.service;

import com.homework.backend.dto.PageDTO;
import com.homework.backend.dto.Result;
import com.homework.backend.entity.Homework;

import java.util.List;

/**
 * 作业服务接口
 */
public interface HomeworkService {
    
    Result<Homework> getById(Long id);
    
    Result<List<Homework>> getList(PageDTO pageDTO);
    
    Result<List<Homework>> getByStudentId(PageDTO pageDTO);
    
    Result<Void> add(Homework homework);
    
    Result<Void> update(Homework homework);
    
    Result<Void> delete(Long id);
}
