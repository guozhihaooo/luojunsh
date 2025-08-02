package com.itzhihao.luojun.controller.clientController;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.itzhihao.luojun.common.R;
import com.itzhihao.luojun.entity.SystemConfig;
import com.itzhihao.luojun.service.SystemService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/client/system")
public class ClientSystemController {

    @Autowired
    private SystemService systemService;

    /**
     * 查询系统数据
     */
    @GetMapping("/model")
    public R<SystemConfig> getmodel() {
        LambdaQueryWrapper<SystemConfig> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(SystemConfig::getIsDeleted,0);
        List<SystemConfig> list = systemService.list(queryWrapper);
        if(list.size() == 0) {
            return R.error("没有数据");
        }
        //获取集合中第一条数据赋值到实体类
        SystemConfig one =  list.get(0);
        return R.success(one);
    }
    /**
     * 保存或者更新数据
     */
    @PostMapping("/save")
    public R<String> svae(@RequestBody SystemConfig systemConfig) {
        log.info(systemConfig.toString());
        boolean save = systemService.saveOrUpdate(systemConfig);
        return R.success("保存成功");
    }


}
