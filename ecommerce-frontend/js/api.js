/**
 * api.js - API接口定义
 * 功能：定义所有API接口，统一管理接口地址
 */

const API = {
    user: {
        login: '/api/user/login',
        info: '/api/user/info'
    },
    
    products: {
        list: '/api/products',
        detail: (id) => `/api/products/${id}`,
        categories: '/api/products/categories'
    },
    
    orders: {
        list: '/api/orders',
        detail: (id) => `/api/orders/${id}`,
        create: '/api/orders',
        updateStatus: (id) => `/api/orders/${id}/status`,
        update: (id) => `/api/orders/${id}`,
        delete: (id) => `/api/orders/${id}`
    }
};

const UserAPI = {
    async login(username, password) {
        const params = new URLSearchParams();
        params.append('username', username);
        params.append('password', password);
        
        return await request.post(API.user.login + '?' + params.toString());
    },
    
    async getUserInfo() {
        return await request.get(API.user.info);
    }
};

const ProductAPI = {
    async getProducts(params = {}) {
        const defaultParams = {
            page: 1,
            pageSize: 8,
            categoryId: ''
        };
        
        const queryParams = { ...defaultParams, ...params };
        const filteredParams = {};
        
        for (const key in queryParams) {
            if (queryParams[key] !== '' && queryParams[key] !== undefined) {
                filteredParams[key] = queryParams[key];
            }
        }
        
        return await request.get(API.products.list, filteredParams);
    },
    
    async getProductDetail(id) {
        return await request.get(API.products.detail(id));
    },
    
    async getCategories() {
        return await request.get(API.products.categories);
    }
};

const OrderAPI = {
    async getOrders(params = {}) {
        const defaultParams = {
            page: 1,
            pageSize: 10,
            status: ''
        };
        
        const queryParams = { ...defaultParams, ...params };
        const filteredParams = {};
        
        for (const key in queryParams) {
            if (queryParams[key] !== '' && queryParams[key] !== undefined) {
                filteredParams[key] = queryParams[key];
            }
        }
        
        return await request.get(API.orders.list, filteredParams);
    },
    
    async getOrderDetail(id) {
        return await request.get(API.orders.detail(id));
    },
    
    async createOrder(order) {
        return await request.post(API.orders.create, order);
    },
    
    async updateOrderStatus(id, status) {
        return await request.put(API.orders.updateStatus(id) + '?status=' + status);
    },
    
    async updateOrder(id, order) {
        return await request.put(API.orders.update(id), order);
    },
    
    async deleteOrder(id) {
        return await request.delete(API.orders.delete(id));
    }
};

window.API = API;
window.UserAPI = UserAPI;
window.ProductAPI = ProductAPI;
window.OrderAPI = OrderAPI;