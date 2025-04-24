package com.itzhihao.luojun.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.itzhihao.luojun.entity.ProductCategory;
import com.itzhihao.luojun.mapper.ProCategoryMapper;
import com.itzhihao.luojun.service.ProCategoryService;
import org.springframework.stereotype.Service;

@Service
public class ProCategoryServiceImpl extends ServiceImpl<ProCategoryMapper, ProductCategory> implements ProCategoryService {
}
