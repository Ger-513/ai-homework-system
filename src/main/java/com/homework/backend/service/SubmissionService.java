package com.homework.backend.service;

import com.homework.backend.dto.PageDTO;
import com.homework.backend.dto.Result;
import com.homework.backend.entity.Submission;

import java.util.List;
import java.util.Map;

/**
 * 作业提交服务接口
 */
public interface SubmissionService {
    
    Result<Submission> getById(Long id);
    
    Result<List<Submission>> getList(PageDTO pageDTO);
    
    Result<Void> submit(Submission submission);
    
    Result<Void> grade(Long id, Integer score, String feedback);
    
    Result<Void> aiGrade(Long id);
    
    Result<Map<String, Object>> getStatistics();
}
