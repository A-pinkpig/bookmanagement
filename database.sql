-- 创建数据库
CREATE DATABASE IF NOT EXISTS bookmanagement DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE bookmanagement;

-- 创建图书表
CREATE TABLE IF NOT EXISTS book (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键ID',
    book_number VARCHAR(50) NOT NULL UNIQUE COMMENT '书号',
    book_name VARCHAR(200) NOT NULL COMMENT '书名',
    author VARCHAR(100) NOT NULL COMMENT '作者',
    price DECIMAL(10, 2) NOT NULL COMMENT '价格',
    publisher VARCHAR(100) NOT NULL COMMENT '出版社',
    summary TEXT COMMENT '摘要',
    category VARCHAR(50) NOT NULL COMMENT '类别',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    INDEX idx_book_name (book_name),
    INDEX idx_author (author),
    INDEX idx_category (category)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='图书信息表';

-- 插入5条测试数据
INSERT INTO book (book_number, book_name, author, price, publisher, summary, category) VALUES
('ISBN001', 'Java编程思想', 'Bruce Eckel', 89.00, '机械工业出版社', 'Java编程经典教材，深入浅出地介绍了Java语言的核心概念和编程思想。', '计算机'),
('ISBN002', 'Spring Boot实战', '汪云飞', 69.00, '人民邮电出版社', '全面介绍Spring Boot框架的使用，包括自动配置、Web开发、数据访问等内容。', '计算机'),
('ISBN003', '三体', '刘慈欣', 45.00, '重庆出版社', '科幻小说经典之作，讲述了地球文明与三体文明之间的冲突与交流。', '科幻小说'),
('ISBN004', '活着', '余华', 28.00, '作家出版社', '一部关于生命意义的深刻作品，讲述了主人公福贵一生的坎坷经历。', '文学'),
('ISBN005', 'MySQL必知必会', 'Ben Forta', 49.00, '人民邮电出版社', 'MySQL数据库入门教程，适合初学者快速掌握SQL语言和数据库操作。', '计算机');

