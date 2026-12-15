package com.liangyuelong.blog.entity;

import com.liangyuelong.blog.entity.base.BaseVersionEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 基于数据库的分布式锁
 *
 * @author yuelong.liang
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Entity
@Table(name = "dblock")
public class DBLock extends BaseVersionEntity {

    /**
     * 唯一
     */
    @Column(name = "dbkey", nullable = false, unique = true, length = 128)
    private String dbkey;

    /**
     * 有效时间（秒）
     */
    @Column(nullable = false)
    private int expire;
}
