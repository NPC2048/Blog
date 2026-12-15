package com.liangyuelong.blog.config.security;

import com.liangyuelong.blog.common.enums.StateEnum;
import com.liangyuelong.blog.entity.BlogUser;
import com.liangyuelong.blog.service.RoleService;
import com.liangyuelong.blog.service.UserService;
import org.apache.commons.lang3.StringUtils;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/**
 * UserDetailsService 实现
 *
 * @author yuelong.liang
 */
@Component
public class UserDetailsServiceImpl implements UserDetailsService {

    private final UserService userService;

    private final RoleService roleService;

    public UserDetailsServiceImpl(UserService userService, RoleService roleService) {
        this.userService = userService;
        this.roleService = roleService;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        BlogUser user = userService.selectByUsername(username);
        if (user == null || user.getState() != StateEnum.ENABLE.getCode()) {
            throw new UsernameNotFoundException("用户不存在");
        }
        Collection<GrantedAuthority> authorities = new ArrayList<>();
        List<String> roles = roleService.listRoleNamesByUsername(username);
        if (roles != null) {
            for (String role : roles) {
                if (StringUtils.isNotBlank(role)) {
                    // 兼容旧库中角色名是否带 ROLE_ 前缀两种写法
                    String authority = role.startsWith("ROLE_") ? role : "ROLE_" + role;
                    authorities.add(new SimpleGrantedAuthority(authority));
                }
            }
        }
        return User.withUsername(username)
                .password(user.getPassword())
                .authorities(authorities)
                .build();
    }
}
