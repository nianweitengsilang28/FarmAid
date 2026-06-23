# AGENTS.md — 支农宝 AI 编码代理指引

## 1. 启动上下文

**每次会话启动时，按顺序阅读以下文件（最小集）：**

| 优先级 | 文件 | 阅读理由 |
|--------|------|----------|
| 🔴 必读 | `docs/development-plan.md` | 知道当前做到哪一步、下一步做什么 |
| 🔴 必读 | `docs/technical-spec.md` | 包结构、命名规范、MVP 代码模板 |
| 🟡 按需 | `docs/requirements.md` | 当前 Step 涉及的具体功能需求 |
| 🟡 按需 | `docs/design-spec.md` | 做 UI 时查阅颜色/间距/动画规范 |
| 🟡 按需 | `docs/api-spec.md` | 做网络对接时查阅接口定义 |
| 🟢 收尾 | `dev-logs/` | 读最近日志了解进度，写当日日志记录产出 |

---

## 2. 项目地图

```
项目根目录: E:\Project\Android\snayapp

Android 源码根: app/src/main/java/com/kh/snay_app/
Android 资源根: app/src/main/res/
后端源码根:    ../snayapp-server/src/main/java/com/kh/snayapp/

关键文件位置:
  SnayApplication.kt          → app/src/.../SnayApplication.kt       (Koin 初始化)
  AndroidManifest.xml          → app/src/main/AndroidManifest.xml
  build.gradle.kts (app)       → app/build.gradle.kts                 (依赖配置)
  libs.versions.toml           → gradle/libs.versions.toml             (版本目录)
  pom.xml (后端)               → ../snayapp-server/pom.xml
  application.yml (后端)       → ../snayapp-server/src/main/resources/
```

---

## 3. MVP 架构深度指南

### 3.1 分层职责

```
┌──────────────────────────────────────────┐
│ VIEW 层                                   │
│ Activity/Fragment + ViewBinding           │
│ ⚠️ 只做: findViewById, setOnClickListener, │
│   更新 UI 控件, 显示/隐藏 Loading          │
│ 🚫 禁止: 业务逻辑, 网络调用, 数据库操作     │
├──────────────────────────────────────────┤
│ PRESENTER 层                              │
│ 纯 Kotlin 类，不依赖 Android               │
│ ⚠️ 只做: 调用 Repository, 处理数据,         │
│   通过 View 接口回调更新 UI                │
│ 🚫 禁止: 持有 Context/Activity/Fragment    │
├──────────────────────────────────────────┤
│ MODEL 层 (Repository)                     │
│ ⚠️ 只做: 封装数据来源, 远程/本地切换        │
└──────────────────────────────────────────┘
```

### 3.2 创建新功能的文件清单（按顺序）

假设要做一个"商品列表"功能，需要创建以下文件：

```
1. 领域模型
   data/model/Product.kt

2. 网络 DTO（如果与领域模型不同）
   data/remote/dto/ProductDto.kt

3. API 接口定义
   data/remote/api/ProductApiService.kt

4. Repository
   data/repository/ProductRepository.kt

5. MVP 契约
   contract/buyer/ProductListContract.kt

6. Presenter 实现
   presenter/buyer/ProductListPresenter.kt   ← 注意：放入 ui 同级 presenter/ 目录

7. Fragment + 布局
   ui/buyer/home/ProductListFragment.kt
   res/layout/fragment_product_list.xml

8. 在 Koin 模块注册
   di/AppModule.kt 中添加 factory { ... }
```

### 3.3 契约模板

```kotlin
interface XxxContract {

    interface View : BaseView {
        fun onDataLoaded(data: List<Something>)
        fun onError(msg: String)
    }

    abstract class Presenter : BasePresenter<View>() {
        abstract fun loadData()
        abstract fun refresh()
    }
}
```

### 3.4 Presenter 模板

```kotlin
class XxxPresenter(
    private val repository: XxxRepository
) : XxxContract.Presenter() {

    override fun loadData() {
        view?.showLoading()
        repository.getData()
            .subscribeOn(Schedulers.io())
            .observeOn(AndroidSchedulers.mainThread())
            .subscribe(
                { data -> view?.onDataLoaded(data); view?.hideLoading() },
                { err  -> view?.onError(err.message ?: "加载失败"); view?.hideLoading() }
            )
        // 注意：subscribe 返回的 Disposable 需要管理（见 8.1）
    }
}
```

### 3.5 Fragment 模板

```kotlin
class XxxFragment : BaseFragment<
    FragmentXxxBinding,       // ViewBinding 类型
    XxxContract.View,         // View 接口
    XxxContract.Presenter     // Presenter 类型
>(), XxxContract.View {

    override val layoutResId = R.layout.fragment_xxx
    override val presenter: XxxContract.Presenter by inject()

    override fun inflateBinding(inflater: LayoutInflater, container: ViewGroup?) =
        FragmentXxxBinding.inflate(inflater, container, false)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        attachPresenter()
        presenter.loadData()
    }

    override fun onDataLoaded(data: List<Something>) {
        // 更新 RecyclerView
    }

    override fun onError(msg: String) {
        showError(msg)
    }
}
```

---

## 4. 文件创建前检查清单

在创建任何新文件前，问自己：

- [ ] 是否已存在类似文件可复用？（先 `Grep` 搜索）
- [ ] 文件应该放在哪个包？（对照 `docs/technical-spec.md` 包结构）
- [ ] 命名是否符合规范？（Activity/Fragment/Presenter/Contract 后缀）
- [ ] 是否需要新建目录？（先 `mkdir -p` 建目录再写文件）

---

## 5. 布局 XML 规范

- Activity 布局前缀：`activity_` 例：`activity_login.xml`
- Fragment 布局前缀：`fragment_` 例：`fragment_buyer_home.xml`
- 列表项布局前缀：`item_` 例：`item_product.xml`
- 根元素使用 `ConstraintLayout`（自适应屏幕）
- 卡片使用 `MaterialCardView`，圆角 12dp
- 控件 ID 用小写下划线：`@+id/btn_login`, `@+id/rv_products`

---

## 6. 资源文件规范

| 类型 | 位置 | 命名 |
|------|------|------|
| 颜色 | `res/values/colors.xml` | `<color name="primary">#4CAF50</color>` |
| 字符串 | `res/values/strings.xml` | `<string name="xxx">` |
| 动画 | `res/anim/` | `slide_in_right.xml` |
| 图标 | `res/drawable/` | `ic_xxx.xml`（VectorDrawable） |

---

## 7. 网络层使用规范

### 7.1 基础 URL
```
模拟器: http://10.0.2.2:8080/api/
真机:   http://{电脑局域网IP}:8080/api/
```

### 7.2 创建 API 接口
```kotlin
// data/remote/api/XxxApiService.kt
interface XxxApiService {
    @GET("products")
    fun getProducts(
        @Query("page") page: Int = 1,
        @Query("pageSize") pageSize: Int = 10
    ): Single<ApiResponse<PageData<ProductDto>>>
}
```

### 7.3 调用方式
```kotlin
val api = ApiClient.createApi<XxxApiService>()
// 在 Repository 中使用
```

---

## 8. 关键约束（违反必崩）

### 8.1 AGP 9.0 相关
- **禁止**添加 `kotlin-android` 插件（AGP 9.0 内置 Kotlin）
- **禁止**使用 `kapt`（改用 `ksp`）
- **禁止**使用 `kotlinOptions {}` DSL（内置 Kotlin 不支持）
- Room 编译器用 `ksp(libs.androidx.room.compiler)`

### 8.2 线程安全
- 网络请求必须在 IO 线程（`subscribeOn(Schedulers.io())`）
- UI 更新必须在主线程（`observeOn(AndroidSchedulers.mainThread())`）
- Presenter 的 `view` 可能为 null（在 `detachView` 后），用 `view?.` 安全调用

### 8.3 内存泄漏
- Presenter 的 Disposable 需要在 `detachView()` 时 dispose
- 使用 `CompositeDisposable` 管理（后续会加入 BasePresenter）

### 8.4 数据库
- Room 数据库至少需要一个 `@Entity`（当前有 Placeholder 占位）
- 添加新实体后必须更新 `AppDatabase.entities` 列表

---

## 9. 编译验证

每个 Step 完成后必须执行：

```bash
cd E:\Project\Android\snayapp && ./gradlew assembleDebug
```

如果编译失败，**不要继续进行下一步**。先修好编译错误。

常见编译错误速查：

| 错误 | 原因 | 解决 |
|------|------|------|
| `Unresolved reference 'kotlinOptions'` | AGP 9.0 内置 Kotlin 不支持 | 删除 kotlinOptions 块 |
| `Cannot add extension with name 'kotlin'` | 重复声明 Kotlin 插件 | 删除 kotlin-android 插件 |
| `kapt plugin is not compatible` | 内置 Kotlin 不支持 kapt | 改用 ksp |
| `@Database must specify list of entities` | Room 实体列表为空 | 添加实体或 Placeholder |
| `kotlin.sourceSets not allowed` | KSP 生成目录冲突 | gradle.properties 加 `android.disallowKotlinSourceSets=false` |

---

## 10. 每日收尾

会话结束前更新开发日志：

```markdown
# 开发日志 — YYYY-MM-DD

## 今日完成
- [x] Step X.Y — 具体做了什么
- [x] 编译通过

## 遇到的问题
| 问题 | 解决 |
|------|------|

## 待办
- [ ] Step X.Y+1 — 下一步
```

保存到 `dev-logs/YYYY-MM-DD.md`。
