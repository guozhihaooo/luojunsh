package com.itzhihao.luojun.entity;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.TableField;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class AfterSalesCase implements Serializable {
    private static final long serialVersionUID = 1L;

    private Long id;

    private String caseMainImage;

    private String caseName;

    private String caseDescription;

    private String caseDetail;

    private String customerName;

    private String projectLocation;

    private LocalDate completionDate;

    private Integer clickCount;

    private Integer sortValue;

    private Integer isDeleted;

    @TableField(fill = FieldFill.INSERT)
    private Long creator;

    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    @TableField(fill = FieldFill.INSERT_UPDATE)
    private Long modifier;

    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime modifyTime;
}
