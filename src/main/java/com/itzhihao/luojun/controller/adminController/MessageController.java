package com.itzhihao.luojun.controller.adminController;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.itzhihao.luojun.common.R;
import com.itzhihao.luojun.entity.Message;
import com.itzhihao.luojun.service.MessageService;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/admin/message")
public class MessageController {

    @Autowired
    private MessageService messageService;

    /**
     * 留言分页查询
     * @param page
     * @param pageSize
     * @param startTime 开始时间
     * @param endTime 结束时间
     * @return
     */
    @GetMapping("/page")
    public R<Page> page(int page, int pageSize, String startTime, String endTime) {
        log.info("page = {}, pageSize = {}, startTime = {}, endTime = {}", page, pageSize, startTime, endTime);
        Page pageInfo = new Page(page, pageSize);
        LambdaQueryWrapper<Message> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(Message::getIsDeleted, 0);
        // 时间范围查询
        if (StringUtils.isNotEmpty(startTime)) {
            queryWrapper.ge(Message::getCreateTime, startTime + " 00:00:00");
        }
        if (StringUtils.isNotEmpty(endTime)) {
            queryWrapper.le(Message::getCreateTime, endTime + " 23:59:59");
        }
        queryWrapper.orderByDesc(Message::getCreateTime);
        Page pageResult = messageService.page(pageInfo, queryWrapper);
        return R.success(pageResult);
    }

    /**
     * 删除留言（逻辑删除）
     * @param id
     * @return
     */
    @DeleteMapping("/{id}")
    public R<String> delete(@PathVariable Long id) {
        log.info("删除留言，id = {}", id);
        Message message = new Message();
        message.setId(id);
        message.setIsDeleted(1);
        messageService.updateById(message);
        return R.success("删除成功");
    }
}
