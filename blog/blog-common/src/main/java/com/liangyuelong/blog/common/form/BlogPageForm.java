package com.liangyuelong.blog.common.form;

import lombok.Data;

/**
 * 博客分页查询表单
 * 字段名与前端分页参数保持兼容（current / size）
 *
 * @author yuelong.liang
 */
@Data
public class BlogPageForm {

    /**
     * 标题
     */
    private String title;

    /**
     * 内容
     */
    private String content;

    /**
     * 当前页，从 1 开始
     */
    private long current = 1;

    /**
     * 每页条数
     */
    private long size = 10;
}
