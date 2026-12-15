package com.liangyuelong.blog.service.impl;

import com.liangyuelong.blog.dao.DBLockRepository;
import com.liangyuelong.blog.entity.DBLock;
import com.liangyuelong.blog.service.DBLockService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * 数据库分布式锁服务实现
 */
@Service
public class DBLockServiceImpl implements DBLockService {

    private final DBLockRepository dblockRepository;

    public DBLockServiceImpl(DBLockRepository dblockRepository) {
        this.dblockRepository = dblockRepository;
    }

    @Override
    public DBLock getByKey(String key) {
        return dblockRepository.findByDbkey(key).orElse(null);
    }

    @Override
    @Transactional
    public boolean removeByKey(String key) {
        return dblockRepository.deleteByDbkey(key) > 0;
    }

    @Override
    @Transactional
    public DBLock save(DBLock lock) {
        return dblockRepository.save(lock);
    }
}
