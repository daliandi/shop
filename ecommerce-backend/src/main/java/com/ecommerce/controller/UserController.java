package com.ecommerce.controller;

import com.ecommerce.common.Result;
import com.ecommerce.entity.User;
import com.ecommerce.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

/**
 * UserController - 用户控制器
 * 
 * 功能：处理用户登录、注册等请求
 * 注解：@RestController标记为REST控制器
 */
@RestController
@RequestMapping("/api/user")
public class UserController {
    
    @Autowired
    private UserService userService;
    
    /**
     * 用户登录
     * POST /api/user/login
     * @param username 用户名
     * @param password 密码
     * @return Token和用户信息
     */
    @PostMapping("/login")
    public Result<Map<String, Object>> login(@RequestParam String username, @RequestParam String password) {
        UserService.LoginResult loginResult = userService.login(username, password);
        
        if (loginResult == null) {
            return Result.error(401, "用户名或密码错误");
        }
        
        // 构造响应数据
        Map<String, Object> data = new HashMap<>();
        data.put("token", loginResult.getToken());
        
        Map<String, Object> userInfo = new HashMap<>();
        userInfo.put("id", loginResult.getUser().getId());
        userInfo.put("username", loginResult.getUser().getUsername());
        userInfo.put("email", loginResult.getUser().getEmail());
        userInfo.put("role", loginResult.getUser().getRole());
        data.put("user", userInfo);
        
        return Result.success("登录成功", data);
    }
    
    /**
     * 获取当前用户信息
     * GET /api/user/info
     * @param userId 用户ID（从请求属性获取）
     * @return 用户信息
     */
    @GetMapping("/info")
    public Result<User> getUserInfo(@RequestAttribute Long userId) {
        User user = userService.getUserById(userId);
        if (user == null) {
            return Result.notFound("用户不存在");
        }
        // 清除敏感信息
        user.setPassword(null);
        return Result.success(user);
    }
}