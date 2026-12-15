# blog-element

博客前台页面，已从 Vue 2 + Element UI + Vue CLI 迁移到 Vue 3 + TypeScript + Vite。

## 技术栈

| 项目 | 版本 |
| --- | --- |
| Vue | 3.5 |
| TypeScript | 6.0（strict） |
| Vite | 8.4 |
| Element Plus | 2.14（按需引入） |
| Vue Router | 5.7 |
| Pinia | 4.1 |
| axios | 1.22 |
| 包管理器 | pnpm 11 |

Node 需要 `^20.19.0 || >=22.12.0`（Vite 8 的要求）。

## 常用命令

```bash
pnpm install      # 安装依赖
pnpm dev          # 开发服务器，默认 http://localhost:8080
pnpm typecheck    # 类型检查（vue-tsc --noEmit）
pnpm build        # 类型检查 + 生产构建，产物在 dist/
pnpm preview      # 本地预览构建产物
pnpm lint         # ESLint
pnpm format       # Prettier 格式化
```

## 环境变量

| 变量 | 说明 |
| --- | --- |
| `VITE_API_BASE_URL` | 后端接口地址 |

- `.env.development`：`http://localhost:8091`
- `.env.production`：`http://liangyuelong.com:8091`

## 目录结构

```
src/
├── api/http.ts          # axios 实例、拦截器、get/post 封装、token 读写
├── assets/icon/alibaba/ # 阿里图标字体（ali-good、ali-comments 等）
├── router/index.ts      # 路由：/、/login、/register
├── stores/auth.ts       # Pinia 登录态，token 持久化到 localStorage
├── views/
│   ├── BlogList.vue     # 首页文章列表
│   └── user/            # 登录、注册、表单头部
├── App.vue              # 顶部导航 + 路由出口 + 页脚
├── env.d.ts             # 环境变量与 .vue 类型声明
└── main.ts              # 应用入口
```

Element Plus 组件由 `unplugin-vue-components` 按需自动注册，新增 `el-*` 组件无需手动 import；
组件类型声明由插件生成在 `src/types/components.d.ts`。

## 迁移说明（相对 Vue 2 版本）

- 构建工具：Vue CLI 4 → Vite 8；Babel、`vue.config.js` 相关配置移除，改用 `vite.config.ts`。
- 组件与 API：全部改为 `<script setup lang="ts">` + 组合式 API。
- 状态管理：Vuex 4 空 store → Pinia；登录 token 现在同时写入 localStorage，刷新后仍会带上
  `Authorization` 头（旧版把整个响应对象塞进 token，实际没生效）。
- UI 库：Element UI → Element Plus；`el-icon-*` 字体图标换成 `@element-plus/icons-vue`，
  `type="text"` 按钮换成 `text` 属性，`slot="reference"` 换成 `#reference`。
- 接口层：axios 0.19 → 1.x，保留原有状态码→中文提示的映射；`get`/`post` 仍直接返回后端 `data`。
- 注册接口由 `/register` 修正为后端实际路径 `/register_for_email`，并补了两次密码一致性校验。
- 删除死代码：`HelloWorld.vue`、空的 `EmailReset.vue`/`MobileReset.vue`、未被引用的 `plant` 图标字体
  （它和阿里图标字体都声明 `font-family: "iconfont"`，会互相覆盖）、`logo.png`、图标演示文件。

## 部署

构建产物 `dist/` 会被 `docker-compose.yml` 挂载到 nginx 容器（`./blog-element/dist:/usr/share/nginx/html`），
nginx 配置在仓库根目录的 `nginx/`，已包含 `try_files ... /index.html` 的 history 路由回退。
