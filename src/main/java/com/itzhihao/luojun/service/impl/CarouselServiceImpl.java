package com.itzhihao.luojun.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.itzhihao.luojun.entity.Carousel;
import com.itzhihao.luojun.mapper.CarouselMapper;
import com.itzhihao.luojun.service.CarouselService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CarouselServiceImpl extends ServiceImpl<CarouselMapper, Carousel> implements CarouselService {
    
    @Override
    public List<Carousel> getBylist() {
        return this.getBaseMapper().getByList();
    }
}