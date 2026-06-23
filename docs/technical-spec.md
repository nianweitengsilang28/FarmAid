# 支农宝 — 技术规范

## 1. 技术栈

### Android 端
| 分类 | 技术 | 版本 |
|------|------|------|
| 语言 | Kotlin | AGP 内置 |
| 构建 | Gradle + AGP | 9.0.0 |
| 最低 SDK | API 21 (Android 5.0) | — |
| 架构 | MVP + Jetpack | — |
| UI | Material Design 3 + ViewBinding + DataBinding | — |
| 导航 | Navigation Component | 2.8.5 |
| 网络 | Retrofit + OkHttp + RxJava3 | 2.11 / 4.12 |
| 图片 | Glide | 4.16 |
| 数据库 | Room | 2.6 |
| DI | Koin | 4.0 |
| 异步 | RxJava3 + RxAndroid | 3.1.9 |

### 后端
| 分类 | 技术 | 版本 |
|------|------|------|
| 语言 | Java | 17 |
| 框架 | Spring Boot | 3.3.0 |
| ORM | Spring Data JPA | — |
| 安全 | Spring Security + JWT (jjwt) | 0.12.5 |
| 数据库 | MySQL | 8.x |
| 构建 | Maven | — |

## 2. 包结构规范

```
com.kh.snay_app
├── base/                    # MVP 基类
├── contract/{buyer,seller}/ # MVP 契约接口
├── data/
│   ├── local/{db,entity,provider}/  # Room + ContentProvider
│   ├── remote/{api,dto,interceptor}/# Retrofit
│   ├── model/               # 领域模型
│   └── repository/          # 数据仓库
├── di/                      # Koin 模块
├── ui/{common,buyer,seller,widget}/ # 视图层
└── util/                    # 工具类
```

## 3. 命名规范

| 类型 | 规则 | 示例 |
|------|------|------|
| Activity | `{Feature}Activity` | `LoginActivity` |
| Fragment | `{Feature}Fragment` | `BuyerHomeFragment` |
| Presenter | `{Feature}Presenter` | `LoginPresenter` |
| Contract | `{Feature}Contract` | `LoginContract` |
| API 接口 | `{Resource}ApiService` | `AuthApiService` |
| Repository | `{Resource}Repository` | `ProductRepository` |
| 布局文件 | `{type}_{feature}.xml` | `fragment_buyer_home.xml` |
| 资源 ID | 小写下划线 | `nav_home`, `btn_login` |

## 4. MVP 契约模式

```kotlin
interface XxxContract {
    interface View : BaseView {
        fun onSuccess(data: T)
        fun onError(msg: String)
    }
    abstract class Presenter : BasePresenter<View>() {
        abstract fun doSomething()
    }
}
```

## 5. 代码约束

- Activity/Fragment 只负责 UI，不写业务逻辑
- Presenter 不持有 Context/View 引用（通过 View 接口通信）
- Repository 封装数据来源切换（远程/本地）
- 网络请求通过 RxJava 在 IO 线程执行，UI 回调在主线程
- 使用 Koin 注入，不使用硬编码依赖
