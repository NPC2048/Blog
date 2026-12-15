package com.liangyuelong.blog.dao;

import com.liangyuelong.blog.entity.BlogUser;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

/**
 * 用户数据访问
 */
public interface BlogUserRepository extends JpaRepository<BlogUser, Long> {

    Optional<BlogUser> findByUsername(String username);

    Optional<BlogUser> findByEmailAndState(String email, short state);

    boolean existsByUsername(String username);

    boolean existsByEmail(String email);
}
