package com.itzhihao.luojun.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.itzhihao.luojun.entity.SystemConfig;
import com.itzhihao.luojun.mapper.SystemMapper;
import com.itzhihao.luojun.service.SystemService;
import org.springframework.stereotype.Service;

@Service
public class SystemServiceImpl extends ServiceImpl<SystemMapper, SystemConfig> implements SystemService {
}
