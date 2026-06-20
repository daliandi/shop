package com.ecommerce.common;

import lombok.Data;

/**
 * Result - 统一响应结果类
 * 
 * 功能：封装API接口的统一响应格式
 * 格式：{ code, message, data }
 */
@Data
public class Result<T> {
    
    private Integer code;
    private String message;
    private T data;
    
    /**
     * 成功响应
     * @param data 数据
     * @return Result对象
     */
    public static <T> Result<T> success(T data) {
        Result<T> result = new Result<>();
        result.setCode(200);
        result.setMessage("操作成功");
        result.setData(data);
        return result;
    }
    
    /**
     * 成功响应（带消息）
     * @param message 消息
     * @param data 数据
     * @return Result对象
     */
    public static <T> Result<T> success(String message, T data) {
        Result<T> result = new Result<>();
        result.setCode(200);
        result.setMessage(message);
        result.setData(data);
        return result;
    }
    
    /**
     * 失败响应
     * @param code 错误码
     * @param message 错误消息
     * @return Result对象
     */
    public static <T> Result<T> error(Integer code, String message) {
        Result<T> result = new Result<>();
        result.setCode(code);
        result.setMessage(message);
        return result;
    }
    
    /**
     * 参数错误响应
     * @param message 错误消息
     * @return Result对象
     */
    public static <T> Result<T> badRequest(String message) {
        return error(400, message);
    }
    
    /**
     * 未授权响应
     * @param message 错误消息
     * @return Result对象
     */
    public static <T> Result<T> unauthorized(String message) {
        return error(401, message);
    }
    
    /**
     * 禁止访问响应
     * @param message 错误消息
     * @return Result对象
     */
    public static <T> Result<T> forbidden(String message) {
        return error(403, message);
    }
    
    /**
     * 资源不存在响应
     * @param message 错误消息
     * @return Result对象
     */
    public static <T> Result<T> notFound(String message) {
        return error(404, message);
    }
    
    /**
     * 服务器错误响应
     * @param message 错误消息
     * @return Result对象
     */
    public static <T> Result<T> serverError(String message) {
        return error(500, message);
    }
}