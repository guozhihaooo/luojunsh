package com.itzhihao.luojun.common;

import com.baomidou.mybatisplus.core.handlers.MetaObjectHandler;
import lombok.extern.slf4j.Slf4j;
import org.apache.ibatis.reflection.MetaObject;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

/**
 * 用于对表中公共字段的自动填充
 */
@Component
@Slf4j
public class MyMetaObjecthandler implements MetaObjectHandler {
    @Override
    public void insertFill(MetaObject metaObject) {
        log.info(metaObject.toString());
        log.info("公共字段填充【insert】");
        metaObject.setValue("createTime", LocalDateTime.now());
        metaObject.setValue("modifyTime", LocalDateTime.now());
        // 如果 creator 为空，则填充默认值 0（匿名用户）
        if (metaObject.getValue("creator") == null) {
            metaObject.setValue("creator", 0L);
        } else {
            metaObject.setValue("creator", BaseContext.getCurrentId());
        }
        if (metaObject.getValue("modifier") == null) {
            metaObject.setValue("modifier", 0L);
        } else {
            metaObject.setValue("modifier", BaseContext.getCurrentId());
        }
    }

    @Override
    public void updateFill(MetaObject metaObject) {
        log.info(metaObject.toString());
        log.info("公共字段填充【update】");
        metaObject.setValue("modifyTime", LocalDateTime.now());
        metaObject.setValue("modifier", BaseContext.getCurrentId());
    }
}
