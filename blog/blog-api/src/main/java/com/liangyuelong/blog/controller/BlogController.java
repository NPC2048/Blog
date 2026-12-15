package com.liangyuelong.blog.controller;

import com.liangyuelong.blog.common.Result;
import com.liangyuelong.blog.common.form.BlogPageForm;
import com.liangyuelong.blog.service.BlogService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 博客 controller
 *
 * @author yuelong.liang
 */
@RestController
@RequestMapping("/blog")
public class BlogController {

    private final BlogService blogService;

    public BlogController(BlogService blogService) {
        this.blogService = blogService;
    }

    /**
     * 分页查询博客
     *
     * @param form 表单
     * @return blog
     */
    @RequestMapping("/list")
    public Result list(BlogPageForm form) {
        return Result.success(blogService.page(form));
    }

    @RequestMapping("/search")
    public Result search(BlogPageForm form) {
        return Result.success(blogService.page(form));
    }
}
