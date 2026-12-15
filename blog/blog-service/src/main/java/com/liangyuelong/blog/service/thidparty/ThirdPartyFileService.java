package com.liangyuelong.blog.service.thidparty;

import com.liangyuelong.blog.entity.ThirdPartyFile;

/**
 * 第三方文件服务
 */
public interface ThirdPartyFileService {

    /**
     * 保存文件记录，文件名已存在时不重复保存
     */
    boolean save(ThirdPartyFile file);

    boolean exists(String name);

    ThirdPartyFile getByMd5(String md5);
}
