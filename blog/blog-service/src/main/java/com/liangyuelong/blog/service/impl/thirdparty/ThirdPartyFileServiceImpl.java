package com.liangyuelong.blog.service.impl.thirdparty;

import com.liangyuelong.blog.dao.ThirdPartyFileRepository;
import com.liangyuelong.blog.entity.ThirdPartyFile;
import com.liangyuelong.blog.service.thidparty.ThirdPartyFileService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * 第三方文件服务实现
 */
@Service
public class ThirdPartyFileServiceImpl implements ThirdPartyFileService {

    private final ThirdPartyFileRepository thirdPartyFileRepository;

    public ThirdPartyFileServiceImpl(ThirdPartyFileRepository thirdPartyFileRepository) {
        this.thirdPartyFileRepository = thirdPartyFileRepository;
    }

    @Override
    @Transactional
    public boolean save(ThirdPartyFile file) {
        if (exists(file.getName())) {
            return false;
        }
        thirdPartyFileRepository.save(file);
        return true;
    }

    @Override
    public boolean exists(String name) {
        return thirdPartyFileRepository.existsByName(name);
    }

    @Override
    public ThirdPartyFile getByMd5(String md5) {
        return thirdPartyFileRepository.findFirstByMd5(md5).orElse(null);
    }
}
