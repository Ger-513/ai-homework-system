package com.homework.backend.mapper;

import com.homework.backend.entity.Homework;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 作业数据访问层
 * 处理作业相关的数据库操作
 */
@Mapper
public interface HomeworkMapper {
    
    /**
     * 根据ID查询作业
     * @param id 作业ID
     * @return 作业对象
     */
    Homework selectById(@Param("id") Long id);
    
    /**
     * 分页查询作业列表
     * @param keyword 关键词
     * @param courseId 课程ID
     * @param teacherId 教师ID
     * @param status 状态
     * @param offset 偏移量
     * @param pageSize 每页数量
     * @return 作业列表
     */
    List<Homework> selectList(@Param("keyword") String keyword, @Param("courseId") Long courseId,
                              @Param("teacherId") Long teacherId, @Param("status") Integer status,
                              @Param("offset") Integer offset, @Param("pageSize") Integer pageSize);
    
    /**
     * 统计作业总数
     * @param keyword 关键词
     * @param courseId 课程ID
     * @param teacherId 教师ID
     * @param status 状态
     * @return 总数
     */
    Long countList(@Param("keyword") String keyword, @Param("courseId") Long courseId,
                   @Param("teacherId") Long teacherId, @Param("status") Integer status);
    
    /**
     * 查询学生的作业列表
     * @param studentId 学生ID
     * @param courseId 课程ID
     * @param offset 偏移量
     * @param pageSize 每页数量
     * @return 作业列表
     */
    List<Homework> selectByStudentId(@Param("studentId") Long studentId, @Param("courseId") Long courseId,
                                     @Param("offset") Integer offset, @Param("pageSize") Integer pageSize);
    
    /**
     * 插入作业
     * @param homework 作业对象
     * @return 影响行数
     */
    int insert(Homework homework);
    
    /**
     * 更新作业
     * @param homework 作业对象
     * @return 影响行数
     */
    int update(Homework homework);
    
    /**
     * 删除作业
     * @param id 作业ID
     * @return 影响行数
     */
    int delete(@Param("id") Long id);
    
    /**
     * 统计作业总数
     * @return 总数
     */
    Long countAll();
    
    /**
     * 统计各状态作业数量
     * @return 统计结果
     */
    List<java.util.Map<String, Object>> countByStatus();
}
