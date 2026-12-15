package com.liangyuelong.blog.service;

import com.liangyuelong.blog.common.bean.PageResult;
import com.liangyuelong.blog.common.form.BlogPageForm;
import com.liangyuelong.blog.entity.Blog;

/**
 * 博客服务
 */
public interface BlogService {

    /**
     * 分页查询（支持按标题、内容模糊筛选）
     */
    PageResult<Blog> page(BlogPageForm form);

    Blog getById(Long id);

    Blog save(Blog blog);

    void deleteById(Long id);
}
