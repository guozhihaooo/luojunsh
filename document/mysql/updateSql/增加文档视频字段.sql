-- 为document表添加video_url字段
ALTER TABLE `document` ADD COLUMN `video_url` VARCHAR(500) NULL COMMENT '视频地址' AFTER `article_detail`;

ALTER TABLE product ADD COLUMN is_recommended INT DEFAULT 0 COMMENT '是否为主推产品(0:否 1:是)';

