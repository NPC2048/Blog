package com.liangyuelong.blog.controller;

import com.liangyuelong.blog.common.Result;
import com.liangyuelong.blog.common.constant.CacheKeyConstants;
import com.liangyuelong.blog.common.constant.GlobalConstants;
import com.liangyuelong.blog.common.constant.SymbolConstants;
import com.liangyuelong.blog.common.enums.MailTemplateEnum;
import com.liangyuelong.blog.common.enums.StateEnum;
import com.liangyuelong.blog.common.form.LoginForm;
import com.liangyuelong.blog.common.form.RegisterForm;
import com.liangyuelong.blog.config.security.InMemoryAuthStore;
import com.liangyuelong.blog.config.security.JwtTokenService;
import com.liangyuelong.blog.entity.BlogUser;
import com.liangyuelong.blog.service.UserService;
import com.liangyuelong.blog.utils.EmailUtils;
import com.liangyuelong.blog.utils.VerifyCodeUtils;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.http.MediaType;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import java.awt.image.BufferedImage;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.TimeUnit;

/**
 * 登录相关 controller
 *
 * @author yuelong.liang
 */
@RestController
@Slf4j
public class UserController {

    private final UserService userService;

    private final PasswordEncoder passwordEncoder;

    private final JwtTokenService jwtTokenService;

    private final InMemoryAuthStore authStore;

    public UserController(UserService userService, PasswordEncoder passwordEncoder,
                          JwtTokenService jwtTokenService, InMemoryAuthStore authStore) {
        this.userService = userService;
        this.passwordEncoder = passwordEncoder;
        this.jwtTokenService = jwtTokenService;
        this.authStore = authStore;
    }

    /**
     * 注册功能
     * 1.验证基本输入信息
     * 2.校验邮箱验证码
     * 3.密码加密后保存用户
     *
     * @param form 邮箱注册表单
     * @return Result
     */
    @PostMapping("/register_for_email")
    public Result registerForEmail(@Valid RegisterForm form) {
        // 判断用户是否已存在
        if (userService.existsByUsername(form.getUsername())) {
            return Result.failed("该用户名已存在，请更换用户名");
        }
        if (userService.existsByEmail(form.getEmail())) {
            return Result.failed("该邮箱已注册");
        }
        // 判断密码
        if (!StringUtils.equals(form.getPassword(), form.getConfirmPassword())) {
            return Result.failed("两次密码输入不一致");
        }
        // 取邮箱验证码
        String key = CacheKeyConstants.REGISTER + form.getEmail();
        String verifyCode = authStore.get(key);
        // 如果验证码不存在或与提交的不一致，返回验证码错误
        if (StringUtils.isEmpty(verifyCode) || !verifyCode.equals(form.getVerifyCode())) {
            return Result.failed("验证码错误");
        }
        // 新增用户
        BlogUser user = new BlogUser();
        user.setUsername(form.getUsername());
        user.setEmail(form.getEmail());
        user.setPassword(passwordEncoder.encode(form.getPassword()));
        userService.save(user);
        // 删除该邮箱验证码
        authStore.delete(key);
        log.info("insert user: " + form.getUsername() + ", " + user.getEmail());
        // 注册成功后直接返回登录 token
        return Result.success((Object) jwtTokenService.createToken(user.getUsername()));
    }

    /**
     * 给指定邮箱发送验证码
     * 发送后存入内存
     *
     * @param form 注册表单
     * @return Result
     */
    @PostMapping("/send_mail_verify_code")
    public Result sendMailVerifyCode(@Valid RegisterForm form) {
        // 判断邮箱是否存在
        if (userService.existsByEmail(form.getEmail())) {
            return Result.failed("该邮箱已注册");
        }
        // 随机生成 6 位验证码
        String verifyCode = String.format("%06d", ThreadLocalRandom.current().nextInt(1_000_000));
        // 发送邮件
        boolean result = EmailUtils.sendTemplate(form.getEmail(), MailTemplateEnum.VERIFY_CODE, verifyCode, 6);
        if (!result) {
            return Result.failed("发送失败，请稍后重试");
        }
        // 发送成功，存入内存，6 分钟有效
        String key = CacheKeyConstants.REGISTER + form.getEmail();
        authStore.put(key, verifyCode, TimeUnit.MINUTES.toSeconds(6));
        return Result.SUCCESS;
    }

    /**
     * 验证码获取接口（登录失败次数过多时使用）
     */
    @PostMapping(value = "/verify_code", produces = MediaType.IMAGE_JPEG_VALUE)
    public BufferedImage verifyCode(String username) {
        if (StringUtils.isBlank(username)) {
            throw new com.liangyuelong.blog.common.NoLogException("用户名不能为空");
        }
        // 生成验证码
        BufferedImage image = new BufferedImage(200, 68, BufferedImage.TYPE_4BYTE_ABGR);
        String verifyCode = VerifyCodeUtils.drawRandomText(200, 68, image);
        // 存到内存，3 分钟有效
        authStore.put(GlobalConstants.VERIFY_CODE + username, verifyCode, TimeUnit.MINUTES.toSeconds(3));
        return image;
    }

    /**
     * 登录
     *
     * @return token
     */
    @PostMapping("/login")
    public Result login(@Valid LoginForm form) {
        // 登录次数判断
        String loginNumberKey = GlobalConstants.LOGIN_NUM + form.getUsername();
        int loginNumber = authStore.increment(loginNumberKey, TimeUnit.HOURS.toSeconds(1));
        if (loginNumber > 3) {
            // 判断验证码
            if (StringUtils.isEmpty(form.getVerifyCode())) {
                return Result.failed("请输入验证码");
            }
            String verifyCode = authStore.get(GlobalConstants.VERIFY_CODE + form.getUsername());
            if (!StringUtils.equals(verifyCode, form.getVerifyCode())) {
                // 这里直接返回错误提示，由前端重新获取新的验证码
                return Result.failed("验证码错误");
            }
        }
        // 判断是用户名登录还是邮箱登录
        BlogUser blogUser;
        if (!form.getUsername().contains(SymbolConstants.AT)) {
            blogUser = userService.selectByUsername(form.getUsername());
        } else {
            blogUser = userService.selectByMail(form.getUsername());
        }
        if (blogUser == null) {
            return Result.failed("该用户不存在");
        }
        if (blogUser.getState() != StateEnum.ENABLE.getCode()) {
            return Result.failed("账号已被禁用");
        }
        // 验证密码
        if (!passwordEncoder.matches(form.getPassword(), blogUser.getPassword())) {
            return Result.failed("用户名|邮箱|密码错误");
        }
        // 校验通过, 生成 JWT token 并返回
        String token = jwtTokenService.createToken(blogUser.getUsername());
        // 删除登录次数
        authStore.delete(loginNumberKey);
        return Result.success((Object) token);
    }
}
