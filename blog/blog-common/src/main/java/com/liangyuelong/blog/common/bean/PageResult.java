package com.liangyuelong.blog.common.bean;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

/**
 * 分页结果，字段与旧版分页对象保持兼容（records / total / size / current / pages）
 *
 * @param <T> 记录类型
 */
@Data
@AllArgsConstructor
public class PageResult<T> {

    /**
     * 当前页数据
     */
    private List<T> records;

    /**
     * 总记录数
     */
    private long total;

    /**
     * 每页条数
     */
    private long size;

    /**
     * 当前页码
     */
    private long current;

    /**
     * 总页数
     */
    private long pages;
}
