---
status: accepted
date: 2026-12-18
---

# 公开站使用 Astro 7 纯静态生成

个人博客的内容是 Git 中的 Markdown，v1 只有公开阅读与站内搜索，且要求禁用 JavaScript 时仍能读到全文并控制每页首次加载的 JS/CSS 体积。公开站因此使用 Astro 7 + TypeScript 在构建时生成全部 HTML、RSS、sitemap 与静态搜索索引（Pagefind），由 nginx 托管静态产物；运行时不需要 Spring Boot、数据库或 Node 服务，也不复用 Vue / Element Plus。代价是发布必须等构建完成，不能在后台即时更新。

考虑过 VitePress（更偏文档站）、Nuxt（需要 Vue 运行时的水合成本）与 Hugo（另一套 Go 模板工具链）；Astro 的内容集合、默认不发送客户端应用 JS 以及需要时再添加交互 island 的方式最符合这个目标。
