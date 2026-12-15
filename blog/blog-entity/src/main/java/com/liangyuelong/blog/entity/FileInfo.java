package com.liangyuelong.blog.entity;

import com.liangyuelong.blog.entity.base.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 文件信息实体类
 *
 * @author yuelong.liang
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Entity
@Table(name = "blog_file_info")
public class FileInfo extends BaseEntity {

    /**
     * 文件名
     */
    @Column(length = 255)
    private String name;

    /**
     * 文件路径
     */
    @Column(length = 500)
    private String path;

    /**
     * 拓展名
     */
    @Column(length = 32)
    private String ext;

    /**
     * 文件类型
     */
    @Column(name = "content_type", length = 128)
    private String contentType;

    /**
     * md5
     */
    @Column(length = 64)
    private String md5;

    /**
     * 文件大小
     */
    private Integer size;
}
