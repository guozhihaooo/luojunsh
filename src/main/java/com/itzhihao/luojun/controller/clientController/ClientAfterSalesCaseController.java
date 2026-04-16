package com.itzhihao.luojun.controller.clientController;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.itzhihao.luojun.common.R;
import com.itzhihao.luojun.entity.AfterSalesCase;
import com.itzhihao.luojun.service.AfterSalesCaseService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/client/afterSalesCase")
public class ClientAfterSalesCaseController {
    @Autowired
    private AfterSalesCaseService afterSalesCaseService;

    /**
     * 分页查询售后服务案例
     */
    @GetMapping("/page")
    public R<Page> page(int page, int pageSize) {
        log.info("page = {}, pageSize = {}", page, pageSize);
        Page<AfterSalesCase> pageInfo = new Page<>(page, pageSize);
        LambdaQueryWrapper<AfterSalesCase> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(AfterSalesCase::getIsDeleted, 0);
        queryWrapper.orderByDesc(AfterSalesCase::getCreateTime);
        Page<AfterSalesCase> result = afterSalesCaseService.page(pageInfo, queryWrapper);
        return R.success(result);
    }

    /**
     * 根据id查询案例详情
     */
    @GetMapping("/{id}")
    public R<AfterSalesCase> getById(@PathVariable Long id) {
        log.info("id = {}", id);
        AfterSalesCase byId = afterSalesCaseService.getById(id);
        return R.success(byId);
    }

    /**
     * 增加点击量
     */
    @PutMapping("/updateClickCount/{id}")
    public R<String> updateClickCount(@PathVariable Long id) {
        log.info("增加点击量, id = {}", id);
        AfterSalesCase byId = afterSalesCaseService.getById(id);
        if (byId != null) {
            Integer clickCount = byId.getClickCount() == null ? 0 : byId.getClickCount();
            byId.setClickCount(clickCount + 1);
            boolean update = afterSalesCaseService.updateById(byId);
            if (update) {
                return R.success("点击量更新成功");
            }
        }
        return R.error("点击量更新失败");
    }
}
