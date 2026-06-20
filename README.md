# 电商平台项目

基于 SpringBoot3 + MyBatis Plus 实现的完整电商平台项目，包含前后端完整交互。

## 项目结构

```
电商项目/
├── ecommerce-backend/          # 后端项目
│   ├── pom.xml                 # Maven配置
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/
│   │   │   │   └── com/ecommerce/
│   │   │   │       ├── EcommerceApplication.java    # 启动类
│   │   │   │       ├── config/                      # 配置类
│   │   │   │       ├── controller/                  # 控制器
│   │   │   │       ├── entity/                      # 实体类
│   │   │   │       ├── interceptor/                 # 拦截器
│   │   │   │       ├── mapper/                      # Mapper接口
│   │   │   │       ├── service/                     # 服务层
│   │   │   │       ├── util/                        # 工具类
│   │   │   │       └── common/                      # 公共类
│   │   │   └── resources/
│   │   │       ├── application.properties           # 配置文件
│   │   │       └── schema.sql                       # 数据库脚本
│   │   └── test/                                    # 测试类
│   └── ecommerce-frontend/      # 前端项目
│       ├── css/
│       │   └── style.css         # 样式文件
│       ├── js/
│       │   ├── request.js        # 异步请求工具
│       │   ├── api.js            # API接口定义
│       │   └── app.js            # 应用逻辑
│       ├── login.html            # 登录页面
│       ├── index.html            # 商品列表页面
│       └── orders.html           # 订单列表页面
│   └── 项目报告.md               # 完整项目报告
```

## 技术栈

### 后端
- SpringBoot 3.2.0
- MyBatis Plus 3.5.5
- JWT (jjwt 0.12.3)
- MySQL 8.0+
- Java 17

### 前端
- HTML5 + CSS3
- JavaScript (ES6+)
- Fetch API

## 功能模块

1. **用户模块**
   - 用户登录
   - JWT Token验证
   - 用户信息查询

2. **商品模块**
   - 商品列表分页查询
   - 分类筛选
   - 商品详情查询

3. **订单模块**
   - 订单CRUD操作
   - 状态管理
   - 分页查询

## 快速启动

### 1. 数据库初始化

```bash
mysql -u root -p
source ecommerce-backend/src/main/resources/schema.sql
```

### 2. 启动后端

```bash
cd ecommerce-backend
mvn spring-boot:run
```

后端服务地址：http://localhost:8080

### 3. 启动前端

```bash
cd ecommerce-frontend
# 使用任意HTTP服务器
python -m http.server 8081
# 或
npx http-server -p 8081
```

前端访问地址：http://localhost:8081/login.html

## 测试账号

| 角色 | 用户名 | 密码 |
|------|--------|------|
| 管理员 | admin | admin123 |
| 普通用户 | user | user123 |

## API接口

### 用户接口
- POST `/api/user/login` - 用户登录
- GET `/api/user/info` - 获取用户信息

### 商品接口
- GET `/api/products` - 商品列表（分页）
- GET `/api/products/{id}` - 商品详情
- GET `/api/products/categories` - 分类列表

### 订单接口
- GET `/api/orders` - 订单列表（分页）
- GET `/api/orders/{id}` - 订单详情
- POST `/api/orders` - 创建订单
- PUT `/api/orders/{id}/status` - 更新状态
- DELETE `/api/orders/{id}` - 删除订单

## 项目报告

完整的项目报告请查看：[项目报告.md](项目报告.md)

报告内容包括：
1. 实现思路
2. 表结构SQL
3. 接口代码
4. 测试报告
5. AI提问内容
6. 登录验证原理说明
7. 查询功能工作过程说明

## 项目特点

1. **前后端分离**：清晰的架构设计
2. **工程化规范**：统一的代码风格和响应格式
3. **异步请求封装**：独立的request.js工具
4. **JWT认证**：无状态Token验证
5. **分页查询**：MyBatis Plus分页插件
6. **逻辑删除**：数据安全保护

---

**创建日期**: 2026-06-20  
**版本**: 1.0.0