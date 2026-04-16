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