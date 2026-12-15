package com.liangyuelong.blog.dao;

import com.liangyuelong.blog.entity.DBLock;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

/**
 * 数据库分布式锁数据访问
 */
public interface DBLockRepository extends JpaRepository<DBLock, Long> {

    Optional<DBLock> findByDbkey(String dbkey);

    long deleteByDbkey(String dbkey);
}
