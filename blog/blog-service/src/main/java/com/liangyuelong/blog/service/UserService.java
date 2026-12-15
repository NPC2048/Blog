package com.liangyuelong.blog.service;

import com.liangyuelong.blog.entity.BlogUser;

import java.util.List;

/**
 * 用户服务
 */
public interface UserService {

    BlogUser selectByUsername(String username);

    /**
     * 按邮箱查询启用状态的用户
     */
    BlogUser selectByMail(String mail);

    List<BlogUser> list();

    BlogUser getById(Long id);

    BlogUser save(BlogUser user);

    void deleteById(Long id);

    boolean existsByUsername(String username);

    boolean existsByEmail(String email);
}
