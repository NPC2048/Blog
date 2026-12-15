package com.liangyuelong.blog.service.impl;

import com.liangyuelong.blog.common.enums.StateEnum;
import com.liangyuelong.blog.dao.BlogUserRepository;
import com.liangyuelong.blog.entity.BlogUser;
import com.liangyuelong.blog.service.UserService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 用户服务实现
 */
@Service
public class UserServiceImpl implements UserService {

    private final BlogUserRepository userRepository;

    public UserServiceImpl(BlogUserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public BlogUser selectByUsername(String username) {
        return userRepository.findByUsername(username).orElse(null);
    }

    @Override
    public BlogUser selectByMail(String mail) {
        return userRepository.findByEmailAndState(mail, StateEnum.ENABLE.getCode()).orElse(null);
    }

    @Override
    public List<BlogUser> list() {
        return userRepository.findAll();
    }

    @Override
    public BlogUser getById(Long id) {
        return userRepository.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public BlogUser save(BlogUser user) {
        return userRepository.save(user);
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        userRepository.deleteById(id);
    }

    @Override
    public boolean existsByUsername(String username) {
        return userRepository.existsByUsername(username);
    }

    @Override
    public boolean existsByEmail(String email) {
        return userRepository.existsByEmail(email);
    }
}
