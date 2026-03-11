package com.homework.backend.service.impl;

import com.homework.backend.dto.Result;
import com.homework.backend.mapper.HomeworkMapper;
import com.homework.backend.mapper.SubmissionMapper;
import com.homework.backend.mapper.UserMapper;
import com.homework.backend.mapper.CourseMapper;
import com.homework.backend.service.StatisticsService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;

/**
 * 统计服务实现类
 */
@Service
public class StatisticsServiceImpl implements StatisticsService {
    
    private static final Logger log = LoggerFactory.getLogger(StatisticsServiceImpl.class);
    
    @Autowired
    private UserMapper userMapper;
    
    @Autowired
    private CourseMapper courseMapper;
    
    @Autowired
    private HomeworkMapper homeworkMapper;
    
    @Autowired
    private SubmissionMapper submissionMapper;
    
    @Override
    public Result<Map<String, Object>> getDashboardData() {
        log.info("获取仪表盘数据");
        
        Map<String, Object> data = new HashMap<>();
        
        data.put("userCount", userMapper.countAll());
        data.put("courseCount", courseMapper.countAll());
        data.put("homeworkCount", homeworkMapper.countAll());
        data.put("submissionCount", submissionMapper.countAll());
        data.put("avgScore", submissionMapper.calculateAvgScore());
        data.put("userRoleCount", userMapper.countByRole());
        data.put("homeworkStatusCount", homeworkMapper.countByStatus());
        data.put("submissionStatusCount", submissionMapper.countByStatus());
        data.put("scoreDistribution", submissionMapper.scoreDistribution());
        
        List<Map<String, Object>> trend = new ArrayList<>();
        String[] months = {"1月", "2月", "3月", "4月", "5月", "6月"};
        Random random = new Random();
        for (String month : months) {
            Map<String, Object> item = new HashMap<>();
            item.put("month", month);
            item.put("count", random.nextInt(100) + 50);
            trend.add(item);
        }
        data.put("submissionTrend", trend);
        
        return Result.success(data);
    }
    
    @Override
    public Result<List<Map<String, Object>>> getScoreDistribution() {
        List<Map<String, Object>> distribution = submissionMapper.scoreDistribution();
        return Result.success(distribution);
    }
    
    @Override
    public Result<List<Map<String, Object>>> getSubmissionTrend() {
        List<Map<String, Object>> trend = new ArrayList<>();
        String[] months = {"1月", "2月", "3月", "4月", "5月", "6月", "7月", "8月", "9月", "10月", "11月", "12月"};
        Random random = new Random();
        for (String month : months) {
            Map<String, Object> item = new HashMap<>();
            item.put("month", month);
            item.put("count", random.nextInt(100) + 50);
            trend.add(item);
        }
        return Result.success(trend);
    }
}
