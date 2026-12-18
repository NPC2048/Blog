# 个人技术博客：架构与设计共识

更新日期：2026-12-18

状态：已由作者确认（2026-12-18）；首阶段暂不实施，待作者另行授权后开始。

## 站点身份

- 站点名：梁跃珑的博客
- 作者署名：梁跃珑
- 规范地址：`https://liangyuelong.me/`（裸域；`www` 如存在则 301 到裸域）
- 语言：简体中文（`zh-CN`），v1 不做多语言
- 首页描述：记录后端、前端、运维与开发工具的技术教程和实践笔记
- 定位：作者独立维护的个人技术博客，发布独立长文；后续用系列、标签和手工关联组织文章

## 架构总览

```text
Git 仓库 Markdown（唯一内容源）
  → Astro 7 + TypeScript 静态构建
  → Pagefind 静态搜索索引
  → Nginx 静态托管
```

- 公开站纯静态生成，阅读与搜索不依赖 Spring Boot、数据库或 Node 运行时，不做 SSR。
- Astro 生成首页、归档、文章详情、系列页、标签页、关于页、RSS、sitemap、robots 与 404；Pagefind 索引在构建后生成、搜索 UI 按需加载。
- 旧 Vue 前端、Element Plus、Spring Boot 后端与旧管理端不进入 v1 公开阅读链路；旧模块先冻结保留，新站稳定后统一清理。
- 写作以本地 Markdown 编辑器为主；Gogs 自带网页编辑仅作应急入口；不自研博客管理后台，也不在线运行旧 `blog-admin`。

## 信息架构与 URL

- 首版页面：首页、文章归档（按年）、文章详情、系列页（阅读顺序与上一篇/下一篇）、标签页、关于页、全站搜索、404。
- 关于页只在作者提供真实介绍后上线，不挂空白占位。
- 顶部导航：文章 / 系列 / 标签 / 关于；搜索入口放页头。
- 文章 URL：`/posts/<slug>/`，不含日期；slug 为显式维护的稳定英文或拼音写法；规范 URL 统一带尾斜杠；改 slug 时保留旧路径到新路径的静态重定向。
- 不做评论、点赞、友链、留言板、读者账号或独立专题页。

## 内容模型

文章是独立教程或技术长文；元数据至少包含：

- `title`、`slug`、`description`
- `publishedAt`：作者显式填写，文章列表按它倒序
- `updatedAt`：可选，仅在实质修订时填写；缺省不单独显示
- `tags`：标签
- `series`（可选）与 `order`：同系列内的阅读顺序
- `related`（可选）：作者手工列出的相关文章
- `draft`：为 `true` 时不进入构建、sitemap、RSS 与搜索索引
- `cover`（可选）：文章封面与分享图
- `version`（可选）：修订栏中的适用版本

正文是 Markdown：支持 GFM 表格与脚注、Shiki 构建期代码高亮、标题锚点与自动目录、图片构建优化。v1 不启用 MDX 或嵌入交互组件；数学公式、Mermaid 仅在实际需要时作为构建期插件加入。

## 图片与性能预算

- 文章截图、封面随文章存放在 Git 中，使用相对路径引用；构建时输出优化后的静态资源，由 Nginx 或后续 CDN 提供。读者不访问 Git 原始地址，不使用 `raw.githubusercontent.com` 之类的图片 URL。
- v1 不引入独立图床；以后可加整站 CDN 或迁移媒体存储。超大原图、视频不直接进入 Git。
- 任一已发布页面在全新访客、移动端冷缓存条件下，首屏渲染完成前传输的 HTML、CSS、JS、字体与首屏可见图片总量 ≤ 100 KB（gzip/Brotli 后传输字节，按 100,000 字节计）。
- 不计入首屏预算的内容：折叠以下懒加载的图片与视频；用户主动打开搜索后才加载的 Pagefind 资源。
- 内部护栏：文章页 JS ≤ 10 KB、首页 JS ≤ 20 KB、CSS ≤ 30 KB。构建时执行体积检查。
- v1 使用系统中文字体栈，不下载 WebFont，不提供暗色切换；视觉方向见 [visual-direction.md](./visual-direction.md)。

## SEO、订阅与分享默认值

- 每页有唯一 `title`、`description`、`canonical`、Open Graph 与 Twitter Card；文章页输出 `BlogPosting` JSON-LD。
- 自动生成 `sitemap.xml`（首页、已发布文章、系列页、标签页）与 `robots.txt`；`lastmod` 优先取 `updatedAt`，否则取 `publishedAt`。
- 提供全文 RSS，仅包含已发布文章，正文图片 URL 转为绝对地址。
- 分享图默认使用一张站点 OG 图；文章有 `cover` 时覆盖。v1 不自动生成每篇标题卡。
- 规范 URL 带尾斜杠，非规范路径重定向到规范地址。

## 写作与发布流程

1. 作者写一篇 Markdown（有空就写，一篇一篇发），本地提交并推送到 Gogs 主分支。
2. Gogs webhook 触发 Jenkins；保留手动构建与回滚。
3. Jenkins 独立构建机在 Node 22.23+ 环境中用 pnpm 锁定依赖安装、构建并执行体积与页面检查。
4. 构建成功后通过 SSH/rsync 发布到境外 Nginx 的独立 release 目录，以软链原子切换，保留上一版用于回滚；构建失败不切换线上版本。
5. Gogs 只对 Jenkins 与本机管理网络可用，需要浏览器访问时走 VPN 或 HTTPS，不直接裸露 HTTP 管理端口。
6. `origin` 从 GitHub 切到 Jenkins 机上的 Gogs；GitHub 旧仓库保留为第二 remote 做异地备份，但不作为部署源。Jenkins 只部署新公开站。

## 首阶段交付与验收

- 交付：`site/` 新站骨架（首页、文章详情、归档、标签、系列、搜索、RSS/sitemap/robots、404、体积检查脚本、`Jenkinsfile`、Nginx 静态配置样例与部署说明）。
- 分工：Jenkins、Gogs、服务器与 HTTPS 证书由作者部署；我们提供配置与验证步骤。
- 验收：作者的第一篇真实教程发布到 `https://liangyuelong.me/`，禁用 JavaScript 仍完整可读，文章级 metadata/canonical/OG 完整，sitemap、RSS 与搜索索引包含该文章，首屏体积不超过 100 KB。
- 不使用编造内容验收；首篇来自作者的真实文章。首篇候选可以等 OneDrive 文件在本地可读后由我们先列清单供作者选择；现有 111 篇 Markdown 不做全量迁移，以后按“有空一篇一篇写/整理”推进。

## 明确延后或不做

- Vue 3.6 / Vapor Mode：已放弃。
- 读者账号、评论、点赞、投稿、旧管理端在线运行：不做。
- 第三方统计、广告、第三方脚本：v1 不接入；未来可能加入广告或统计，但那时必须重新评估 100 KB 首屏预算、CLS 与隐私，作为新决策记录。
- 暗色主题、自动生成 OG 标题卡、定时发布、线上草稿预览、MDX/交互 demo、多语言、独立图床：延后。
- 旧 Spring Boot 后端、旧 Vue 前台/管理端的迁移或维护：不进入首阶段；旧模块冻结，稳定后清理。
