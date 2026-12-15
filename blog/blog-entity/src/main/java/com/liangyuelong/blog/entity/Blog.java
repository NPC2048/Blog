package com.liangyuelong.blog.entity;

import com.liangyuelong.blog.entity.base.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 博客内容实体类
 *
 * @author yuelong.liang
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Entity
@Table(name = "blog_blog")
public class Blog extends BaseEntity {

    /**
     * 标题
     */
    @Column(nullable = false, length = 255)
    private String title;

    /**
     * 内容
     */
    @Column(length = 1_000_000)
    private String content;

    /**
     * 描述
     */
    @Column(length = 1000)
    private String description;

    /**
     * 图片 id
     */
    @Column(name = "main_image_id")
    private Long mainImageId;
}
