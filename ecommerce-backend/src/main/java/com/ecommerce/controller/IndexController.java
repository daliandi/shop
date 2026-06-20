package com.ecommerce.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * IndexController - 首页控制器
 * 
 * 功能：处理根路径请求，返回API信息
 */
@RestController
public class IndexController {

    /**
     * 根路径请求处理
     * 
     * @return API信息
     */
    @GetMapping("/")
    public String index() {
        return "{\"name\":\"电商平台API\",\"version\":\"1.0.0\",\"status\":\"running\",\"docs\":\"http://localhost:8081/swagger-ui.html\"}";
    }
}
