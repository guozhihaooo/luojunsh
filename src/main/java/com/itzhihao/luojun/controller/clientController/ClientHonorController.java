package com.itzhihao.luojun.controller.clientController;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.itzhihao.luojun.common.R;
import com.itzhihao.luojun.entity.Honor;
import com.itzhihao.luojun.service.HonorService;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/client/honor")
public class ClientHonorController {
    @Autowired
    private HonorService honorService;

    /**
     * 荣誉证书分页查询
     * @param page
     * @param pageSize
     * @param name
     * @return
     */
    @GetMapping("/page")
    public R<Page> page(int page, int pageSize, String name) {
        log.info("page = {}, pageSize = {}, name = {}", page, pageSize, name);

        //构造分页构造器
        Page<Honor> pageInfo = new Page<>(page, pageSize);
        //构造条件构造器
        LambdaQueryWrapper<Honor> queryWrapper = new LambdaQueryWrapper<>();
        //添加过滤条件
        queryWrapper.like(StringUtils.isNotEmpty(name), Honor::getHonorName, name);
        queryWrapper.eq(Honor::getIsDeleted, 0);
        //添加排序条件
        queryWrapper.orderByDesc(Honor::getCreateTime);
        //执行查询
        Page<Honor> page1 = honorService.page(pageInfo, queryWrapper);
        return R.success(page1);
    }

    /**
     * 添加荣誉证书
     * @param model
     * @return
     */
    @PostMapping("/add")
    public R<String> add(@RequestBody Honor model) {
        log.info("model = {}", model);

        boolean save = honorService.save(model);
        if (save) {
            return R.success("添加成功");
        }
        return R.error("添加失败");
    }

    /**
     * 编辑荣誉证书
     * @param model
     * @return
     */
    @PutMapping("/edit")
    public R<String> edit(@RequestBody Honor model) {
        log.info("model = {}", model);

        boolean update = honorService.updateById(model);
        if (update) {
            return R.success("保存成功");
        }
        return R.error("编辑失败");
    }

    /**
     * 根据id查询荣誉详情
     * @param id
     * @return
     */
    @GetMapping("/{id}")
    public R<Honor> getById(@PathVariable Long id) {
        log.info("id = {}", id);
        Honor byId = honorService.getById(id);
        return R.success(byId);
    }

    /**
     * 荣誉资质点击量+1
     * @param id
     * @return
     */
    @PostMapping("/click/{id}")
    public R<String> addClickCount(@PathVariable Long id) {
        log.info("增加荣誉资质点击量, id = {}", id);
        Honor honor = honorService.getById(id);
        if (honor != null) {
            honor.setClickCount((honor.getClickCount() == null ? 0 : honor.getClickCount()) + 1);
            honorService.updateById(honor);
            return R.success("点击量增加成功");
        }
        return R.error("荣誉不存在");
    }

}
