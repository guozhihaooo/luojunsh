package com.itzhihao.luojun.controller.adminController;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.itzhihao.luojun.common.R;
import com.itzhihao.luojun.entity.AfterSalesCase;
import com.itzhihao.luojun.service.AfterSalesCaseService;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@Slf4j
@RestController
@RequestMapping("/admin/afterSalesCase")
public class AfterSalesCaseController {
    @Autowired
    private AfterSalesCaseService afterSalesCaseService;

    /**
     * 售后服务案例分页查询
     */
    @GetMapping("/page")
    public R<Page> page(int page, int pageSize, String customerName, 
                        @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate startDate,
                        @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate endDate) {
        log.info("page = {}, pageSize = {}, customerName = {}, startDate = {}, endDate = {}", 
                page, pageSize, customerName, startDate, endDate);

        Page<AfterSalesCase> pageInfo = new Page<>(page, pageSize);
        LambdaQueryWrapper<AfterSalesCase> queryWrapper = new LambdaQueryWrapper<>();
        
        queryWrapper.like(StringUtils.isNotEmpty(customerName), 
                         AfterSalesCase::getCustomerName, customerName);
        queryWrapper.ge(startDate != null, AfterSalesCase::getCompletionDate, startDate);
        queryWrapper.le(endDate != null, AfterSalesCase::getCompletionDate, endDate);
        queryWrapper.eq(AfterSalesCase::getIsDeleted, 0);
        queryWrapper.orderByDesc(AfterSalesCase::getCreateTime);
        
        Page<AfterSalesCase> result = afterSalesCaseService.page(pageInfo, queryWrapper);
        return R.success(result);
    }

    /**
     * 添加售后服务案例
     */
    @PostMapping("/add")
    public R<String> add(@RequestBody AfterSalesCase model) {
        log.info("model = {}", model);
        boolean save = afterSalesCaseService.save(model);
        if (save) {
            return R.success("添加成功");
        }
        return R.error("添加失败");
    }

    /**
     * 编辑售后服务案例
     */
    @PutMapping("/edit")
    public R<String> edit(@RequestBody AfterSalesCase model) {
        log.info("model = {}", model);
        boolean update = afterSalesCaseService.updateById(model);
        if (update) {
            return R.success("保存成功");
        }
        return R.error("编辑失败");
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
}
