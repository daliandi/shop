package com.ecommerce.common;

import lombok.Data;
import java.util.List;

/**
 * PageResult - 分页响应结果类
 * 
 * 功能：封装分页查询的响应数据
 * 格式：{ list, pagination }
 */
@Data
public class PageResult<T> {
    
    private List<T> list;
    private Pagination pagination;
    
    /**
     * 分页信息
     */
    @Data
    public static class Pagination {
        private Integer page;
        private Integer pageSize;
        private Long total;
        private Integer totalPages;
        private Boolean hasNext;
        private Boolean hasPrev;
    }
    
    /**
     * 构造分页结果
     * @param list 数据列表
     * @param page 当前页
     * @param pageSize 每页数量
     * @param total 总数量
     * @return PageResult对象
     */
    public static <T> PageResult<T> of(List<T> list, Integer page, Integer pageSize, Long total) {
        PageResult<T> result = new PageResult<>();
        result.setList(list);
        
        Pagination pagination = new Pagination();
        pagination.setPage(page);
        pagination.setPageSize(pageSize);
        pagination.setTotal(total);
        pagination.setTotalPages((int) Math.ceil((double) total / pageSize));
        pagination.setHasNext(page < pagination.getTotalPages());
        pagination.setHasPrev(page > 1);
        
        result.setPagination(pagination);
        return result;
    }
}