package com.itzhihao.luojun.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.itzhihao.luojun.entity.Document;
import com.itzhihao.luojun.mapper.DocumentMapper;
import com.itzhihao.luojun.service.DocumentService;
import org.springframework.stereotype.Service;

@Service
public class DocumentServiceImpl extends ServiceImpl<DocumentMapper, Document> implements DocumentService {
}
