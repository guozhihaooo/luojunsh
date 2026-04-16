package com.itzhihao.luojun.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.itzhihao.luojun.entity.Message;
import com.itzhihao.luojun.mapper.MessageMapper;
import com.itzhihao.luojun.service.MessageService;
import org.springframework.stereotype.Service;

@Service
public class MessageServiceImpl extends ServiceImpl<MessageMapper, Message> implements MessageService {
}
