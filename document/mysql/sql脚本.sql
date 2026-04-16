-- 创建用户表
CREATE TABLE users (
                       id BIGINT NOT NULL AUTO_INCREMENT COMMENT '用户表主键ID',
                       username VARCHAR(100) NOT NULL UNIQUE COMMENT '用户名',
                       nickname VARCHAR(150) COMMENT '用户编号',
                       password VARCHAR(255) NOT NULL COMMENT '用户密码',
                       phone VARCHAR(150) COMMENT '联系电话',
                       sex INT COMMENT '用户性别',
                       id_card VARCHAR(18) UNIQUE COMMENT '用户身份证号',
                       status TINYINT DEFAULT 1 COMMENT '用户状态',
                       is_deleted TINYINT DEFAULT 0 COMMENT '是否删除标记',
                       creator VARCHAR(255) NOT NULL COMMENT '创建人',
                       create_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
                       modifier VARCHAR(255) COMMENT '修改人',
                       modify_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '修改时间',
                       PRIMARY KEY (id)
) COMMENT '用户信息表' CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- 插入超级管理员用户信息（注意：id 需为 BIGINT 类型，如 1 可写为 1 或 1L）
INSERT INTO `users` (`id`, `username`, `nickname`, `password`, `phone`, `sex`, `id_card`, `status`, `creator`, `create_time`, `modifier`, `modify_time`)
VALUES (1, '管理员', 'admin', 'e10adc3949ba59abbe56e057f20f883e', '13812312312', 1, '110101199001010047', 1, '1', '2021-05-10 02:24:09', '1', '2021-05-06 17:20:07');

-- 创建系统配置表
CREATE TABLE system_config (
                               id BIGINT NOT NULL AUTO_INCREMENT COMMENT '系统配置表主键ID',
                               log_img VARCHAR(255) COMMENT '公司log图片',
                               host_img VARCHAR(255) COMMENT '页面主图',
                               contact_phone VARCHAR(150) COMMENT '联系电话',
                               email VARCHAR(100) COMMENT '联系邮箱',
                               address VARCHAR(255) COMMENT '系统地址',
                               contact_img VARCHAR(255) COMMENT '二维码图片',
                               copyright_info VARCHAR(255) COMMENT '版权信息',
                               record_number VARCHAR(100) COMMENT '备案号',
                               about_us TEXT COMMENT '关于我们信息',
                               is_deleted TINYINT DEFAULT 0 COMMENT '是否删除标记',
                               creator VARCHAR(255) NOT NULL COMMENT '创建人',
                               create_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
                               modifier VARCHAR(255) COMMENT '修改人',
                               modify_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '修改时间',
                               PRIMARY KEY (id)
) COMMENT '系统配置信息表' CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- 创建优势表
CREATE TABLE advantage (
                           id BIGINT NOT NULL AUTO_INCREMENT COMMENT '优势表主键ID',
                           advantage_image VARCHAR(255) COMMENT '优势图片路径',
                           advantage_name VARCHAR(100) NOT NULL COMMENT '优势名称',
                           advantage_description VARCHAR(255) COMMENT '优势描述',
                           is_deleted TINYINT DEFAULT 0 COMMENT '是否删除标记',
                           creator VARCHAR(255) NOT NULL COMMENT '创建人',
                           create_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
                           modifier VARCHAR(255) COMMENT '修改人',
                           modify_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '修改时间',
                           PRIMARY KEY (id)
) COMMENT '系统优势信息表' CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- 创建产品类别表
CREATE TABLE product_category (
                                  id BIGINT NOT NULL AUTO_INCREMENT COMMENT '产品类别表主键ID',
                                  category_name VARCHAR(100) NOT NULL COMMENT '类别名称',
                                  category_description VARCHAR(255) COMMENT '类别描述',
                                  category_level TINYINT NOT NULL COMMENT '类别级别',
                                  parent_id BIGINT COMMENT '上级类别ID', -- 外键类型需与主键一致（BIGINT）
                                  category_status TINYINT DEFAULT 1 COMMENT '类别状态',
                                  sort_value INT DEFAULT 0 COMMENT '排序值',
                                  is_deleted TINYINT DEFAULT 0 COMMENT '是否删除标记',
                                  creator VARCHAR(255) NOT NULL COMMENT '创建人',
                                  create_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
                                  modifier VARCHAR(255) COMMENT '修改人',
                                  modify_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '修改时间',
                                  PRIMARY KEY (id),
                                  FOREIGN KEY (parent_id) REFERENCES product_category(id) -- 外键关联自身（BIGINT类型）
) COMMENT '产品类别信息表' CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- 创建产品表
CREATE TABLE product (
                         id BIGINT NOT NULL AUTO_INCREMENT COMMENT '产品表主键ID',
                         product_main_image VARCHAR(255) COMMENT '产品主图路径',
                         product_name VARCHAR(200) NOT NULL COMMENT '产品名称',
                         product_description VARCHAR(255) COMMENT '产品描述',
                         product_category_id BIGINT COMMENT '产品类别ID', -- 外键类型需与产品类别表主键一致（BIGINT）
                         product_model VARCHAR(50) COMMENT '产品型号',
                         manufacturer_nature VARCHAR(50) COMMENT '制造商性质',
                         pro_status TINYINT DEFAULT 1 COMMENT '上架状态',
                         product_detail TEXT COMMENT '产品详细信息',
                         is_deleted TINYINT DEFAULT 0 COMMENT '是否删除标记',
                         creator VARCHAR(255) NOT NULL COMMENT '创建人',
                         create_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
                         modifier VARCHAR(255) COMMENT '修改人',
                         modify_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '修改时间',
                         PRIMARY KEY (id),
                         FOREIGN KEY (product_category_id) REFERENCES product_category(id) -- 外键关联产品类别表（BIGINT类型）
) COMMENT '产品信息表' CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- 创建轮播图表
CREATE TABLE carousel (
                          id BIGINT NOT NULL AUTO_INCREMENT COMMENT '轮播图表主键ID',
                          carousel_image VARCHAR(255) COMMENT '轮播图',
                          image_introduction VARCHAR(255) COMMENT '图片介绍',
                          validity_start DATETIME COMMENT '有效期开始时间',
                          validity_end DATETIME COMMENT '有效期结束时间',
                          is_deleted TINYINT DEFAULT 0 COMMENT '是否删除标记',
                          creator VARCHAR(255) NOT NULL COMMENT '创建人',
                          create_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
                          modifier VARCHAR(255) COMMENT '修改人',
                          modify_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '修改时间',
                          PRIMARY KEY (id)
) COMMENT '轮播图信息表' CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- 创建文档表
CREATE TABLE document (
                          id BIGINT NOT NULL AUTO_INCREMENT COMMENT '文档表主键ID',
                          article_name VARCHAR(200) NOT NULL COMMENT '文章名称',
                          article_type VARCHAR(50) COMMENT '文章类型',
                          article_detail TEXT COMMENT '文章详细内容',
                          click_count INT DEFAULT 0 COMMENT '点击量',
                          is_deleted TINYINT DEFAULT 0 COMMENT '是否删除标记',
                          creator VARCHAR(255) NOT NULL COMMENT '创建人',
                          create_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
                          modifier VARCHAR(255) COMMENT '修改人',
                          modify_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '修改时间',
                          PRIMARY KEY (id)
) COMMENT '文档信息表' CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- 创建荣誉资质表
CREATE TABLE honor (
                       id BIGINT NOT NULL AUTO_INCREMENT COMMENT '荣誉资质表主键ID',
                       honor_name VARCHAR(200) NOT NULL COMMENT '荣誉名称',
                       honor_image VARCHAR(255) NOT NULL COMMENT '荣誉图片',
                       honor_description VARCHAR(255) COMMENT '荣誉描述',
                       click_count INT DEFAULT 0 COMMENT '点击量',
                       is_deleted TINYINT DEFAULT 0 COMMENT '是否删除标记',
                       creator VARCHAR(255) NOT NULL COMMENT '创建人',
                       create_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
                       modifier VARCHAR(255) COMMENT '修改人',
                       modify_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '修改时间',
                       PRIMARY KEY (id)
) COMMENT '荣誉资质信息表' CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- 创建留言表
CREATE TABLE message (
                         id BIGINT NOT NULL AUTO_INCREMENT COMMENT '留言表主键ID',
                         consulted_product VARCHAR(200) COMMENT '咨询产品',
                         your_company VARCHAR(200) COMMENT '咨询单位',
                         your_name VARCHAR(100) NOT NULL COMMENT '咨询人姓名',
                         contact_phone VARCHAR(150) COMMENT '联系电话',
                         contact_email VARCHAR(100) COMMENT '联系邮箱',
                         province VARCHAR(100) COMMENT '所在省份',
                         detailed_address VARCHAR(255) COMMENT '详细地址',
                         additional_notes TEXT COMMENT '补充说明',
                         is_deleted TINYINT DEFAULT 0 COMMENT '是否删除标记',
                         creator VARCHAR(255) NOT NULL COMMENT '创建人',
                         create_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
                         modifier VARCHAR(255) COMMENT '修改人',
                         modify_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '修改时间',
                         PRIMARY KEY (id)
) COMMENT '留言信息表' CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- 创建售后服务案例表
CREATE TABLE after_sales_case (
                                  id BIGINT NOT NULL AUTO_INCREMENT COMMENT '售后服务案例表主键ID',
                                  case_main_image VARCHAR(255) COMMENT '案例主图',
                                  case_name VARCHAR(200) NOT NULL COMMENT '案例名称',
                                  case_description VARCHAR(500) COMMENT '案例描述',
                                  case_detail TEXT COMMENT '案例详情',
                                  customer_name VARCHAR(100) COMMENT '客户名称',
                                  project_location VARCHAR(255) COMMENT '项目地点',
                                  completion_date DATE COMMENT '完成日期',
                                  click_count INT DEFAULT 0 COMMENT '点击量',
                                  sort_value INT DEFAULT 0 COMMENT '排序值',
                                  is_deleted TINYINT DEFAULT 0 COMMENT '是否删除标记',
                                  creator VARCHAR(255) NOT NULL COMMENT '创建人',
                                  create_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
                                  modifier VARCHAR(255) COMMENT '修改人',
                                  modify_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '修改时间',
                                  PRIMARY KEY (id)
) COMMENT '售后服务案例信息表' CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;