package com.liangyuelong.blog.entity;

import com.liangyuelong.blog.entity.base.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 第三方文件信息
 * 存储在云服务的文件的基本信息
 *
 * @author yuelong.liang
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Entity
@Table(name = "blog_third_party_file")
public class ThirdPartyFile extends BaseEntity {

    /**
     * 文件名
     */
    @Column(length = 255)
    private String name;

    /**
     * 源文件名
     */
    @Column(name = "origin_name", length = 255)
    private String originName;

    /**
     * 文件类型
     */
    @Column(name = "content_type", length = 128)
    private String contentType;

    /**
     * 文件拓展名
     */
    @Column(length = 32)
    private String ext;

    /**
     * MD5 值
     */
    @Column(length = 64)
    private String md5;
}
