package com.homework.backend.service;

import com.homework.backend.dto.Result;
import com.homework.backend.entity.StudentCourse;

import java.util.List;
import java.util.Map;

/**
 * 统计服务接口
 */
public interface StatisticsService {
    
    Result<Map<String, Object>> getDashboardData();
    
    Result<List<Map<String, Object>>> getScoreDistribution();
    
    Result<List<Map<String, Object>>> getSubmissionTrend();
}
