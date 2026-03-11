package com.homework.backend;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * 智能作业批改系统主启动类
 * 负责启动SpringBoot应用程序
 */
@SpringBootApplication
@MapperScan("com.homework.backend.mapper")
public class BackendApplication {

    public static void main(String[] args) {
        SpringApplication.run(BackendApplication.class, args);
        System.out.println("========================================");
        System.out.println("智能作业批改系统启动成功！");
        System.out.println("后端地址: http://localhost:8082");
        System.out.println("API文档: http://localhost:8081/swagger-ui.html");
        System.out.println("========================================");
    }
}
