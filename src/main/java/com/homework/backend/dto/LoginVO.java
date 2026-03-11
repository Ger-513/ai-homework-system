package com.homework.backend.dto;

import lombok.Data;

/**
 * 登录响应DTO
 * 返回登录成功后的用户信息和token
 */
@Data
public class LoginVO {
    private Long id;
    private String username;
    private String realName;
    private String avatar;
    private Integer role;
    private String token;
}
