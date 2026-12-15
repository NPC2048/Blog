package com.liangyuelong.blog.service.impl;

import com.liangyuelong.blog.dao.PermissionRepository;
import com.liangyuelong.blog.entity.Permission;
import com.liangyuelong.blog.service.PermissionService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 权限服务实现
 */
@Service
public class PermissionServiceImpl implements PermissionService {

    private final PermissionRepository permissionRepository;

    public PermissionServiceImpl(PermissionRepository permissionRepository) {
        this.permissionRepository = permissionRepository;
    }

    @Override
    public List<Permission> list() {
        return permissionRepository.findAll();
    }

    @Override
    @Transactional
    public Permission save(Permission permission) {
        return permissionRepository.save(permission);
    }
}
