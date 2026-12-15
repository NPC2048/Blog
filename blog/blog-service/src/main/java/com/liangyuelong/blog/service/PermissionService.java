package com.liangyuelong.blog.service;

import com.liangyuelong.blog.entity.Permission;

import java.util.List;

/**
 * 权限服务
 */
public interface PermissionService {

    List<Permission> list();

    Permission save(Permission permission);
}
