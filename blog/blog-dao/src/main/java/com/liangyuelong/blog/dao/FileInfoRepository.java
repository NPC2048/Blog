package com.liangyuelong.blog.dao;

import com.liangyuelong.blog.entity.FileInfo;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * 文件信息数据访问
 */
public interface FileInfoRepository extends JpaRepository<FileInfo, Long> {
}
