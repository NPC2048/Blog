# blog-api

个人博客后端，Spring Boot 多模块 Maven 项目。

## 技术栈

| 类别 | 选型 |
| --- | --- |
| JDK | 25 |
| 框架 | Spring Boot 4.2（Spring Framework 7、Spring Security 7、Jackson 3） |
| 持久化 | Spring Data JPA + Hibernate 7 + QueryDSL 5.1（`jakarta` 分类器），原 MyBatis-Plus 已移除 |
| 数据库 | 开发 H2 文件库（`MODE=PostgreSQL`），生产 PostgreSQL；Flyway 12 管理表结构 |
| 认证 | JWT（jjwt 0.13.0）无状态登录，验证码与登录次数存内存（原 Redis 已移除） |
| 其他工具 | hutool 5.8、七牛云 7.19、zxing 3.5、JavaMail（`jakarta.mail`） |
| 构建 | Maven 3.10（wrapper 3.3.4），7 个模块 |

## 模块

- `blog-entity`：JPA 实体（含 QueryDSL 元模型生成）
- `blog-common`：统一响应、异常、表单、枚举、工具
- `blog-dao`：Spring Data JPA Repository
- `blog-service`：服务接口与实现（QueryDSL 分页）
- `blog-core`：邮箱、七牛、验证码、Google Authenticator 等组件与工具
- `blog-task`：任务模块（当前空）
- `blog-api`：Controller、Security、配置、启动类

## 命令

```bash
./mvnw -DskipTests package        # 打包，产物 blog-api/target/blog-api.jar
./mvnw test                       # 运行测试（H2 内存库）
./mvnw -pl blog-api spring-boot:run
java -jar blog-api/target/blog-api.jar
```

开发默认端口 8091，使用 `dev` profile（H2 文件库 `./data/blog`、H2 控制台 `/h2-console`）。

## 配置与环境变量

| 变量 | 说明 |
| --- | --- |
| `MAIL_HOST` / `MAIL_USERNAME` / `MAIL_PASSWORD` | 发信配置（不配置则发验证码接口不可用） |
| `QINIU_ACCESS_KEY` / `QINIU_SECRET_KEY` / `QINIU_BUCKET` / `QINIU_ACCESS_DOMAIN` | 七牛云配置，AK 为空时不注册七牛 Bean |
| `BLOG_JWT_SECRET` / `BLOG_JWT_EXPIRE_MINUTES` | JWT 密钥（生产必须覆盖）与有效期（分钟，默认 30） |
| `DB_URL` / `DB_USERNAME` / `DB_PASSWORD` | 生产 PostgreSQL 连接 |
| `SERVER_PORT` / `FRONTEND_ORIGIN` | 生产端口与跨域来源 |

## 主要接口

| 接口 | 说明 |
| --- | --- |
| `POST /login` | 用户名或邮箱登录，返回 JWT token（表单 urlencoded） |
| `POST /register_for_email` | 邮箱验证码注册，成功后直接返回 token |
| `POST /send_mail_verify_code` | 发送注册验证码（6 分钟有效） |
| `POST /verify_code` | 获取登录图形验证码（失败超过 3 次需要） |
| `GET/POST /blog/list`、`/blog/search` | 博客分页查询，返回 `PageResult`（records/total/size/current/pages） |
| `GET /users` | 用户列表（需要 ADMIN 角色，不含密码） |
| `POST /manage/qiniuUpload` | 七牛上传（需要 MANAGER 角色） |

统一响应结构：`{"state": 0|1, "msg": "...", "data": ...}`，字段使用 snake_case（Jackson 配置）。

## 数据库与迁移

- 表结构由 `blog-api/src/main/resources/db/migration/V1__init.sql` 创建，H2 / PostgreSQL 通用。
- 修改实体后需同步迁移脚本（`spring.jpa.hibernate.ddl-auto=validate` 会在启动时校验）。
- 生产 PostgreSQL 使用 `.env` 或部署环境变量注入连接信息，`--spring.profiles.active=prod`。

## 旧版迁移说明（Spring Boot 2.3 + JDK 8 + MyBatis-Plus + MySQL + Redis）

- 全部 `javax.*` 改为 `jakarta.*`（`javax.crypto` / `javax.imageio` 等 JDK 包保留）。
- MyBatis-Plus 的 6 个 Mapper、QueryWrapper、分页改为 Spring Data JPA + QueryDSL；删除了 `MybatisConfig`、`TestController`、`ManageController`、`JsonUtils`、`RedisConfig`、`application-prod.yml` 旧的远程库配置。
- 登录 token 由 Redis + MD5 改为 JWT；验证码与登录失败计数改为内存存储（单实例可用）。
- 修复：注册验证码 key 不一致、登录/注册用户名 shadow 字段校验、密码明文保存（改为 BCrypt）、注册接口 `/register` 与后端路径不一致（前端已改为 `/register_for_email`）。
- 测试改为内存 H2 + Flyway 集成测试，旧的 Redis/邮箱/七牛手工测试已删除。
