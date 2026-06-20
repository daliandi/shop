package com.ecommerce.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ecommerce.common.PageResult;
import com.ecommerce.entity.Order;
import com.ecommerce.mapper.OrderMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

/**
 * OrderService - 订单服务层
 * 
 * 功能：处理订单CRUD操作的业务逻辑
 * 注解：@Service标记为服务层组件
 */
@Service
public class OrderService {
    
    @Autowired
    private OrderMapper orderMapper;
    
    /**
     * 分页查询订单列表
     * @param page 页码
     * @param pageSize 每页数量
     * @param userId 用户ID
     * @param status 订单状态（可选）
     * @return 分页结果
     */
    public PageResult<Order> getOrderPage(Integer page, Integer pageSize, Long userId, String status) {
        Page<Order> pageParam = new Page<>(page, pageSize);
        IPage<Order> orderPage = orderMapper.selectOrderPage(pageParam, userId, status);
        
        return PageResult.of(
            orderPage.getRecords(),
            (int) orderPage.getCurrent(),
            (int) orderPage.getSize(),
            orderPage.getTotal()
        );
    }
    
    /**
     * 根据ID查询订单详情
     * @param id 订单ID
     * @return 订单对象
     */
    public Order getOrderById(Long id) {
        return orderMapper.selectById(id);
    }
    
    /**
     * 创建订单
     * @param order 订单对象
     * @return 是否成功
     */
    public boolean createOrder(Order order) {
        // 生成订单编号
        String orderNo = generateOrderNo();
        order.setOrderNo(orderNo);
        
        // 计算总金额
        BigDecimal totalAmount = order.getPrice().multiply(BigDecimal.valueOf(order.getQuantity()));
        order.setTotalAmount(totalAmount);
        
        // 设置初始状态
        order.setStatus("待支付");
        
        return orderMapper.insert(order) > 0;
    }
    
    /**
     * 更新订单状态
     * @param id 订单ID
     * @param status 新状态
     * @return 是否成功
     */
    public boolean updateOrderStatus(Long id, String status) {
        Order order = orderMapper.selectById(id);
        if (order == null) {
            return false;
        }
        order.setStatus(status);
        return orderMapper.updateById(order) > 0;
    }
    
    /**
     * 更新订单信息
     * @param order 订单对象
     * @return 是否成功
     */
    public boolean updateOrder(Order order) {
        return orderMapper.updateById(order) > 0;
    }
    
    /**
     * 删除订单（逻辑删除）
     * @param id 订单ID
     * @return 是否成功
     */
    public boolean deleteOrder(Long id) {
        return orderMapper.deleteById(id) > 0;
    }
    
    /**
     * 生成订单编号
     * @return 订单编号
     */
    private String generateOrderNo() {
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss"));
        String random = UUID.randomUUID().toString().substring(0, 4).toUpperCase();
        return "ORD" + timestamp + random;
    }
}