# 支农宝 — UI 设计规范

## 1. 设计风格

- **基调**: Material Design 3（Material You）
- **风格参考**: 插画风格 UI（Pixso 社区素材）
- **主题**: `Theme.Material3.DayNight.NoActionBar`
- **色彩**: 以绿色（农业主题）为主色调，搭配暖色点缀

## 2. 颜色方案

| 用途 | 颜色 |
|------|------|
| 主色 Primary | `#4CAF50` (Green 500) |
| 主色变体 | `#388E3C` (Green 700) |
| 辅色 Secondary | `#FF9800` (Orange 500) |
| 背景 | `#FAFAFA` |
| 表面/卡片 | `#FFFFFF` |
| 错误 | `#F44336` |
| 文字主色 | `#212121` |
| 文字辅色 | `#757575` |

## 3. 间距与圆角

| 元素 | 值 |
|------|-----|
| 卡片圆角 | 12dp |
| 按钮圆角 | 8dp |
| 卡片内边距 | 16dp |
| 卡片间距 | 12dp |
| 页面边距 | 16dp |

## 4. 弹框规范

- **所有弹框（Dialog）**必须 `Gravity.CENTER` 居中
- 使用 `MaterialAlertDialogBuilder` 构建
- 弹框宽度不超过屏幕宽度的 85%
- 弹框背景圆角 16dp

## 5. 页面跳转动画

- **前进**: 从右滑入 + 淡入（300ms，decelerate）
- **返回**: 向右滑出 + 淡出（300ms，accelerate）
- **弹框**: 缩放 + 淡入（200ms）
- 动画资源位于 `res/anim/`

## 6. 图标

- 初期使用 Material Icons（`@android:drawable/` 或 Material 库内置）
- 后期替换为设计切图（放入 `res/drawable/`）

## 7. 屏幕适配

- **主页面**: 固定竖屏 `screenOrientation="portrait"`
- **图片查看/WebView**: 支持横竖屏切换
- 使用 `ConstraintLayout` 实现响应式布局

## 8. 状态反馈

- **加载中**: 居中 `ProgressBar` 或 `SwipeRefreshLayout`
- **空数据**: 居中图标 + "暂无数据" 文字
- **网络错误**: Snackbar 提示 + 重试按钮
- **操作成功**: Snackbar 或 Toast
