# CLAUDE.md — 支农宝项目 AI 助手指引

> 🤖 **编码代理请先阅读 `AGENTS.md`** — 包含 MVP 代码模板、文件创建清单、编译错误速查等操作级指引。
> 本文档侧重项目级规范和文档索引。

## 项目概述

支农宝 (SnayApp) — 农业电商 Android 应用。买家端（农产品购买）+ 卖家端（店铺经营），MVP 架构，Spring Boot 后端。

## 关键文件路径

| 文档 | 路径 | 用途 |
|------|------|------|
| 📋 需求规格 | `docs/requirements.md` | 完整功能需求清单 |
| 🔧 技术规范 | `docs/technical-spec.md` | 技术栈、包结构、命名规范、MVP 模式 |
| 🎨 设计规范 | `docs/design-spec.md` | 颜色、间距、弹框、动画、图标规范 |
| 📅 开发计划 | `docs/development-plan.md` | 分步执行步骤，当前进度 |
| 🔌 API 规范 | `docs/api-spec.md` | 后端 API 接口定义 |
| 📝 开发日志 | `dev-logs/YYYY-MM-DD.md` | 每日完成事项和待办 |

## 工作原则

1. **小步推进**：每次只完成 `development-plan.md` 中的**一个 Step**
2. **编译验证**：Android 端每个 Step 完成后必须 `assembleDebug` 通过
3. **MVP 规范**：严格遵循 `technical-spec.md` 中的 MVP 契约模式
4. **UI 规范**：弹框居中、页面跳转有动画，详见 `design-spec.md`
5. **日志记录**：每次会话结束前更新 `dev-logs/` 当天的日志文件
6. **不跨步**：当前 Step 未完成并验证前，不开始下一个 Step

## 当前状态

**阶段 0 已完成** ✅ → **Step 1.1 已完成** ✅ → 下一个 Step：**1.2 Android 登录注册 UI**

## 常用命令

```bash
# Android 编译
cd E:\Project\Android\snayapp && ./gradlew assembleDebug

# 清理构建
cd E:\Project\Android\snayapp && ./gradlew clean

# 后端编译（需 JDK 8+ + Maven）
cd E:\Project\Android\snayapp-server && mvn compile

# 后端启动（需先安装 MySQL 并创建 snayapp 数据库）
cd E:\Project\Android\snayapp-server && mvn spring-boot:run
```

## 注意事项

- AGP 9.0 内置 Kotlin，**不要**添加 `kotlin-android` 插件
- 注解处理使用 **KSP**（非 kapt）
- 本地存储按老师要求保留 ContentProvider（阶段 4 完善）
- 开发阶段验证码固定为 `000000`
- 网络请求基础 URL：模拟器 `http://10.0.2.2:8080/api/`
- 不需要管理员端功能
