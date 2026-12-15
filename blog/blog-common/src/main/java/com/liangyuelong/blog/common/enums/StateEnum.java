package com.liangyuelong.blog.common.enums;

import lombok.Getter;
import lombok.Setter;

/**
 * 状态枚举类
 *
 * @author yuelong.liang
 */
public enum StateEnum {

    // 启用
    ENABLE((short) 1),
    // 禁用
    DISABLE((short) 0);

    @Getter
    @Setter
    private short code;

    StateEnum(short code) {
        this.code = code;
    }
}
