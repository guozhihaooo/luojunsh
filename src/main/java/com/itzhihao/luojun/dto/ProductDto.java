package com.itzhihao.luojun.dto;

import com.itzhihao.luojun.entity.Product;
import lombok.Data;


@Data
public class ProductDto extends Product {

    private String productCategoryName;
}
