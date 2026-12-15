package com.liangyuelong.blog.dao;

import com.liangyuelong.blog.entity.ThirdPartyFile;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

/**
 * 第三方文件数据访问
 */
public interface ThirdPartyFileRepository extends JpaRepository<ThirdPartyFile, Long> {

    Optional<ThirdPartyFile> findFirstByMd5(String md5);

    boolean existsByName(String name);
}
