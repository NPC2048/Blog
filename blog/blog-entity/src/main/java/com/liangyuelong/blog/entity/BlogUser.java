package com.liangyuelong.blog.entity;

import com.liangyuelong.blog.entity.base.BaseVersionEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.Set;

/**
 * @author yuelong.liang
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Entity
@Table(name = "blog_user")
public class BlogUser extends BaseVersionEntity {

    /**
     * 用户名
     */
    @Column(nullable = false, unique = true, length = 64)
    private String username;

    /**
     * 密码
     */
    @Column(nullable = false, length = 255)
    private String password;

    /**
     * 邮箱
     */
    @Column(nullable = false, unique = true, length = 128)
    private String email;

    /**
     * token
     */
    @Transient
    private String token;

    /**
     * 用户所拥有的角色
     */
    @Transient
    private Set<Role> roles;
}
