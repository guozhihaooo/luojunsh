package com.itzhihao.luojun.dto;

import com.itzhihao.luojun.entity.ProductCategory;
import lombok.Data;

import java.util.List;

@Data
public class ProCategoryDto extends ProductCategory {
    // 子分类
    private List<ProductCategory> children;
}
