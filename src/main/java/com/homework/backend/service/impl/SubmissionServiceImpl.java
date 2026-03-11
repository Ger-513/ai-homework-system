package com.homework.backend.service.impl;

import com.homework.backend.dto.PageDTO;
import com.homework.backend.dto.Result;
import com.homework.backend.entity.Homework;
import com.homework.backend.entity.Submission;
import com.homework.backend.exception.BusinessException;
import com.homework.backend.mapper.HomeworkMapper;
import com.homework.backend.mapper.SubmissionMapper;
import com.homework.backend.service.SubmissionService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 作业提交服务实现类
 */
@Service
public class SubmissionServiceImpl implements SubmissionService {
    
    private static final Logger log = LoggerFactory.getLogger(SubmissionServiceImpl.class);
    
    @Autowired
    private SubmissionMapper submissionMapper;
    
    @Autowired
    private HomeworkMapper homeworkMapper;
    
    @Override
    public Result<Submission> getById(Long id) {
        Submission submission = submissionMapper.selectById(id);
        if (submission == null) {
            throw new BusinessException("提交记录不存在");
        }
        return Result.success(submission);
    }
    
    @Override
    public Result<List<Submission>> getList(PageDTO pageDTO) {
        int offset = (pageDTO.getPageNum() - 1) * pageDTO.getPageSize();
        List<Submission> submissions = submissionMapper.selectList(pageDTO.getHomeworkId(), 
                pageDTO.getStudentId(), pageDTO.getStatus(), offset, pageDTO.getPageSize());
        Long total = submissionMapper.countList(pageDTO.getHomeworkId(), 
                pageDTO.getStudentId(), pageDTO.getStatus());
        return Result.success(submissions, total);
    }
    
    @Override
    public Result<Void> submit(Submission submission) {
        log.info("提交作业: 作业ID={}, 学生ID={}", submission.getHomeworkId(), submission.getStudentId());
        
        Submission existSubmission = submissionMapper.selectByHomeworkAndStudent(
                submission.getHomeworkId(), submission.getStudentId());
        if (existSubmission != null) {
            throw new BusinessException("已提交过该作业");
        }
        
        submission.setStatus(0);
        submissionMapper.insert(submission);
        
        log.info("提交作业成功: 作业ID={}, 学生ID={}", submission.getHomeworkId(), submission.getStudentId());
        return Result.success();
    }
    
    @Override
    public Result<Void> grade(Long id, Integer score, String feedback) {
        log.info("批改作业: 提交ID={}, 分数={}", id, score);
        
        Submission submission = submissionMapper.selectById(id);
        if (submission == null) {
            throw new BusinessException("提交记录不存在");
        }
        
        submission.setScore(score);
        submission.setFeedback(feedback);
        submission.setStatus(1);
        submission.setGradeTime(LocalDateTime.now());
        submissionMapper.update(submission);
        
        log.info("批改作业成功: 提交ID={}", id);
        return Result.success();
    }
    
    @Override
    public Result<Void> aiGrade(Long id) {
        log.info("AI批改作业: 提交ID={}", id);
        
        Submission submission = submissionMapper.selectById(id);
        if (submission == null) {
            throw new BusinessException("提交记录不存在");
        }
        
        Homework homework = homeworkMapper.selectById(submission.getHomeworkId());
        if (homework == null) {
            throw new BusinessException("作业不存在");
        }
        
        int score = calculateAiScore(submission.getContent(), homework.getAnswerKey());
        String feedback = generateAiFeedback(score, submission.getContent());
        
        submission.setScore(score);
        submission.setFeedback(feedback);
        submission.setAiAnalysis("AI智能分析: 答案完整度" + (score > 80 ? "较高" : score > 60 ? "一般" : "较低"));
        submission.setStatus(1);
        submission.setGradeTime(LocalDateTime.now());
        submissionMapper.update(submission);
        
        log.info("AI批改作业成功: 提交ID={}, 分数={}", id, score);
        return Result.success();
    }
    
    private int calculateAiScore(String content, String answerKey) {
        if (content == null || content.isEmpty()) return 0;
        if (answerKey == null || answerKey.isEmpty()) return 70;
        
        int commonChars = 0;
        for (char c : answerKey.toCharArray()) {
            if (content.indexOf(c) >= 0) {
                commonChars++;
            }
        }
        double similarity = (double) commonChars / answerKey.length();
        return (int) (similarity * 100);
    }
    
    private String generateAiFeedback(int score, String content) {
        if (score >= 90) {
            return "优秀！答案准确完整，表述清晰。";
        } else if (score >= 80) {
            return "良好！答案基本正确，有少量细节需要补充。";
        } else if (score >= 70) {
            return "中等！答案基本正确，但部分内容需要完善。";
        } else if (score >= 60) {
            return "及格！答案存在一定问题，建议复习相关知识点。";
        } else {
            return "不及格！答案存在较多问题，请认真复习后重新作答。";
        }
    }
    
    @Override
    public Result<Map<String, Object>> getStatistics() {
        Map<String, Object> stats = new HashMap<>();
        stats.put("total", submissionMapper.countAll());
        stats.put("avgScore", submissionMapper.calculateAvgScore());
        stats.put("statusCount", submissionMapper.countByStatus());
        stats.put("scoreDistribution", submissionMapper.scoreDistribution());
        return Result.success(stats);
    }
}
