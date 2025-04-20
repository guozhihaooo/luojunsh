-- 修改用户表的字符集和排序规则
ALTER TABLE users
CONVERT TO CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;

-- 修改系统配置表的字符集和排序规则
ALTER TABLE system_config
CONVERT TO CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;

-- 修改优势表的字符集和排序规则
ALTER TABLE advantage
CONVERT TO CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;

-- 修改产品类别表的字符集和排序规则
ALTER TABLE product_category
CONVERT TO CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;

-- 修改产品表的字符集和排序规则
ALTER TABLE product
CONVERT TO CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;

-- 修改轮播图表的字符集和排序规则
ALTER TABLE carousel
CONVERT TO CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;

-- 修改文档表的字符集和排序规则
ALTER TABLE document
CONVERT TO CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;

-- 修改荣誉资质表的字符集和排序规则
ALTER TABLE honor
CONVERT TO CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;

-- 修改留言表的字符集和排序规则
ALTER TABLE message
CONVERT TO CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;