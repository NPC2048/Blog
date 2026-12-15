package com.liangyuelong.blog.entity.base;

import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * @author yuelong.liang
 */
@Data
@MappedSuperclass
public abstract class BaseEntity implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    protected long id;

    @Column(name = "create_time", nullable = false, updatable = false)
    protected Date createTime;

    @Column(name = "update_time", nullable = false)
    protected Date updateTime;

    @Column(nullable = false)
    protected short state = 1;

    @PrePersist
    protected void prePersist() {
        Date now = new Date();
        if (this.createTime == null) {
            this.createTime = now;
        }
        this.updateTime = now;
        this.state = 1;
    }

    @PreUpdate
    protected void preUpdate() {
        this.updateTime = new Date();
    }
}
