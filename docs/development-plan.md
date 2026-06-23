# 支农宝 — 分步开发计划

> **原则**: 每步小增量，完成即验证，不跨步。

---

## 阶段 0：基础设施搭建 ✅ 已完成

- [x] Android 项目配置（minSdk=21、依赖、DataBinding）
- [x] MVP 基类（BaseActivity/BaseFragment/BasePresenter/BaseView）
- [x] 网络层（Retrofit + OkHttp + AuthInterceptor）
- [x] 本地存储（Room + SharedPreferences + ContentProvider 占位）
- [x] 依赖注入（Koin 模块）
- [x] 工具类（动画、弹框、扩展）
- [x] 后端项目初始化（Spring Boot + JWT + User 实体）
- [x] Android 项目编译通过

---

## 阶段 1：用户系统 + 首页导航

### Step 1.1 — 后端认证 API
**目标**: 注册/登录接口可用

- [ ] `AuthController` — `/auth/register`, `/auth/login`
- [ ] `AuthService` — 注册（验证码校验）、登录（返回 JWT）
- [ ] `UserRepository`（JPA）
- [ ] 固定验证码 `000000`
- [ ] Postman/curl 测试通过

### Step 1.2 — Android 登录注册 UI
**目标**: Splash → 登录/注册页面可交互

- [ ] `SplashActivity` — 判断登录状态，跳转
- [ ] `LoginActivity` — 手机号 + 验证码输入，MVP 契约
- [ ] `LoginPresenter` — 调用 AuthApi，处理登录结果
- [ ] `RegisterActivity` — 手机号 + 验证码 + 昵称
- [ ] `AuthApiService`（Retrofit 接口定义）
- [ ] Token 存储到 PreferenceManager

### Step 1.3 — 角色切换 + 底部导航框架
**目标**: 登录后选择买家/卖家，进入对应首页

- [ ] 角色选择页面（登录后首次）
- [ ] `MainActivity` — 根据角色加载对应导航
- [ ] `BuyerMainActivity` — 买家 5Tab 导航
- [ ] `SellerMainActivity` — 卖家 5Tab 导航
- [ ] 5 个占位 Fragment（每个显示标题即可）
- [ ] 跳转动画集成

### Step 1.4 — 买家首页
**目标**: 搜索框 + 商品分类 + 商品列表

- [ ] 后端 `ProductController` — 商品列表/搜索/分类 API
- [ ] Android `BuyerHomeFragment` — UI 布局
- [ ] `BuyerHomePresenter` — 加载商品、刷新
- [ ] 商品分类横向 RecyclerView
- [ ] 商品网格 RecyclerView + 下拉刷新
- [ ] 搜索框（点击跳转搜索页）

### Step 1.5 — 卖家首页
**目标**: 销售额卡片 + 功能入口 + 新闻列表

- [ ] 后端首页数据 API（销售额统计、新闻列表）
- [ ] `SellerHomeFragment` — UI 布局
- [ ] 销售额卡片（今日/本月/总，含模拟数据 fallback）
- [ ] 功能网格（我的货品、订单管理、采购管理）
- [ ] 新闻列表

### Step 1.6 — 后端 Product/News API
**目标**: 完整的商品和新闻接口

- [ ] `Product` 实体 — 名称、描述、价格、图片、分类、库存
- [ ] `ProductController` — CRUD + 分页 + 搜索 + 分类筛选
- [ ] `News` 实体 — 标题、HTML 内容、发布时间
- [ ] `NewsController` — 列表 + 详情
- [ ] 初始化种子数据（若干测试商品和新闻）

---

## 阶段 2：商品详情 + 交易流程

### Step 2.1 — 商品详情页
### Step 2.2 — 购物车
### Step 2.3 — 订单（买家 + 卖家）
### Step 2.4 — 收藏 + 足迹

---

## 阶段 3：发布 + 消息 + 社交

### Step 3.1 — 发布商品（卖家）
### Step 3.2 — 发布采购（买家）
### Step 3.3 — 消息系统
### Step 3.4 — 农技学堂
### Step 3.5 — 农友圈
### Step 3.6 — 新闻详情 WebView

---

## 阶段 4：我的页面 + 收尾

### Step 4.1 — 买家「我的」
### Step 4.2 — 卖家「我的店铺」
### Step 4.3 — 搜索功能完善
### Step 4.4 — ContentProvider 完善
### Step 4.5 — UI 打磨 + 联调测试

---

## 开发纪律

1. **每完成一个 Step，打勾 ✅ 并更新 dev-logs**
2. **每个 Step 必须在 Android 端编译通过 + 后端 API 可调通**
3. **代码提交前自查**：是否符合 MVP 模式、命名规范、弹框居中、动画到位
4. **遇到阻塞问题**立即记录到 dev-logs，不要硬撑
