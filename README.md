# Blog

个人博客单仓，包含后端、前台、管理端与统一部署配置：

- `blog/` — 后端 API（原 `blog-api` 仓库，Spring Boot 多模块 Maven 项目）
- `blog-element/` — 博客前台（Vue 3 + TypeScript + Vite + Element Plus）
- `blog-element-admin/` — 管理端（Vue 3 + TypeScript + Vite + Element Plus）
- `nginx/`、`docker-compose.yml`、`blog.sh` — 统一部署配置

## 部署

1. 后端打成 jar 放到仓库根目录的 `blog-api.jar`（需要 JDK 25 + Maven，Spring Boot 4）

   ```bash
   cd blog && mvn -DskipTests package && cp blog-api/target/blog-api.jar ../
   ```

2. 前台、管理端分别构建，产物位于各自的 `dist/` 目录

   ```bash
   cd blog-element && pnpm install && pnpm build         # 前台：Vue 3 + Vite
   cd blog-element-admin && pnpm install && pnpm build   # 管理端：Vue 3 + Vite
   ```

3. 执行 `./blog.sh`，或 `docker-compose up -d`

前台监听 80，管理端监听 8080，后端监听 8091。
