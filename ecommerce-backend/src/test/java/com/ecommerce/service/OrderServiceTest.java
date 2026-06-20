package com.ecommerce.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ecommerce.entity.Order;
import com.ecommerce.mapper.OrderMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.math.BigDecimal;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * OrderServiceTest - 订单服务测试类
 */
class OrderServiceTest {

    @Mock
    private OrderMapper orderMapper;

    @InjectMocks
    private OrderService orderService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testGetOrderById() {
        Order order = new Order();
        order.setId(1L);
        order.setOrderNo("ORD20240001");
        order.setProductName("iPhone 15 Pro");
        order.setTotalAmount(BigDecimal.valueOf(8999));

        when(orderMapper.selectById(1L)).thenReturn(order);

        Order result = orderService.getOrderById(1L);

        assertNotNull(result);
        assertEquals("ORD20240001", result.getOrderNo());
        assertEquals("iPhone 15 Pro", result.getProductName());
    }

    @Test
    void testCreateOrder() {
        Order order = new Order();
        order.setUserId(2L);
        order.setProductId(1L);
        order.setProductName("iPhone 15 Pro");
        order.setQuantity(1);
        order.setPrice(BigDecimal.valueOf(8999));

        when(orderMapper.insert(any(Order.class))).thenReturn(1);

        boolean result = orderService.createOrder(order);

        assertTrue(result);
        assertNotNull(order.getOrderNo());
        assertEquals(BigDecimal.valueOf(8999), order.getTotalAmount());
        assertEquals("待支付", order.getStatus());
    }

    @Test
    void testUpdateOrderStatus() {
        Order order = new Order();
        order.setId(1L);
        order.setStatus("待支付");

        when(orderMapper.selectById(1L)).thenReturn(order);
        when(orderMapper.updateById(any(Order.class))).thenReturn(1);

        boolean result = orderService.updateOrderStatus(1L, "已支付");

        assertTrue(result);
        assertEquals("已支付", order.getStatus());
    }

    @Test
    void testDeleteOrder() {
        when(orderMapper.deleteById(1L)).thenReturn(1);

        boolean result = orderService.deleteOrder(1L);

        assertTrue(result);
    }
}