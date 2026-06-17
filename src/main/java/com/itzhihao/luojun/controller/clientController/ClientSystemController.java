package com.itzhihao.luojun.controller.clientController;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.itzhihao.luojun.common.R;
import com.itzhihao.luojun.entity.SystemConfig;
import com.itzhihao.luojun.service.SystemService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 客户端系统配置接口 — 按需返回字段优化版
 */
@Slf4j
@RestController
@RequestMapping("/client/system")
public class ClientSystemController {

    @Autowired
    private SystemService systemService;

    /**
     * 查询系统配置 — 仅返回前端实际使用的字段
     */
    @GetMapping("/model")
    public R<SystemConfig> getmodel() {
        LambdaQueryWrapper<SystemConfig> queryWrapper = new LambdaQueryWrapper<>();
        // 仅查询前端实际使用的字段
        queryWrapper.select(SystemConfig::getId, SystemConfig::getLogImg, SystemConfig::getHostImg,
                SystemConfig::getContactPhone, SystemConfig::getEmail, SystemConfig::getAddress,
                SystemConfig::getContactImg, SystemConfig::getCopyrightInfo, SystemConfig::getRecordNumber,
                SystemConfig::getAboutUs, SystemConfig::getLongImage1, SystemConfig::getLongImage2,
                SystemConfig::getLongImage3, SystemConfig::getLongImage4, SystemConfig::getLongImage5,
                SystemConfig::getLongImage6);
        queryWrapper.eq(SystemConfig::getIsDeleted, 0);

        List<SystemConfig> list = systemService.list(queryWrapper);
        if (list.size() == 0) {
            return R.error("没有数据");
        }
        SystemConfig one = list.get(0);
        return R.success(one);
    }

    /**
     * 保存或更新系统配置
     */
    @PostMapping("/save")
    public R<String> svae(@RequestBody SystemConfig systemConfig) {
        log.info(systemConfig.toString());
        boolean save = systemService.saveOrUpdate(systemConfig);
        return R.success("保存成功");
    }
}
