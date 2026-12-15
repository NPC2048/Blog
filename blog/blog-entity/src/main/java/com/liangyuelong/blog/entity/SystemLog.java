package com.liangyuelong.blog.entity;

import com.liangyuelong.blog.entity.base.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 存储系统日志（预留实体，暂未映射数据库表）
 *
 * @author yuelong.liang
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class SystemLog extends BaseEntity {
}
