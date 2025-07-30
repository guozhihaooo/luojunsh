package com.itzhihao.luojun.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.itzhihao.luojun.entity.Carousel;

import java.util.List;

public interface CarouselService extends IService<Carousel> {
    List<Carousel> getBylist();
}
