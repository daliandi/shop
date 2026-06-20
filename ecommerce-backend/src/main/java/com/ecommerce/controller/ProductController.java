package com.ecommerce.controller;

import com.ecommerce.common.PageResult;
import com.ecommerce.common.Result;
import com.ecommerce.entity.Category;
import com.ecommerce.entity.Product;
import com.ecommerce.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * ProductController - 商品控制器
 * 
 * 功能：处理商品查询、分类筛选等请求
 * 注解：@RestController标记为REST控制器
 */
@RestController
@RequestMapping("/api/products")
public class ProductController {
    
    @Autowired
    private ProductService productService;
    
    /**
     * 分页查询商品列表
     * GET /api/products
     * @param page 页码（默认1）
     * @param pageSize 每页数量（默认8）
     * @param categoryId 分类ID（可选）
     * @return 分页结果
     */
    @GetMapping
    public Result<PageResult<Product>> getProductPage(
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "8") Integer pageSize,
            @RequestParam(required = false) Long categoryId) {
        PageResult<Product> pageResult = productService.getProductPage(page, pageSize, categoryId);
        return Result.success(pageResult);
    }
    
    /**
     * 根据ID查询商品详情
     * GET /api/products/{id}
     * @param id 商品ID
     * @return 商品详情
     */
    @GetMapping("/{id}")
    public Result<Product> getProductById(@PathVariable Long id) {
        Product product = productService.getProductById(id);
        if (product == null) {
            return Result.notFound("商品不存在");
        }
        return Result.success(product);
    }
    
    /**
     * 查询所有分类
     * GET /api/categories
     * @return 分类列表
     */
    @GetMapping("/categories")
    public Result<List<Category>> getAllCategories() {
        List<Category> categories = productService.getAllCategories();
        return Result.success(categories);
    }
    
    /**
     * 添加商品
     * POST /api/products
     * @param product 商品对象
     * @return 是否成功
     */
    @PostMapping
    public Result<String> addProduct(@RequestBody Product product) {
        boolean success = productService.addProduct(product);
        if (success) {
            return Result.success("添加成功");
        }
        return Result.serverError("添加失败");
    }
    
    /**
     * 更新商品
     * PUT /api/products/{id}
     * @param id 商品ID
     * @param product 商品对象
     * @return 是否成功
     */
    @PutMapping("/{id}")
    public Result<String> updateProduct(@PathVariable Long id, @RequestBody Product product) {
        product.setId(id);
        boolean success = productService.updateProduct(product);
        if (success) {
            return Result.success("更新成功");
        }
        return Result.serverError("更新失败");
    }
    
    /**
     * 删除商品
     * DELETE /api/products/{id}
     * @param id 商品ID
     * @return 是否成功
     */
    @DeleteMapping("/{id}")
    public Result<String> deleteProduct(@PathVariable Long id) {
        boolean success = productService.deleteProduct(id);
        if (success) {
            return Result.success("删除成功");
        }
        return Result.serverError("删除失败");
    }
}