package com.liangyuelong.blog.entity.base;

import jakarta.persistence.Column;
import jakarta.persistence.MappedSuperclass;
import jakarta.persistence.Version;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 有乐观锁的基础实体类
 *
 * @author yuelong.liang
 */
@Data
@EqualsAndHashCode(callSuper = true)
@MappedSuperclass
public class BaseVersionEntity extends BaseEntity {

    @Version
    @Column(nullable = false)
    protected int version;
}
