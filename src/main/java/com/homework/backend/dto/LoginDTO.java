package com.homework.backend.dto;

import lombok.Data;

/**
 * 登录请求DTO
 * 接收用户登录信息
 */
@Data
public class LoginDTO {
    private String username;
    private String password;
}
