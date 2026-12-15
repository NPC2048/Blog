package com.liangyuelong.blog.service;

import com.liangyuelong.blog.entity.Role;

import java.util.List;

/**
 * 角色服务
 */
public interface RoleService {

    /**
     * 查询用户拥有的角色名称
     */
    List<String> listRoleNamesByUsername(String username);

    /**
     * 查询用户拥有的角色名称
     */
    List<String> listRoleNamesByUserId(long userId);

    List<Role> list();

    Role save(Role role);
}
