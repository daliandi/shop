package com.ecommerce.util;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

/**
 * PasswordGenerator - 密码生成工具
 * 
 * 功能：生成BCrypt加密的密码hash
 * 使用：运行此类的main方法生成密码hash
 */
public class PasswordGenerator {
    
    public static void main(String[] args) {
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        
        // 生成测试密码的hash
        String adminPassword = encoder.encode("admin123");
        String userPassword = encoder.encode("user123");
        
        System.out.println("========================================");
        System.out.println("BCrypt Password Hash Generator");
        System.out.println("========================================");
        System.out.println("admin123 hash: " + adminPassword);
        System.out.println("user123 hash: " + userPassword);
        System.out.println("========================================");
        System.out.println("请将上述hash值更新到schema.sql中");
        System.out.println("========================================");
        
        // 验证hash是否正确
        System.out.println("\n验证测试:");
        System.out.println("admin123 matches: " + encoder.matches("admin123", adminPassword));
        System.out.println("user123 matches: " + encoder.matches("user123", userPassword));
    }
}