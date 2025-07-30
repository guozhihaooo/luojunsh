package com.itzhihao.luojun.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.itzhihao.luojun.entity.Carousel;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface CarouselMapper extends BaseMapper<Carousel> {
    List<Carousel> getByList();
}
