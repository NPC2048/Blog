package com.liangyuelong.blog.service;

import com.liangyuelong.blog.entity.DBLock;

/**
 * 数据库分布式锁服务
 */
public interface DBLockService {

    DBLock getByKey(String key);

    boolean removeByKey(String key);

    DBLock save(DBLock lock);
}
