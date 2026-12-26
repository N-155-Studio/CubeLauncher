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

---

## 完整提交记录 / Full Commit History

> 从最初到最近 / Oldest to Newest

| # | 短哈希 / Hash | 提交信息 / Commit Message |
|---|---|---|
| 1 | `cfb424b` | Initial commit |
| 2 | `9be0f7d` | Prepare for README.md |
| 3 | `e9d4af3` | Update README to indicate early development status |
| 4 | `20e41a6` | chore: initialize CubeLauncher project |
| 5 | `5952713` | fix: clean up unused imports in Theme.kt |
| 6 | `d444223` | fix: edge-to-edge status bar + dynamic color support |
| 7 | `7c2422d` | feat: PressMorphButton + PressMorphTonalButton with corner morphing |
| 8 | `595d78e` | feat: fast corner morphing on all buttons (idle 24dp → press 10dp → release 24dp) |
| 9 | `136561a` | feat: smooth corner morph button (idle 24dp → press 4dp → settle 7dp → release 24dp) |
| 10 | `1a40f62` | feat: add release overshoot to 26dp then settle at 24dp |
| 11 | `5efb328` | fix: use Animatable+LaunchedEffect for separate press/release springs |
| 12 | `7fe48d4` | feat: adaptive icon with dual-layer (3D C + hexagon foreground, dark background) |
| 13 | `51340ab` | fix: replace adaptive icon with correct dual-layer assets |
| 14 | `3c0e40f` | feat: SplashScreen transition (foreground icon) + landscape orientation |
| 15 | `08dbf0f` | feat: first-launch welcome screen with ModalBottomSheet + blurred background |
| 16 | `beb8dc1` | feat: strict-spec first-launch screen (ModalBottomSheet + blurred onboarding) |
| 17 | `165fe78` | fix: match reference screenshot layout strictly |
| 18 | `8af8da5` | fix: 5 issues from user feedback |
| 19 | `1bc83cb` | upgrade: material3 1.6.0-alpha02 + M3E Expressive colors + GitHub Actions |
| 20 | `8cfebbc` | ci: retry GitHub Actions build |
| 21 | `d8b5361` | ci: fix GitHub Actions (remove invalid android/setup-android action) |
| 22 | `b648c2c` | ci: upgrade AGP 9.4.0 + Gradle 9.6.0 + compileSdk 37 for material3 1.6.0-alpha02 |
| 23 | `ca19477` | ci: fix sdkmanager path detection in GitHub Actions |
| 24 | `2306ed1` | ci: use compileSdk 36 + better sdkmanager path detection |
| 25 | `b97c105` | fix: remove kotlinOptions (AGP 9.0+ built-in Kotlin) |
| 26 | `c6dff6f` | fix: remove kotlin compose plugin (built into AGP 9.x) |
| 27 | `a00e021` | use material3 1.5.0 stable + expressive color schemes (light/dark) |
| 28 | `673f836` | ci: simplify SDK install step (robust sdkmanager detection) |
| 29 | `9b605c1` | revert: AGP 8.9.2 + Gradle 8.11.1 + compileSdk 35 + material3 1.5.0 stable |
| 30 | `4c08c25` | use material3 1.5.0-alpha15 + custom expressive color schemes (light/dark) |
| 31 | `9d18166` | fix: logout button 48dp circle + icon tint onSurface; top bar uses surfaceContainer |
| 32 | `93a3fb8` | material3 1.5.0 STABLE + AGP 9.4.0 + compileSdk 37 |
| 33 | `74d5089` | ci: debug step to check available SDK platforms on runner |
| 34 | `8cb20c3` | ci: rely on pre-installed SDK on runner (no manual sdkmanager) |
| 35 | `d996583` | ci: print SDK dirs + tail Gradle output for debugging |
| 36 | `841ab15` | compileSdk 36 + skip AAR metadata check (SDK 37 not yet available) |
| 37 | `7575bd7` | disable checkAarMetadata tasks (SDK 37 not yet available) |
| 38 | `962f5a1` | ci: upload full build log as artifact for debugging |
| 39 | `efe344e` | ci: print build errors to stdout for visibility |
| 40 | `d9dce0f` | AGP 9.1.1 + compileSdk 37.1 DSL + SDK 37.1 in CI |
| 41 | `6b0a41d` | ci: trigger build with debug logs |
| 42 | `e1ac0a1` | fix: remove non-existent expressiveDarkColorScheme, use M3E built-in palette |
| 43 | `e17e2fa` | feat: fixed signing + version rules + cubegit.txt + larger logout icon |
| 44 | `20e35f6` | feat: CMF palette + Spec 2026 via MaterialKolor + larger logout icon (36dp) |
| 45 | `bccf62c` | feat: CMF palette + Spec 2026 via MaterialKolor 6.1.0 |
| 46 | `1c6d239` | fix: correct MaterialKolor 6.x import (com.materialkolor.material3) |
| 47 | `1167f7c` | fix: correct DynamicMaterialExpressiveTheme params |
| 48 | `bba4741` | fix: remove SPEC_2026 (CMF auto-uses it internally) |
| 49 | `5474194` | fix: remove @ExperimentalMaterial3ExpressiveApi (gone in M3 1.5.0 stable) |
| 50 | `5606e7e` | ci: print compile errors to stdout for debugging |
| 51 | `f95c776` | fix: upgrade Kotlin to 2.4.0 (MaterialKolor 6.1.0 requires it) |
| 52 | `07a0ff5` | fix: add @OptIn(ExperimentalMaterial3ExpressiveApi) - it exists in M3 1.5.0 |
| 53 | `ec264ec` | ui: remove logout button, center title, fix splash bg colors |
| 54 | `e607de1` | ci: add workflow_dispatch (canary/beta/release + beta_index) |
| 55 | `988217c` | ci: build Beta.1 |
| 56 | `37e37bd` | docs: add CHANGELOG.md (bilingual CN/EN, all commits up to Beta.1) |
