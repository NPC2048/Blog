package com.liangyuelong.blog.entity;

import com.liangyuelong.blog.entity.base.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 权限
 *
 * @author yuelong.liang
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Entity
@Table(name = "blog_permission")
public class Permission extends BaseEntity {

    /**
     * 权限名称
     */
    @Column(length = 64)
    private String name;

    @Column(length = 255)
    private String url;
}
