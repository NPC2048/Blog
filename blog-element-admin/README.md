# blog-element-admin

博客管理后台，Vue 3 + TypeScript + Vite + Element Plus 版本。

## 技术栈

| 类别 | 选型 |
| --- | --- |
| 框架 | Vue 3.5（`<script setup>` + TypeScript 6） |
| 构建 | Vite 8 + `vue-tsc` 类型检查 |
| UI | Element Plus 2.14（`unplugin-vue-components` 自动按需引入） + `@element-plus/icons-vue` |
| 路由 / 状态 | Vue Router 5（history 模式，登录拦截） / Pinia 4 |
| 请求 | axios 1.x，统一表单提交与 `state` 校验、401 跳转登录 |
| 规范 | ESLint 10（flat config） + Prettier 3 |

## 命令

需要 Node `^20.19.0 || >=22.12.0`，包管理器 pnpm。

```bash
pnpm install
pnpm dev        # 开发服务，默认 http://localhost:5174
pnpm build      # 类型检查 + 生产构建，输出 dist/
pnpm preview    # 预览生产构建
pnpm lint       # ESLint 检查
pnpm format     # Prettier 格式化
```

## 环境变量

| 文件 | 变量 | 说明 |
| --- | --- | --- |
| `.env.development` | `VITE_API_BASE_URL` | 开发环境后端地址，默认 `http://localhost:8091` |
| `.env.production` | `VITE_API_BASE_URL` | 生产环境后端地址，默认 `http://liangyuelong.com:8091` |

## 目录结构

```
src/
  api/http.ts        axios 实例、统一响应校验与 get/post 封装
  stores/auth.ts     登录态（token 同步写入 localStorage）
  router/index.ts    路由与登录拦截（未登录跳 /login?redirect=...）
  views/Login.vue    登录页（POST /login，表单 urlencoded）
  views/BlogList.vue 首页（沿用旧版的导航 + 表格占位布局）
```

## 迁移说明（旧版 Vue 2 + Element UI + Vuex + vue-cli）

- 登录流程保留：`POST /login` 以 `application/x-www-form-urlencoded` 提交用户名/邮箱与密码，成功拿到 token 后保存并跳回 `redirect` 或 `/`；请求头 `Authorization` 带 token，401 时清除 token 并跳转登录页。
- 旧版未写完的首页（`BlogList.vue`）仍是占位布局，本次未新增业务页面。
- 旧的 `vue-cli-service`、`vue-axios`、`core-js`、`babel-eslint`、`yarn.lock`/`package-lock.json` 已移除。
