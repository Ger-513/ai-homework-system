package com.homework.backend.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import java.time.LocalDateTime;

/**
 * 课程实体类
 * 存储课程基本信息
 */
@Data
public class Course {
    private Long id;
    private String courseName;
    private String courseCode;
    private String description;
    private Long teacherId;
    private String teacherName;
    private Integer status;
    
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;
    
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime updateTime;
}
