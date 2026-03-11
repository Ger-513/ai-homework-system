package com.homework.backend.mapper;

import com.homework.backend.entity.Course;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 课程数据访问层
 * 处理课程相关的数据库操作
 */
@Mapper
public interface CourseMapper {
    
    /**
     * 根据ID查询课程
     * @param id 课程ID
     * @return 课程对象
     */
    Course selectById(@Param("id") Long id);
    
    /**
     * 分页查询课程列表
     * @param keyword 关键词
     * @param teacherId 教师ID
     * @param offset 偏移量
     * @param pageSize 每页数量
     * @return 课程列表
     */
    List<Course> selectList(@Param("keyword") String keyword, @Param("teacherId") Long teacherId,
                            @Param("offset") Integer offset, @Param("pageSize") Integer pageSize);
    
    /**
     * 统计课程总数
     * @param keyword 关键词
     * @param teacherId 教师ID
     * @return 总数
     */
    Long countList(@Param("keyword") String keyword, @Param("teacherId") Long teacherId);
    
    /**
     * 查询所有课程
     * @return 课程列表
     */
    List<Course> selectAll();
    
    /**
     * 查询教师的课程列表
     * @param teacherId 教师ID
     * @return 课程列表
     */
    List<Course> selectByTeacherId(@Param("teacherId") Long teacherId);
    
    /**
     * 插入课程
     * @param course 课程对象
     * @return 影响行数
     */
    int insert(Course course);
    
    /**
     * 更新课程
     * @param course 课程对象
     * @return 影响行数
     */
    int update(Course course);
    
    /**
     * 删除课程
     * @param id 课程ID
     * @return 影响行数
     */
    int delete(@Param("id") Long id);
    
    /**
     * 统计课程总数
     * @return 总数
     */
    Long countAll();
}
