package com.liangyuelong.blog.dao;

import com.liangyuelong.blog.entity.Permission;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * 权限数据访问
 */
public interface PermissionRepository extends JpaRepository<Permission, Long> {
}
