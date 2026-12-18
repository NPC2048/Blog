---
status: accepted
date: 2026-12-18
---

# 自建 Gogs 作为源仓库，由独立 Jenkins 构建并发布到境外 Nginx

站点后续以 Jenkins 独立机上的自建 Gogs 为 `origin`：作者推送到主分支后，由 Gogs webhook 触发 Jenkins，在 Node 22.23+ 环境按锁定依赖构建、执行体积检查，再经 SSH/rsync 发布到境外 Nginx 的独立 release 目录，用软链原子切换并保留上一版用于回滚。GitHub 旧仓库只作异地备份，不再是部署源；Jenkins 只部署新公开站，不再构建旧应用。Gogs 不直接裸露公网，需要浏览器访问时走 VPN 或 HTTPS；这样发布不依赖 GitHub 连通性，构建失败也不会影响线上版本。
