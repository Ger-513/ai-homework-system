package com.homework.backend.controller;

import com.homework.backend.dto.Result;
import com.homework.backend.service.StatisticsService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * 统计控制器
 * 处理统计数据相关请求
 */
@Tag(name = "统计分析", description = "统计分析相关接口")
@RestController
@RequestMapping("/api/statistics")
public class StatisticsController {
    
    @Autowired
    private StatisticsService statisticsService;
    
    /**
     * 获取仪表盘数据
     */
    @Operation(summary = "获取仪表盘数据", description = "获取首页仪表盘统计数据")
    @GetMapping("/dashboard")
    public Result<Map<String, Object>> getDashboardData() {
        return statisticsService.getDashboardData();
    }
    
    /**
     * 获取分数分布
     */
    @Operation(summary = "获取分数分布", description = "获取成绩分数分布统计")
    @GetMapping("/score-distribution")
    public Result<List<Map<String, Object>>> getScoreDistribution() {
        return statisticsService.getScoreDistribution();
    }
    
    /**
     * 获取提交趋势
     */
    @Operation(summary = "获取提交趋势", description = "获取作业提交趋势统计")
    @GetMapping("/submission-trend")
    public Result<List<Map<String, Object>>> getSubmissionTrend() {
        return statisticsService.getSubmissionTrend();
    }
}
