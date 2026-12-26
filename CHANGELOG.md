# CubeLauncher Changelog / 更新日志

> 中英文对照 | Bilingual (CN/EN)

---

## 1.0-Beta.1（构建 #34）

**版本 / Version:** `1.0-Beta.1` · **版本代码 / Version Code:** `3426` · **构建类型 / Build Type:** Beta

---

### 新增 / New

| 中文 | English |
|------|---------|
| 首次进入应用时弹出 Welcome 底部面板（ModalBottomSheet） | Welcome bottom sheet (ModalBottomSheet) on first launch |
| 面板包含应用介绍（中英文）、作者卡片、GitHub 链接 | Sheet includes app intro (CN/EN), author card, GitHub link |
| 面板展开时引导界面自动模糊处理 | Onboarding screen blurs when sheet is expanded |
| 点击按钮/拖动手柄/点击外部可收起面板 | Dismiss via button tap / drag handle / outside tap |
| 顶部应用栏 64dp，标题居中，surfaceContainer 背景 | Top app bar 64dp, centered title, surfaceContainer background |
| 横屏锁定 | Landscape orientation locked |
| Splash 启动屏过渡（前景图标动画） | SplashScreen transition with animated foreground icon |
| 状态栏隐藏 | Status bar hidden |

---

### 界面 / UI

| 中文 | English |
|------|---------|
| 所有按钮使用圆角变换动画（idle→press→release 弹簧回弹） | All buttons use corner-morph spring animation (idle→press→release) |
| 面板宽度 616dp，上方圆角 28dp，surfaceContainerHighest 背景 | Sheet width 616dp, top corners 28dp, surfaceContainerHighest bg |
| 大按钮 592×100dp 胶囊形，小按钮 108×56dp | Large button 592×100dp pill, small button 108×56dp |
| 分割线 1dp outlineVariant，卡片 112dp 高 / 14dp 圆角 | Divider 1dp outlineVariant, card 112dp tall / 14dp radius |
| 45sp 粗体标题 + 28sp 描述文字（统一行高 40sp） | 45sp bold title + 28sp descriptions (unified 40sp line height) |
| 浅色启动遮罩：米白色 #FAF6F1（非纯白） | Light splash: warm cream #FAF6F1 (not pure white) |
| 深色启动遮罩：深灰色 #1C1C20（非纯黑） | Dark splash: dark grey #1C1C20 (not pure black) |

---

### 主题 / Theming

| 中文 | English |
|------|---------|
| Material 3 1.5.0 正式版（stable） | Material 3 1.5.0 (stable) |
| Material 3 Expressive（M3E）全组件支持 | Full Material 3 Expressive component support |
| 调色板样式：CMF（Color, Material, Finish） | Palette style: CMF (Color, Material, Finish) |
| 颜色规格：Spec 2026（CMF 自动使用） | Color spec: 2026 (auto-applied by CMF) |
| 动态壁纸取色（Android 12+） | Dynamic wallpaper colors (Android 12+) |
| 深色/浅色模式全 M3E 配色 | Full M3E color schemes for dark/light mode |
| 动效：MotionScheme.expressive()（回弹弹簧） | Motion: MotionScheme.expressive() (springy bounce) |

---

### 构建 / Build

| 中文 | English |
|------|---------|
| 固定签名（cubelauncher.jks，RSA 2048，10000 天） | Fixed signing (cubelauncher.jks, RSA 2048, 10000 days) |
| 版本命名规则：Canary/Beta/Release 后缀 | Version naming: Canary/Beta/Release suffixes |
| 每次 CI 自动生成 cubegit.txt（完整 git log base64） | Auto-generate cubegit.txt on every CI build (base64 git log) |
| GitHub Actions 自动构建 + 上传 APK | GitHub Actions auto-build + APK upload |
| AGP 9.1.1 + Gradle 9.6.0 + compileSdk 37.1 | AGP 9.1.1 + Gradle 9.6.0 + compileSdk 37.1 |
| Kotlin 2.4.0 + Compose Compiler 2.4.0 | Kotlin 2.4.0 + Compose Compiler 2.4.0 |
| MaterialKolor 6.1.0（Google 官方 material-color-utilities） | MaterialKolor 6.1.0 (Google's official MCU engine) |

---

### 修复 / Fixes

| 中文 | English |
|------|---------|
| 描述文字行间距统一 | Unified line spacing for description text |
| 应用栏使用 surfaceContainer 与背景区分 | App bar uses surfaceContainer (distinguishable from bg) |
| 底部面板内容可滚动（大按钮不再被裁切） | Sheet content scrollable (large button no longer clipped) |
| 移除不工作的退出按钮 | Removed non-functional logout button |
| 自适应图标双图层修正 | Fixed adaptive icon dual-layer assets |

---

### 技术规格 / Tech Specs

```
minSdk: 31 (Android 12)
targetSdk: 36 (Android 16)
compileSdk: 37.1 (Android 17 QPR1)
material3: 1.5.0 stable
Kotlin: 2.4.0
AGP: 9.1.1
Gradle: 9.6.0
JDK: 17 (CI) / 21 (local)
Signing: cubelauncher.jks (SHA-256)
```
