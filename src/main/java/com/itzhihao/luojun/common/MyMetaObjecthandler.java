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
        metaObject.setValue("creator", BaseContext.getCurrentId());
        metaObject.setValue("modifier", BaseContext.getCurrentId());
    }

    @Override
    public void updateFill(MetaObject metaObject) {
        log.info(metaObject.toString());
        log.info("公共字段填充【update】");
        metaObject.setValue("modifyTime", LocalDateTime.now());
        metaObject.setValue("modifier", BaseContext.getCurrentId());
    }
}
