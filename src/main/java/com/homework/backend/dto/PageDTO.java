package com.homework.backend.dto;

import lombok.Data;

/**
 * 分页查询DTO
 * 用于接收分页查询参数
 */
@Data
public class PageDTO {
    private Integer pageNum = 1;
    private Integer pageSize = 10;
    private String keyword;
    private Integer status;
    private Long courseId;
    private Long teacherId;
    private Long studentId;
    private Long homeworkId;
}
