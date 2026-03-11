package com.homework.backend.mapper;

import com.homework.backend.entity.Submission;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 作业提交数据访问层
 * 处理作业提交相关的数据库操作
 */
@Mapper
public interface SubmissionMapper {
    
    /**
     * 根据ID查询提交记录
     * @param id 提交ID
     * @return 提交对象
     */
    Submission selectById(@Param("id") Long id);
    
    /**
     * 根据作业ID和学生ID查询提交记录
     * @param homeworkId 作业ID
     * @param studentId 学生ID
     * @return 提交对象
     */
    Submission selectByHomeworkAndStudent(@Param("homeworkId") Long homeworkId, @Param("studentId") Long studentId);
    
    /**
     * 分页查询提交列表
     * @param homeworkId 作业ID
     * @param studentId 学生ID
     * @param status 状态
     * @param offset 偏移量
     * @param pageSize 每页数量
     * @return 提交列表
     */
    List<Submission> selectList(@Param("homeworkId") Long homeworkId, @Param("studentId") Long studentId,
                                @Param("status") Integer status, @Param("offset") Integer offset, 
                                @Param("pageSize") Integer pageSize);
    
    /**
     * 统计提交总数
     * @param homeworkId 作业ID
     * @param studentId 学生ID
     * @param status 状态
     * @return 总数
     */
    Long countList(@Param("homeworkId") Long homeworkId, @Param("studentId") Long studentId,
                   @Param("status") Integer status);
    
    /**
     * 插入提交记录
     * @param submission 提交对象
     * @return 影响行数
     */
    int insert(Submission submission);
    
    /**
     * 更新提交记录
     * @param submission 提交对象
     * @return 影响行数
     */
    int update(Submission submission);
    
    /**
     * 删除提交记录
     * @param id 提交ID
     * @return 影响行数
     */
    int delete(@Param("id") Long id);
    
    /**
     * 统计提交总数
     * @return 总数
     */
    Long countAll();
    
    /**
     * 统计各状态提交数量
     * @return 统计结果
     */
    List<java.util.Map<String, Object>> countByStatus();
    
    /**
     * 计算平均分
     * @return 平均分
     */
    Double calculateAvgScore();
    
    /**
     * 统计分数分布
     * @return 分数分布
     */
    List<java.util.Map<String, Object>> scoreDistribution();
}
