package com.itzhihao.luojun.entity;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.TableField;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
public class SystemConfig implements Serializable {
    private static final long serialVersionUID = 1L;

    private Long id;

    private String logImg;

    private String hostImg;

    private String contactPhone;

    private String email;

    private String address;

    private String contactImg;

    private String copyrightInfo;

    private String recordNumber;

    private String aboutUs;

    private String longImage1;

    private String longImage2;

    private String longImage3;

    private String longImage4;

    private String longImage5;

    private String longImage6;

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
