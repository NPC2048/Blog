package com.liangyuelong.blog.controller;

import com.liangyuelong.blog.common.Result;
import com.liangyuelong.blog.entity.BlogUser;
import com.liangyuelong.blog.service.UserService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * @author yuelong.liang
 */
@RestController
public class MainController {

    private final UserService userService;

    public MainController(UserService userService) {
        this.userService = userService;
    }

    /**
     * 用户列表（需要 ADMIN 角色，返回字段中不包含密码）
     */
    @RequestMapping("/users")
    public Result users() {
        List<Map<String, Object>> users = new ArrayList<>();
        for (BlogUser user : userService.list()) {
            Map<String, Object> item = new LinkedHashMap<>();
            item.put("id", user.getId());
            item.put("username", user.getUsername());
            item.put("email", user.getEmail());
            item.put("state", user.getState());
            item.put("createTime", user.getCreateTime());
            item.put("updateTime", user.getUpdateTime());
            users.add(item);
        }
        return Result.success(users);
    }
}
