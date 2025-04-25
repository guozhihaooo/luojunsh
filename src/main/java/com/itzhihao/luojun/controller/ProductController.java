package com.itzhihao.luojun.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.itzhihao.luojun.common.R;
import com.itzhihao.luojun.entity.Product;
import com.itzhihao.luojun.entity.ProductCategory;
import com.itzhihao.luojun.service.ProCategoryService;
import com.itzhihao.luojun.service.ProductService;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/product")
public class ProductController {

    @Autowired
    private ProductService productService;

    @Autowired
    private ProCategoryService proCategoryService;


    @GetMapping("/page")
    public R<Page> page(int page, int pageSize, String name, String proId) {
        log.info("page = {},pageSize = {},name = {},proId = {}",page,pageSize,name,proId);
        //构造分页构造器
        Page pageInfo = new Page<>(page,pageSize);
        //构造条件构造器
        LambdaQueryWrapper<Product> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(Product::getIsDeleted,0);
        queryWrapper.like(StringUtils.isNotEmpty(name),Product::getProductName,name);
        queryWrapper.eq(StringUtils.isNotEmpty(proId),Product::getProductCategoryId,proId);
        queryWrapper.orderByDesc(Product::getCreateTime);
        Page<Product> page1 = productService.page(pageInfo, queryWrapper);
        //查询出产品关联分类名称
        for (Object record : page1.getRecords()) {
            Long id  = ((Product) record).getProductCategoryId();
            ProductCategory byId = proCategoryService.getById(id);
            ((Product) record).setProductCategoryName(byId.getCategoryName());
        }

        return R.success(page1);
    }

    /**
     * 新增产品
     * @param model
     * @return
     */
    @PostMapping("/add")
    public R<String> save(@RequestBody Product model) {
        log.info("新增入参数据 = {}",model);
        productService.save(model);
        return R.success("新增产品成功");
    }

    /**
     * 修改产品
     * @param model
     * @return
     */
    @PutMapping("/edit")
    public R<String> edit(@RequestBody Product model) {
        log.info("修改数据 = {}",model);
        productService.updateById(model);
        return R.success("修改产品成功");
    }

    /**
     * 根据id查询产品
     * @param id
     * @return
     */
    @GetMapping("/{id}")
    public R<Product> getById(@PathVariable Long id) {
        log.info("根据id查询产品信息 = {}",id);
        Product product = productService.getById(id);
        return R.success(product);
    }


}
