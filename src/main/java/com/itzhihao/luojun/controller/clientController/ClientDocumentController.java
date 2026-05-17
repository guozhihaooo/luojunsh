package com.itzhihao.luojun.controller.clientController;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.itzhihao.luojun.common.R;
import com.itzhihao.luojun.entity.Document;
import com.itzhihao.luojun.service.DocumentService;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/client/document")
public class ClientDocumentController {

    @Autowired
    private DocumentService documentService;

    /**
     * 文件分页查询
     * @param page
     * @param pageSize
     * @param name
     * @param articleType
     * @return
     */
    @GetMapping("/page")
    public R<Page> page(int page, int pageSize, String name, String articleType) {
        log.info("page = {}, pageSize = {}, name = {}, articleType = {}", page, pageSize, name, articleType);
        //构造分页器
        Page pageInfo = new Page(page, pageSize);
        //构造条件构造器
        LambdaQueryWrapper<Document> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.like(StringUtils.isNotEmpty(name), Document::getArticleName, name);
        queryWrapper.eq(StringUtils.isNotEmpty(articleType), Document::getArticleType, articleType);
        queryWrapper.eq(Document::getIsDeleted, 0);
        queryWrapper.orderByDesc(Document::getCreateTime);
        Page page1 = documentService.page(pageInfo, queryWrapper);

        return R.success(page1);
    }

    /**
     * 文档新增
     * @param model
     * @return
     */
    @PostMapping("/add")
    public R<String> add(@RequestBody Document model) {
        log.info("model = {}", model);
        documentService.save(model);
        return R.success("添加成功");
    }

    /**
     * 文档修改
     * @param model
     * @return
     */
    @PutMapping("/edit")
    public R<String> edit(@RequestBody Document model) {
        log.info("model = {}", model);
        documentService.updateById(model);
        return R.success("修改成功");
    }

    /**
     * 文档查询
     * @param id
     * @return
     */
    @GetMapping("/{id}")
    public R<Document> getById(@PathVariable Long id) {
        log.info("id = {}", id);
        Document document = documentService.getById(id);
        return R.success(document);
    }

    /**
     * 文章点击量+1
     * @param id
     * @return
     */
    @PostMapping("/click/{id}")
    public R<String> addClickCount(@PathVariable Long id) {
        log.info("增加文章点击量, id = {}", id);
        Document document = documentService.getById(id);
        if (document != null) {
            document.setClickCount((document.getClickCount() == null ? 0 : document.getClickCount()) + 1);
            documentService.updateById(document);
            return R.success("点击量增加成功");
        }
        return R.error("文章不存在");
    }
}
