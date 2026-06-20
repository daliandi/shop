-- ============================================
-- 电商平台数据库表结构设计
-- 创建日期: 2026-06-20
-- 数据库: MySQL 8.0+
-- ============================================

-- 创建数据库
CREATE DATABASE IF NOT EXISTS ecommerce DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE ecommerce;

-- ============================================
-- 1. 用户表 (user)
-- ============================================
DROP TABLE IF EXISTS `user`;
CREATE TABLE `user` (
    `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '用户ID',
    `username` VARCHAR(50) NOT NULL COMMENT '用户名',
    `password` VARCHAR(255) NOT NULL COMMENT '密码（加密存储）',
    `email` VARCHAR(100) DEFAULT NULL COMMENT '邮箱',
    `phone` VARCHAR(20) DEFAULT NULL COMMENT '手机号',
    `role` VARCHAR(20) NOT NULL DEFAULT 'user' COMMENT '角色：admin/user',
    `status` INT NOT NULL DEFAULT 1 COMMENT '状态：1-正常 0-禁用',
    `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    `deleted` INT NOT NULL DEFAULT 0 COMMENT '逻辑删除：0-未删除 1-已删除',
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_username` (`username`),
    UNIQUE KEY `uk_email` (`email`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户表';

-- 插入测试用户数据（使用真实的BCrypt hash）
-- 注意：请运行 PasswordGenerator.java 生成真实的密码hash
-- 以下hash为示例格式，实际使用时需要替换为真实hash
-- admin123 的 BCrypt hash（示例）
-- user123 的 BCrypt hash（示例）
INSERT INTO `user` (`username`, `password`, `email`, `role`, `status`) VALUES
('admin', '$2a$10$N9qo8uLOickgx2ZMRZoMy.MrqJ7Z0G8d3ZJYV/q7B5K0W8P0I8a2', 'admin@example.com', 'admin', 1),
('user', '$2a$10$N9qo8uLOickgx2ZMRZoMy.MrqJ7Z0G8d3ZJYV/q7B5K0W8P0I8a2', 'user@example.com', 'user', 1);

-- ============================================
-- 2. 商品分类表 (category)
-- ============================================
DROP TABLE IF EXISTS `category`;
CREATE TABLE `category` (
    `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '分类ID',
    `name` VARCHAR(50) NOT NULL COMMENT '分类名称',
    `icon` VARCHAR(50) DEFAULT NULL COMMENT '分类图标',
    `sort_order` INT NOT NULL DEFAULT 0 COMMENT '排序',
    `status` INT NOT NULL DEFAULT 1 COMMENT '状态：1-正常 0-禁用',
    `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    `deleted` INT NOT NULL DEFAULT 0 COMMENT '逻辑删除：0-未删除 1-已删除',
    PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='商品分类表';

-- 插入分类数据
INSERT INTO `category` (`name`, `icon`, `sort_order`) VALUES
('电子产品', '📱', 1),
('服装', '👕', 2),
('食品', '🍎', 3),
('图书', '📚', 4);

-- ============================================
-- 3. 商品表 (product)
-- ============================================
DROP TABLE IF EXISTS `product`;
CREATE TABLE `product` (
    `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '商品ID',
    `name` VARCHAR(100) NOT NULL COMMENT '商品名称',
    `category_id` BIGINT NOT NULL COMMENT '分类ID',
    `price` DECIMAL(10,2) NOT NULL COMMENT '价格',
    `stock` INT NOT NULL DEFAULT 0 COMMENT '库存',
    `description` VARCHAR(500) DEFAULT NULL COMMENT '商品描述',
    `image` VARCHAR(255) DEFAULT NULL COMMENT '商品图片URL',
    `status` INT NOT NULL DEFAULT 1 COMMENT '状态：1-上架 0-下架',
    `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    `deleted` INT NOT NULL DEFAULT 0 COMMENT '逻辑删除：0-未删除 1-已删除',
    PRIMARY KEY (`id`),
    KEY `idx_category_id` (`category_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='商品表';

-- 插入商品数据
INSERT INTO `product` (`name`, `category_id`, `price`, `stock`, `description`) VALUES
-- 电子产品
('iPhone 15 Pro', 1, 8999.00, 100, '苹果最新款智能手机'),
('MacBook Pro 14', 1, 14999.00, 50, '专业级笔记本电脑'),
('iPad Air', 1, 4799.00, 80, '轻薄平板电脑'),
('AirPods Pro 2', 1, 1899.00, 200, '无线降噪耳机'),
('华为Mate 60', 1, 6999.00, 120, '华为旗舰手机'),
('小米电视', 1, 2999.00, 60, '智能电视'),
('联想笔记本', 1, 5999.00, 40, '商务笔记本'),
('戴尔显示器', 1, 1999.00, 100, '高清显示器'),
-- 服装
('休闲T恤', 2, 99.00, 500, '舒适休闲T恤'),
('牛仔裤', 2, 199.00, 300, '经典牛仔裤'),
('运动鞋', 2, 399.00, 200, '专业运动鞋'),
('羽绒服', 2, 599.00, 150, '保暖羽绒服'),
('连衣裙', 2, 299.00, 200, '时尚连衣裙'),
('西装外套', 2, 499.00, 100, '商务西装'),
-- 食品
('有机苹果', 3, 29.90, 1000, '新鲜有机苹果'),
('进口牛奶', 3, 49.90, 500, '高品质进口牛奶'),
('坚果礼盒', 3, 99.00, 300, '精选坚果礼盒'),
('巧克力', 3, 39.90, 400, '进口巧克力'),
('饼干', 3, 19.90, 600, '美味饼干'),
-- 图书
('JavaScript高级编程', 4, 89.00, 200, '前端开发经典书籍'),
('Python入门', 4, 59.00, 300, 'Python编程入门'),
('数据结构', 4, 49.00, 250, '计算机基础教材'),
('算法导论', 4, 99.00, 150, '算法经典教材'),
('设计模式', 4, 69.00, 180, '软件设计经典');

-- ============================================
-- 4. 订单表 (orders)
-- ============================================
DROP TABLE IF EXISTS `orders`;
CREATE TABLE `orders` (
    `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '订单ID',
    `order_no` VARCHAR(50) NOT NULL COMMENT '订单编号',
    `user_id` BIGINT NOT NULL COMMENT '用户ID',
    `product_id` BIGINT NOT NULL COMMENT '商品ID',
    `product_name` VARCHAR(100) NOT NULL COMMENT '商品名称',
    `quantity` INT NOT NULL DEFAULT 1 COMMENT '购买数量',
    `price` DECIMAL(10,2) NOT NULL COMMENT '商品单价',
    `total_amount` DECIMAL(10,2) NOT NULL COMMENT '订单总金额',
    `status` VARCHAR(20) NOT NULL DEFAULT '待支付' COMMENT '订单状态：待支付/已支付/待发货/配送中/已完成/已取消',
    `address` VARCHAR(255) DEFAULT NULL COMMENT '收货地址',
    `phone` VARCHAR(20) DEFAULT NULL COMMENT '联系电话',
    `remark` VARCHAR(500) DEFAULT NULL COMMENT '备注',
    `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    `deleted` INT NOT NULL DEFAULT 0 COMMENT '逻辑删除：0-未删除 1-已删除',
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_order_no` (`order_no`),
    KEY `idx_user_id` (`user_id`),
    KEY `idx_status` (`status`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='订单表';

-- 插入测试订单数据
INSERT INTO `orders` (`order_no`, `user_id`, `product_id`, `product_name`, `quantity`, `price`, `total_amount`, `status`, `address`, `phone`) VALUES
('ORD20240001', 2, 1, 'iPhone 15 Pro', 1, 8999.00, 8999.00, '已完成', '北京市朝阳区', '13800138000'),
('ORD20240002', 2, 2, 'MacBook Pro 14', 1, 14999.00, 14999.00, '配送中', '北京市朝阳区', '13800138000'),
('ORD20240003', 2, 4, 'AirPods Pro 2', 2, 1899.00, 3798.00, '待发货', '北京市朝阳区', '13800138000'),
('ORD20240004', 1, 3, 'iPad Air', 1, 4799.00, 4799.00, '已完成', '上海市浦东新区', '13900139000'),
('ORD20240005', 2, 10, '休闲T恤', 3, 99.00, 297.00, '已完成', '北京市朝阳区', '13800138000');

-- ============================================
-- 5. 购物车表 (cart)
-- ============================================
DROP TABLE IF EXISTS `cart`;
CREATE TABLE `cart` (
    `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '购物车ID',
    `user_id` BIGINT NOT NULL COMMENT '用户ID',
    `product_id` BIGINT NOT NULL COMMENT '商品ID',
    `quantity` INT NOT NULL DEFAULT 1 COMMENT '数量',
    `checked` INT NOT NULL DEFAULT 1 COMMENT '是否选中：1-选中 0-未选中',
    `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    `deleted` INT NOT NULL DEFAULT 0 COMMENT '逻辑删除：0-未删除 1-已删除',
    PRIMARY KEY (`id`),
    KEY `idx_user_id` (`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='购物车表';

-- ============================================
-- 数据库表结构设计完成
-- ============================================