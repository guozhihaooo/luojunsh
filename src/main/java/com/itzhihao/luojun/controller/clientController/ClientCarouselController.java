package com.itzhihao.luojun.controller.clientController;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.itzhihao.luojun.common.R;
import com.itzhihao.luojun.entity.Carousel;
import com.itzhihao.luojun.service.CarouselService;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/client/carousel")
@Component("clientCarouselController")
public class ClientCarouselController {

    @Autowired
    private CarouselService carouselService;

    /**
     * 轮播图分页查询
     * @param page
     * @param pageSize
     * @param name
     * @return
     */
    @GetMapping("/page")
    public R<Page> page(int page, int pageSize, String name) {
        log.info("轮播分页列表page = {},pageSize = {},name = {}",page,pageSize,name);
        Page pageInfo = new Page(page,pageSize);
        //构建条件构造器
        LambdaQueryWrapper<Carousel> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(Carousel::getIsDeleted,0);
        queryWrapper.like(StringUtils.isNotEmpty(name),Carousel::getImageIntroduction,name);
        queryWrapper.orderByDesc(Carousel::getCreateTime);
        Page page1 = carouselService.page(pageInfo, queryWrapper);

        return R.success(page1);
    }
    @GetMapping("/list")
    public R<List<Carousel>> getList(){
        List<Carousel> list = carouselService.getBylist();
        return R.success(list);
    }

    /**
     * 新增轮播图
     * @param model
     * @return
     */
    @PostMapping("/add")
    public R<String> save(@RequestBody Carousel model) {
        log.info("轮播图添加model = {}",model);
        carouselService.save(model);
        return R.success("轮播图添加成功");
    }

    /**
     * 修改轮播图
     * @param model
     * @return
     */
    @PutMapping("/edit")
    public R<String> edit(@RequestBody Carousel model) {
        log.info("轮播图修改model = {}",model);
        carouselService.updateById(model);
        return R.success("轮播图修改成功");
    }

    /**
     * 根据id轮播图查询
     * @param id
     * @return
     */
    @GetMapping("/{id}")
    public R<Carousel> getById(@PathVariable Long id) {
        log.info("轮播图查询id = {}",id);
        Carousel carousel = carouselService.getById(id);
        return R.success(carousel);
    }
}
