package com.ecommerce.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ecommerce.entity.Product;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * ProductMapper - 商品数据访问层
 * 
 * 功能：提供商品数据的CRUD操作，支持分页和分类筛选
 * 继承：BaseMapper提供基础CRUD方法
 */
@Mapper
public interface ProductMapper extends BaseMapper<Product> {
    
    /**
     * 分页查询商品列表（带分类信息）
     * @param page 分页对象
     * @param categoryId 分类ID（可选）
     * @return 商品分页列表
     */
    @Select("<script>" +
            "SELECT p.*, c.name as category_name, c.icon as category_icon " +
            "FROM product p " +
            "LEFT JOIN category c ON p.category_id = c.id " +
            "WHERE p.deleted = 0 AND p.status = 1 " +
            "<if test='categoryId != null and categoryId != 0'>" +
            "AND p.category_id = #{categoryId} " +
            "</if>" +
            "ORDER BY p.create_time DESC" +
            "</script>")
    IPage<Product> selectProductPage(Page<Product> page, @Param("categoryId") Long categoryId);
    
    /**
     * 根据ID查询商品详情（带分类信息）
     * @param id 商品ID
     * @return 商品对象
     */
    @Select("SELECT p.*, c.name as category_name, c.icon as category_icon " +
            "FROM product p " +
            "LEFT JOIN category c ON p.category_id = c.id " +
            "WHERE p.id = #{id} AND p.deleted = 0")
    Product selectProductById(Long id);
}