-- ============================================
-- 电商平台数据库表结构设计 (H2 Database)
-- 创建日期: 2026-06-20
-- 注意：user是H2保留字，改用users表名
-- ============================================

-- ============================================
-- 1. 用户表 (users)
-- ============================================
DROP TABLE IF EXISTS cart;
DROP TABLE IF EXISTS orders;
DROP TABLE IF EXISTS product;
DROP TABLE IF EXISTS category;
DROP TABLE IF EXISTS users;

CREATE TABLE users (
    id BIGINT NOT NULL AUTO_INCREMENT,
    username VARCHAR(50) NOT NULL,
    password VARCHAR(255) NOT NULL,
    email VARCHAR(100) DEFAULT NULL,
    phone VARCHAR(20) DEFAULT NULL,
    role VARCHAR(20) NOT NULL DEFAULT 'user',
    status INT NOT NULL DEFAULT 1,
    create_time TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    update_time TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    deleted INT NOT NULL DEFAULT 0,
    PRIMARY KEY (id),
    UNIQUE (username),
    UNIQUE (email)
);

-- 插入测试用户数据（密码：admin123 和 user123）
INSERT INTO users (username, password, email, role, status) VALUES
('admin', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZRGdjGj/n3tXIW2y0h5xDvDNKEjK3m', 'admin@example.com', 'admin', 1),
('user', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZRGdjGj/n3tXIW2y0h5xDvDNKEjK3m', 'user@example.com', 'user', 1);

-- ============================================
-- 2. 商品分类表 (category)
-- ============================================
CREATE TABLE category (
    id BIGINT NOT NULL AUTO_INCREMENT,
    name VARCHAR(50) NOT NULL,
    icon VARCHAR(50) DEFAULT NULL,
    sort_order INT NOT NULL DEFAULT 0,
    status INT NOT NULL DEFAULT 1,
    create_time TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    update_time TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    deleted INT NOT NULL DEFAULT 0,
    PRIMARY KEY (id)
);

-- 插入分类数据
INSERT INTO category (name, icon, sort_order) VALUES
('电子产品', 'phone', 1),
('服装', 'shirt', 2),
('食品', 'food', 3),
('图书', 'book', 4);

-- ============================================
-- 3. 商品表 (product)
-- ============================================
CREATE TABLE product (
    id BIGINT NOT NULL AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    category_id BIGINT NOT NULL,
    price DECIMAL(10,2) NOT NULL,
    stock INT NOT NULL DEFAULT 0,
    description VARCHAR(500) DEFAULT NULL,
    image VARCHAR(255) DEFAULT NULL,
    status INT NOT NULL DEFAULT 1,
    create_time TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    update_time TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    deleted INT NOT NULL DEFAULT 0,
    PRIMARY KEY (id)
);

-- 插入商品数据（带图片URL）
INSERT INTO product (name, category_id, price, stock, description, image) VALUES
('iPhone 15 Pro', 1, 8999.00, 100, '苹果最新款智能手机', 'https://picsum.photos/seed/iphone/200/200'),
('MacBook Pro 14', 1, 14999.00, 50, '专业级笔记本电脑', 'https://picsum.photos/seed/macbook/200/200'),
('iPad Air', 1, 4799.00, 80, '轻薄平板电脑', 'https://picsum.photos/seed/ipad/200/200'),
('AirPods Pro 2', 1, 1899.00, 200, '无线降噪耳机', 'https://picsum.photos/seed/airpods/200/200'),
('华为Mate 60', 1, 6999.00, 120, '华为旗舰手机', 'https://picsum.photos/seed/huawei/200/200'),
('小米电视', 1, 2999.00, 60, '智能电视', 'https://picsum.photos/seed/tv/200/200'),
('联想笔记本', 1, 5999.00, 40, '商务笔记本', 'https://picsum.photos/seed/laptop/200/200'),
('戴尔显示器', 1, 1999.00, 100, '高清显示器', 'https://picsum.photos/seed/monitor/200/200'),
('休闲T恤', 2, 99.00, 500, '舒适休闲T恤', 'https://picsum.photos/seed/tshirt/200/200'),
('牛仔裤', 2, 199.00, 300, '经典牛仔裤', 'https://picsum.photos/seed/jeans/200/200'),
('运动鞋', 2, 399.00, 200, '专业运动鞋', 'https://picsum.photos/seed/shoes/200/200'),
('羽绒服', 2, 599.00, 150, '保暖羽绒服', 'https://picsum.photos/seed/coat/200/200'),
('连衣裙', 2, 299.00, 200, '时尚连衣裙', 'https://picsum.photos/seed/dress/200/200'),
('西装外套', 2, 499.00, 100, '商务西装', 'https://picsum.photos/seed/suit/200/200'),
('有机苹果', 3, 29.90, 1000, '新鲜有机苹果', 'https://picsum.photos/seed/apple/200/200'),
('进口牛奶', 3, 49.90, 500, '高品质进口牛奶', 'https://picsum.photos/seed/milk/200/200'),
('坚果礼盒', 3, 99.00, 300, '精选坚果礼盒', 'https://picsum.photos/seed/nuts/200/200'),
('巧克力', 3, 39.90, 400, '进口巧克力', 'https://picsum.photos/seed/chocolate/200/200'),
('饼干', 3, 19.90, 600, '美味饼干', 'https://picsum.photos/seed/cookie/200/200'),
('JavaScript高级编程', 4, 89.00, 200, '前端开发经典书籍', 'https://picsum.photos/seed/jsbook/200/200'),
('Python入门', 4, 59.00, 300, 'Python编程入门', 'https://picsum.photos/seed/pythonbook/200/200'),
('数据结构', 4, 49.00, 250, '计算机基础教材', 'https://picsum.photos/seed/dsbook/200/200'),
('算法导论', 4, 99.00, 150, '算法经典教材', 'https://picsum.photos/seed/algo/200/200'),
('设计模式', 4, 69.00, 180, '软件设计经典', 'https://picsum.photos/seed/design/200/200');

-- ============================================
-- 4. 订单表 (orders)
-- ============================================
CREATE TABLE orders (
    id BIGINT NOT NULL AUTO_INCREMENT,
    order_no VARCHAR(50) NOT NULL,
    user_id BIGINT NOT NULL,
    product_id BIGINT NOT NULL,
    product_name VARCHAR(100) NOT NULL,
    quantity INT NOT NULL DEFAULT 1,
    price DECIMAL(10,2) NOT NULL,
    total_amount DECIMAL(10,2) NOT NULL,
    status VARCHAR(20) NOT NULL DEFAULT '待支付',
    address VARCHAR(255) DEFAULT NULL,
    phone VARCHAR(20) DEFAULT NULL,
    remark VARCHAR(500) DEFAULT NULL,
    create_time TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    update_time TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    deleted INT NOT NULL DEFAULT 0,
    PRIMARY KEY (id),
    UNIQUE (order_no)
);

-- 插入测试订单数据
INSERT INTO orders (order_no, user_id, product_id, product_name, quantity, price, total_amount, status, address, phone) VALUES
('ORD20240001', 2, 1, 'iPhone 15 Pro', 1, 8999.00, 8999.00, '已完成', '北京市朝阳区', '13800138000'),
('ORD20240002', 2, 2, 'MacBook Pro 14', 1, 14999.00, 14999.00, '配送中', '北京市朝阳区', '13800138000'),
('ORD20240003', 2, 4, 'AirPods Pro 2', 2, 1899.00, 3798.00, '待发货', '北京市朝阳区', '13800138000'),
('ORD20240004', 1, 3, 'iPad Air', 1, 4799.00, 4799.00, '已完成', '上海市浦东新区', '13900139000'),
('ORD20240005', 2, 10, '休闲T恤', 3, 99.00, 297.00, '已完成', '北京市朝阳区', '13800138000');

-- ============================================
-- 5. 购物车表 (cart)
-- ============================================
CREATE TABLE cart (
    id BIGINT NOT NULL AUTO_INCREMENT,
    user_id BIGINT NOT NULL,
    product_id BIGINT NOT NULL,
    quantity INT NOT NULL DEFAULT 1,
    checked INT NOT NULL DEFAULT 1,
    create_time TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    update_time TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    deleted INT NOT NULL DEFAULT 0,
    PRIMARY KEY (id)
);

-- ============================================
-- 数据库表结构设计完成
-- ============================================