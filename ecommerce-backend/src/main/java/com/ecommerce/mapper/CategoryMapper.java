package com.ecommerce.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.ecommerce.entity.Category;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * CategoryMapper - 分类数据访问层
 * 
 * 功能：提供分类数据的CRUD操作
 * 继承：BaseMapper提供基础CRUD方法
 */
@Mapper
public interface CategoryMapper extends BaseMapper<Category> {
    
    /**
     * 查询所有启用的分类
     * @return 分类列表
     */
    @Select("SELECT * FROM category WHERE deleted = 0 AND status = 1 ORDER BY sort_order")
    List<Category> selectAllCategories();
}