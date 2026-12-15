package com.liangyuelong.blog.service.impl;

import com.liangyuelong.blog.common.bean.PageResult;
import com.liangyuelong.blog.common.form.BlogPageForm;
import com.liangyuelong.blog.dao.BlogRepository;
import com.liangyuelong.blog.entity.Blog;
import com.liangyuelong.blog.entity.QBlog;
import com.liangyuelong.blog.service.BlogService;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.jpa.impl.JPAQueryFactory;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 博客服务实现（基于 Spring Data JPA + QueryDSL）
 */
@Service
public class BlogServiceImpl implements BlogService {

    private final BlogRepository blogRepository;

    private final JPAQueryFactory queryFactory;

    public BlogServiceImpl(BlogRepository blogRepository, JPAQueryFactory queryFactory) {
        this.blogRepository = blogRepository;
        this.queryFactory = queryFactory;
    }

    @Override
    public PageResult<Blog> page(BlogPageForm form) {
        QBlog qBlog = QBlog.blog;
        BooleanBuilder where = new BooleanBuilder();
        if (StringUtils.isNotBlank(form.getTitle())) {
            where.and(qBlog.title.containsIgnoreCase(form.getTitle()));
        }
        if (StringUtils.isNotBlank(form.getContent())) {
            where.and(qBlog.content.containsIgnoreCase(form.getContent()));
        }
        long current = Math.max(form.getCurrent(), 1);
        long size = form.getSize() <= 0 ? 10 : form.getSize();
        Long total = queryFactory.select(qBlog.count()).from(qBlog).where(where).fetchOne();
        long totalCount = total == null ? 0L : total;
        List<Blog> records = queryFactory.selectFrom(qBlog)
                .where(where)
                .orderBy(qBlog.id.desc())
                .offset((current - 1) * size)
                .limit(size)
                .fetch();
        long pages = (totalCount + size - 1) / size;
        return new PageResult<>(records, totalCount, size, current, pages);
    }

    @Override
    public Blog getById(Long id) {
        return blogRepository.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public Blog save(Blog blog) {
        return blogRepository.save(blog);
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        blogRepository.deleteById(id);
    }
}
