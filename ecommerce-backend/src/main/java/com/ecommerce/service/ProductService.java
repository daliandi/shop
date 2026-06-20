package com.ecommerce.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ecommerce.common.PageResult;
import com.ecommerce.entity.Category;
import com.ecommerce.entity.Product;
import com.ecommerce.mapper.CategoryMapper;
import com.ecommerce.mapper.ProductMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * ProductService - 商品服务层
 * 
 * 功能：处理商品查询、分类筛选等业务逻辑
 * 注解：@Service标记为服务层组件
 */
@Service
public class ProductService {
    
    @Autowired
    private ProductMapper productMapper;
    
    @Autowired
    private CategoryMapper categoryMapper;
    
    /**
     * 分页查询商品列表
     * @param page 页码
     * @param pageSize 每页数量
     * @param categoryId 分类ID（可选）
     * @return 分页结果
     */
    public PageResult<Product> getProductPage(Integer page, Integer pageSize, Long categoryId) {
        Page<Product> pageParam = new Page<>(page, pageSize);
        IPage<Product> productPage = productMapper.selectProductPage(pageParam, categoryId);
        
        return PageResult.of(
            productPage.getRecords(),
            (int) productPage.getCurrent(),
            (int) productPage.getSize(),
            productPage.getTotal()
        );
    }
    
    /**
     * 根据ID查询商品详情
     * @param id 商品ID
     * @return 商品对象
     */
    public Product getProductById(Long id) {
        return productMapper.selectProductById(id);
    }
    
    /**
     * 查询所有分类
     * @return 分类列表
     */
    public List<Category> getAllCategories() {
        return categoryMapper.selectAllCategories();
    }
    
    /**
     * 添加商品
     * @param product 商品对象
     * @return 是否成功
     */
    public boolean addProduct(Product product) {
        return productMapper.insert(product) > 0;
    }
    
    /**
     * 更新商品
     * @param product 商品对象
     * @return 是否成功
     */
    public boolean updateProduct(Product product) {
        return productMapper.updateById(product) > 0;
    }
    
    /**
     * 删除商品（逻辑删除）
     * @param id 商品ID
     * @return 是否成功
     */
    public boolean deleteProduct(Long id) {
        return productMapper.deleteById(id) > 0;
    }
}