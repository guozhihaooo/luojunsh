package com.itzhihao.luojun.controller.adminController;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.itzhihao.luojun.common.R;
import com.itzhihao.luojun.dto.ProCategoryDto;
import com.itzhihao.luojun.entity.ProductCategory;
import com.itzhihao.luojun.service.ProCategoryService;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@RestController
@RequestMapping("/admin/product_category")
public class ProCategoryController {

    @Autowired
    private ProCategoryService proCategoryService;

    /**
     * 获取树结构所有数据
     * @return
     */
    @GetMapping("/list")
    public R<List<ProCategoryDto>> getList(){
        log.info("获取产品分类树结构数据");
        //查询一级级分类数据
        LambdaQueryWrapper<ProductCategory> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(ProductCategory::getCategoryLevel,1);
        queryWrapper.eq(ProductCategory::getIsDeleted,0);
        queryWrapper.orderByAsc(ProductCategory::getSortValue);
        List<ProductCategory> list = proCategoryService.list(queryWrapper);
        //将实体类数据转到dto
        List<ProCategoryDto> proCategoryDTO = list.stream().map((item) -> {
            ProCategoryDto proCategoryDto = new ProCategoryDto();
            BeanUtils.copyProperties(item,proCategoryDto);
            LambdaQueryWrapper<ProductCategory> queryWrapperTwo = new LambdaQueryWrapper<>();
            queryWrapperTwo.eq(ProductCategory::getParentId,item.getId());
            queryWrapperTwo.eq(ProductCategory::getIsDeleted,0);
            queryWrapperTwo.orderByAsc(ProductCategory::getSortValue);
            List<ProductCategory> listTwo = proCategoryService.list(queryWrapperTwo);
            proCategoryDto.setChildren(listTwo);
            return proCategoryDto;

        }).collect(Collectors.toList());
        return R.success(proCategoryDTO);
    }

    /**
     * 获取产品分类分页数据
     * @param page
     * @param pageSize
     * @param name
     * @param proId
     * @return
     */
    @GetMapping("/page")
    public R<Page> page(int page, int pageSize, String name,String proId) {
        log.info("page = {},pageSize = {},name = {}" ,page,pageSize,name);
        //构造分页构造器
        Page pageInfo = new Page<>(page,pageSize);
        //构建条件构造器
        LambdaQueryWrapper<ProductCategory> queryWrapper = new LambdaQueryWrapper<>();
        //getParentId等于null
        if(!StringUtils.isNotEmpty(proId)){
            queryWrapper.isNull(ProductCategory::getParentId);
        }else {
            queryWrapper.eq(ProductCategory::getParentId, proId);
        }
        queryWrapper.eq(ProductCategory::getIsDeleted,0);
        queryWrapper.like(StringUtils.isNotEmpty(name),ProductCategory::getCategoryName,name);
        queryWrapper.orderByAsc(ProductCategory::getSortValue);
        Page page1 = proCategoryService.page(pageInfo, queryWrapper);

        return R.success(page1);
    }
    /**
     * 产品分类下拉列表
     * @param number
     * @return
     */
    @GetMapping("/select/{number}")
    public R<List<ProductCategory>> getSelectList(@PathVariable Long number){
        log.info("获取产品分类下拉列表数据");
        LambdaQueryWrapper<ProductCategory> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(ProductCategory::getIsDeleted,0);
        queryWrapper.eq(ProductCategory::getCategoryLevel,number);
        queryWrapper.orderByDesc(ProductCategory::getSortValue);
        List<ProductCategory> list = proCategoryService.list(queryWrapper);
        return R.success(list);
    }

    /**
     * 产品分类新增
     * @param model
     * @return
     */
    @PostMapping("/add")
    public R<String> save(@RequestBody ProductCategory model){
        log.info("保存产品分类信息:{}",model);
        proCategoryService.save(model);
        return R.success("产品分类保存成功!");
    }

    /**
     * 产品分类修改
     * @param model
     * @return
     */
    @PutMapping("/edit")
    public R<String> edit(@RequestBody ProductCategory model){
        log.info("修改产品分类信息:{}",model);
        proCategoryService.updateById(model);
        return R.success("产品分类修改成功!");
    }

    /**
     * 查询产品详情
     * @param id
     * @return
     */
    @GetMapping("/{id}")
    public R<ProductCategory> getById(@PathVariable Long id){
        log.info("根据id查询产品分类信息:{}",id);
        ProductCategory productCategory = proCategoryService.getById(id);
        return R.success(productCategory);
    }
}
