package com.liangyuelong.blog.entity;

import com.liangyuelong.blog.entity.base.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.HashSet;
import java.util.Set;

/**
 * 角色
 *
 * @author yuelong.liang
 */
@Data
@EqualsAndHashCode(callSuper = true, exclude = "permissions")
@Entity
@Table(name = "blog_role")
public class Role extends BaseEntity {

    /**
     * 角色名称
     */
    @Column(nullable = false, unique = true, length = 64)
    private String name;

    /**
     * 角色所拥有的权限
     */
    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(name = "blog_role_permission",
            joinColumns = @JoinColumn(name = "role_id"),
            inverseJoinColumns = @JoinColumn(name = "permission_id"))
    private Set<Permission> permissions = new HashSet<>();
}
