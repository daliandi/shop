package com.ecommerce.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Product - 商品实体类
 * 
 * 功能：存储商品信息，支持分类筛选和分页查询
 * 注解：@TableName指定表名，@TableId指定主键
 */
@Data
@TableName("product")
public class Product {
    
    @TableId(type = IdType.AUTO)
    private Long id;
    
    private String name;
    
    private Long categoryId;
    
    private BigDecimal price;
    
    private Integer stock;
    
    private String description;
    
    private String image;
    
    private Integer status;
    
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;
    
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;
    
    @TableLogic
    private Integer deleted;
    
    // 关联字段（非数据库字段）
    @TableField(exist = false)
    private String categoryName;
    
    @TableField(exist = false)
    private String categoryIcon;
}