package com.homework.backend.service.impl;

import com.homework.backend.dto.PageDTO;
import com.homework.backend.dto.Result;
import com.homework.backend.entity.Homework;
import com.homework.backend.exception.BusinessException;
import com.homework.backend.mapper.HomeworkMapper;
import com.homework.backend.service.HomeworkService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 作业服务实现类
 */
@Service
public class HomeworkServiceImpl implements HomeworkService {
    
    private static final Logger log = LoggerFactory.getLogger(HomeworkServiceImpl.class);
    
    @Autowired
    private HomeworkMapper homeworkMapper;
    
    @Override
    public Result<Homework> getById(Long id) {
        Homework homework = homeworkMapper.selectById(id);
        if (homework == null) {
            throw new BusinessException("作业不存在");
        }
        return Result.success(homework);
    }
    
    @Override
    public Result<List<Homework>> getList(PageDTO pageDTO) {
        int offset = (pageDTO.getPageNum() - 1) * pageDTO.getPageSize();
        List<Homework> homeworks = homeworkMapper.selectList(pageDTO.getKeyword(), pageDTO.getCourseId(), 
                pageDTO.getTeacherId(), pageDTO.getStatus(), offset, pageDTO.getPageSize());
        Long total = homeworkMapper.countList(pageDTO.getKeyword(), pageDTO.getCourseId(), 
                pageDTO.getTeacherId(), pageDTO.getStatus());
        return Result.success(homeworks, total);
    }
    
    @Override
    public Result<List<Homework>> getByStudentId(PageDTO pageDTO) {
        int offset = (pageDTO.getPageNum() - 1) * pageDTO.getPageSize();
        List<Homework> homeworks = homeworkMapper.selectByStudentId(pageDTO.getStudentId(), 
                pageDTO.getCourseId(), offset, pageDTO.getPageSize());
        return Result.success(homeworks);
    }
    
    @Override
    public Result<Void> add(Homework homework) {
        log.info("添加作业: {}", homework.getTitle());
        homework.setStatus(1);
        if (homework.getStartTime() == null) {
            homework.setStartTime(LocalDateTime.now());
        }
        homeworkMapper.insert(homework);
        log.info("添加作业成功: {}", homework.getTitle());
        return Result.success();
    }
    
    @Override
    public Result<Void> update(Homework homework) {
        log.info("更新作业: {}", homework.getId());
        Homework existHomework = homeworkMapper.selectById(homework.getId());
        if (existHomework == null) {
            throw new BusinessException("作业不存在");
        }
        homeworkMapper.update(homework);
        log.info("更新作业成功: {}", homework.getId());
        return Result.success();
    }
    
    @Override
    public Result<Void> delete(Long id) {
        log.info("删除作业: {}", id);
        homeworkMapper.delete(id);
        log.info("删除作业成功: {}", id);
        return Result.success();
    }
}
