package com.itzhihao.luojun.entity;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.TableField;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
public class Product implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long id;

    private String productMainImage;

    private String productName;

    private String productDescription;

    private Long productCategoryId;
    private String productCategoryName;

    private String productModel;

    private String manufacturerNature;

    private Integer proStatus = 1;

    private String productDetail;

    private Integer isDeleted = 0;

    @TableField(fill = FieldFill.INSERT)

    private String creator;

    @TableField(fill = FieldFill.INSERT)

    private LocalDateTime createTime;

    @TableField(fill = FieldFill.INSERT_UPDATE)

    private String modifier;

    @TableField(fill = FieldFill.INSERT_UPDATE)

    private LocalDateTime modifyTime;
}
