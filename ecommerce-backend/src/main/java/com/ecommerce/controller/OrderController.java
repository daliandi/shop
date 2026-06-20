package com.ecommerce.controller;

import com.ecommerce.common.PageResult;
import com.ecommerce.common.Result;
import com.ecommerce.entity.Order;
import com.ecommerce.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * OrderController - 订单控制器
 * 
 * 功能：处理订单CRUD操作请求
 * 注解：@RestController标记为REST控制器
 */
@RestController
@RequestMapping("/api/orders")
public class OrderController {

    @Autowired
    private OrderService orderService;

    /**
     * 分页查询订单列表
     * GET /api/orders
     * 
     * @param page     页码（默认1）
     * @param pageSize 每页数量（默认10）
     * @param userId   用户ID（从请求属性获取）
     * @param status   订单状态（可选）
     * @return 分页结果
     */
    @GetMapping
    public Result<PageResult<Order>> getOrderPage(
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "10") Integer pageSize,
            @RequestAttribute Long userId,
            @RequestParam(required = false) String status) {
        PageResult<Order> pageResult = orderService.getOrderPage(page, pageSize, userId, status);
        return Result.success(pageResult);
    }

    /**
     * 根据ID查询订单详情
     * GET /api/orders/{id}
     * 
     * @param id     订单ID
     * @param userId 当前用户ID（从请求属性获取）
     * @param role   当前用户角色（从请求属性获取）
     * @return 订单详情
     */
    @GetMapping("/{id}")
    public Result<Order> getOrderById(
            @PathVariable Long id,
            @RequestAttribute Long userId,
            @RequestAttribute String role) {
        Order order = orderService.getOrderById(id);
        if (order == null) {
            return Result.notFound("订单不存在");
        }

        // 权限验证：只有订单所属用户或管理员可以查看
        if (!order.getUserId().equals(userId) && !"admin".equals(role)) {
            return Result.forbidden("无权查看此订单");
        }

        return Result.success(order);
    }

    /**
     * 创建订单
     * POST /api/orders
     * 
     * @param order 订单对象
     * @return 是否成功
     */
    @PostMapping
    public Result<String> createOrder(@RequestBody Order order) {
        boolean success = orderService.createOrder(order);
        if (success) {
            return Result.success("订单创建成功");
        }
        return Result.serverError("订单创建失败");
    }

    /**
     * 更新订单状态
     * PUT /api/orders/{id}/status
     * 
     * @param id     订单ID
     * @param status 新状态
     * @return 是否成功
     */
    @PutMapping("/{id}/status")
    public Result<String> updateOrderStatus(@PathVariable Long id, @RequestParam String status) {
        boolean success = orderService.updateOrderStatus(id, status);
        if (success) {
            return Result.success("状态更新成功");
        }
        return Result.serverError("状态更新失败");
    }

    /**
     * 更新订单信息
     * PUT /api/orders/{id}
     * 
     * @param id    订单ID
     * @param order 订单对象
     * @return 是否成功
     */
    @PutMapping("/{id}")
    public Result<String> updateOrder(@PathVariable Long id, @RequestBody Order order) {
        order.setId(id);
        boolean success = orderService.updateOrder(order);
        if (success) {
            return Result.success("订单更新成功");
        }
        return Result.serverError("订单更新失败");
    }

    /**
     * 删除订单
     * DELETE /api/orders/{id}
     * 
     * @param id 订单ID
     * @return 是否成功
     */
    @DeleteMapping("/{id}")
    public Result<String> deleteOrder(@PathVariable Long id) {
        boolean success = orderService.deleteOrder(id);
        if (success) {
            return Result.success("订单删除成功");
        }
        return Result.serverError("订单删除失败");
    }
}