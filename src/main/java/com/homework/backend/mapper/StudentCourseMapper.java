package com.homework.backend.mapper;

import com.homework.backend.entity.StudentCourse;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 学生课程关联数据访问层
 * 处理学生选课相关的数据库操作
 */
@Mapper
public interface StudentCourseMapper {
    
    /**
     * 根据ID查询选课记录
     * @param id 记录ID
     * @return 选课记录
     */
    StudentCourse selectById(@Param("id") Long id);
    
    /**
     * 查询学生的选课列表
     * @param studentId 学生ID
     * @return 选课列表
     */
    List<StudentCourse> selectByStudentId(@Param("studentId") Long studentId);
    
    /**
     * 查询课程的选课学生列表
     * @param courseId 课程ID
     * @return 选课列表
     */
    List<StudentCourse> selectByCourseId(@Param("courseId") Long courseId);
    
    /**
     * 检查学生是否已选课
     * @param studentId 学生ID
     * @param courseId 课程ID
     * @return 选课记录
     */
    StudentCourse selectByStudentAndCourse(@Param("studentId") Long studentId, @Param("courseId") Long courseId);
    
    /**
     * 插入选课记录
     * @param studentCourse 选课记录
     * @return 影响行数
     */
    int insert(StudentCourse studentCourse);
    
    /**
     * 删除选课记录
     * @param id 记录ID
     * @return 影响行数
     */
    int delete(@Param("id") Long id);
    
    /**
     * 根据学生ID和课程ID删除选课记录
     * @param studentId 学生ID
     * @param courseId 课程ID
     * @return 影响行数
     */
    int deleteByStudentAndCourse(@Param("studentId") Long studentId, @Param("courseId") Long courseId);
}
