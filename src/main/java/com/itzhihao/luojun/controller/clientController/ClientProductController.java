package com.itzhihao.luojun.controller.clientController;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.itzhihao.luojun.common.R;
import com.itzhihao.luojun.dto.ProductDto;
import com.itzhihao.luojun.entity.Product;
import com.itzhihao.luojun.entity.ProductCategory;
import com.itzhihao.luojun.service.ProCategoryService;
import com.itzhihao.luojun.service.ProductService;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@RestController
@RequestMapping("/client/product")
public class ClientProductController {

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
        queryWrapper.select(Product::getId,Product::getProductMainImage,Product::getProductName,Product::getProductCategoryId,Product::getProductModel,Product::getManufacturerNature,Product::getProductDetail,Product::getProStatus,Product::getIsRecommended);
        queryWrapper.eq(Product::getIsDeleted,0);
        // 只查询已上架的产品
        queryWrapper.eq(Product::getProStatus,1);
        queryWrapper.like(StringUtils.isNotEmpty(name),Product::getProductName,name);
        queryWrapper.eq(StringUtils.isNotEmpty(proId),Product::getProductCategoryId,proId);
        queryWrapper.orderByDesc(Product::getCreateTime);
        Page page1 = productService.page(pageInfo, queryWrapper);
        Page<ProductDto> page2 = new Page<>();
        List<ProductDto> dtoList = (List<ProductDto>) page1.getRecords().stream()
                .map(product -> {
                    ProductDto productDto = new ProductDto();
                    BeanUtils.copyProperties(product,productDto);
                    return productDto;
                }).collect(Collectors.toList());


        //查询出产品关联分类名称
        for (ProductDto record : dtoList) {
            Long id  = record.getProductCategoryId();
            ProductCategory byId = proCategoryService.getById(id);
            if(byId != null) {
                record.setProductCategoryName(byId.getCategoryName());
            }
        }
        //将page1中的数据拷贝到page2中
        page2.setRecords(dtoList);
        page2.setTotal(page1.getTotal());

        return R.success(page2);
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
        // 检查产品是否存在且已上架
        if (product == null || product.getIsDeleted() == 1 || product.getProStatus() != 1) {
            return R.error("产品不存在或已下架");
        }
        return R.success(product);
    }

    /**
     * 查询主推产品列表
     * @param page
     * @param pageSize
     * @return
     */
    @GetMapping("/recommended")
    public R<Page> getRecommended(int page, int pageSize) {
        log.info("获取主推产品, page = {}, pageSize = {}", page, pageSize);
        Page pageInfo = new Page<>(page, pageSize);
        LambdaQueryWrapper<Product> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.select(Product::getId, Product::getProductMainImage, Product::getProductName,
                Product::getProductDescription, Product::getProductCategoryId, Product::getIsRecommended);
        queryWrapper.eq(Product::getIsDeleted, 0);
        queryWrapper.eq(Product::getProStatus, 1);
        queryWrapper.eq(Product::getIsRecommended, 1);
        queryWrapper.orderByDesc(Product::getCreateTime);
        Page result = productService.page(pageInfo, queryWrapper);
        return R.success(result);
    }


}
