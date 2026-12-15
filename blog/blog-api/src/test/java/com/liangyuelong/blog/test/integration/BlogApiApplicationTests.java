package com.liangyuelong.blog.test.integration;

import com.liangyuelong.blog.BlogApiApplication;
import com.liangyuelong.blog.common.bean.PageResult;
import com.liangyuelong.blog.common.form.BlogPageForm;
import com.liangyuelong.blog.entity.Blog;
import com.liangyuelong.blog.entity.BlogUser;
import com.liangyuelong.blog.service.BlogService;
import com.liangyuelong.blog.service.UserService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.crypto.password.PasswordEncoder;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * 启动与核心链路集成测试（使用内存 H2 + Flyway 建表）
 */
@SpringBootTest(classes = BlogApiApplication.class, properties = {
        "spring.datasource.url=jdbc:h2:mem:blogtest;MODE=PostgreSQL;DATABASE_TO_LOWER=TRUE;DEFAULT_NULL_ORDERING=HIGH;DB_CLOSE_DELAY=-1",
        "spring.datasource.driver-class-name=org.h2.Driver",
        "spring.datasource.username=sa",
        "spring.datasource.password=",
        "spring.jpa.show-sql=false"
})
class BlogApiApplicationTests {

    @Autowired
    private UserService userService;

    @Autowired
    private BlogService blogService;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Test
    void contextLoadsAndCrudWorks() {
        BlogUser user = new BlogUser();
        user.setUsername("integration-user");
        user.setEmail("integration@example.com");
        user.setPassword(passwordEncoder.encode("123456"));
        userService.save(user);

        BlogUser loaded = userService.selectByUsername("integration-user");
        assertNotNull(loaded);
        assertEquals("integration@example.com", loaded.getEmail());
        assertTrue(passwordEncoder.matches("123456", loaded.getPassword()));
        assertFalse(userService.existsByUsername("not-exists"));

        Blog blog = new Blog();
        blog.setTitle("集成测试标题");
        blog.setContent("集成测试内容");
        Blog saved = blogService.save(blog);

        BlogPageForm form = new BlogPageForm();
        form.setTitle("集成测试");
        PageResult<Blog> page = blogService.page(form);
        assertEquals(1, page.getRecords().size());
        assertEquals(saved.getId(), page.getRecords().get(0).getId());
    }
}
