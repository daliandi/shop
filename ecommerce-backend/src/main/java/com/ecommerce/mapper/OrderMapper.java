package com.ecommerce.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ecommerce.entity.Order;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

/**
 * OrderMapper - 订单数据访问层
 * 
 * 功能：提供订单数据的CRUD操作，支持分页和状态筛选
 * 继承：BaseMapper提供基础CRUD方法
 */
@Mapper
public interface OrderMapper extends BaseMapper<Order> {

    /**
     * 分页查询订单列表
     * 
     * @param page   分页对象
     * @param userId 用户ID
     * @param status 订单状态（可选）
     * @return 订单分页列表
     */
    @Select("<script>" +
            "SELECT * FROM orders " +
            "WHERE deleted = 0 AND user_id = #{userId} " +
            "<if test='status != null and status != \"\"'>" +
            "AND status = #{status} " +
            "</if>" +
            "ORDER BY create_time DESC" +
            "</script>")
    IPage<Order> selectOrderPage(Page<Order> page, @Param("userId") Long userId, @Param("status") String status);

    /**
     * 根据订单编号查询订单
     * 
     * @param orderNo 订单编号
     * @return 订单对象
     */
    @Select("SELECT * FROM orders WHERE order_no = #{orderNo} AND deleted = 0")
    Order findByOrderNo(String orderNo);
}