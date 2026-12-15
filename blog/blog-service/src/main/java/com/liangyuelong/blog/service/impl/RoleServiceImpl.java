package com.liangyuelong.blog.service.impl;

import com.liangyuelong.blog.dao.RoleRepository;
import com.liangyuelong.blog.entity.Role;
import com.liangyuelong.blog.service.RoleService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 角色服务实现
 */
@Service
public class RoleServiceImpl implements RoleService {

    private final RoleRepository roleRepository;

    public RoleServiceImpl(RoleRepository roleRepository) {
        this.roleRepository = roleRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<String> listRoleNamesByUsername(String username) {
        return roleRepository.findRoleNamesByUsername(username);
    }

    @Override
    @Transactional(readOnly = true)
    public List<String> listRoleNamesByUserId(long userId) {
        return roleRepository.findRoleNamesByUserId(userId);
    }

    @Override
    public List<Role> list() {
        return roleRepository.findAll();
    }

    @Override
    @Transactional
    public Role save(Role role) {
        return roleRepository.save(role);
    }
}
