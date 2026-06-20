package com.ecommerce;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * EcommerceApplication - 电商平台启动类
 * 
 * 功能：Spring Boot应用入口，启动电商平台后端服务
 * 注解：@SpringBootApplication开启自动配置
 * 扫描：@MapperScan扫描mapper包
 */
@SpringBootApplication
@MapperScan("com.ecommerce.mapper")
public class EcommerceApplication {

    public static void main(String[] args) {
        SpringApplication.run(EcommerceApplication.class, args);
        System.out.println("========================================");
        System.out.println("电商平台后端服务已启动");
        System.out.println("访问地址: http://localhost:8080");
        System.out.println("========================================");
    }
}