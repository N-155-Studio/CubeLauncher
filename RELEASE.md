# CubeLauncher 1.0-Beta.1

> 专为 Android™ 平台而生的《Minecraft Java Edition》启动器
> 这是一个 Beta 版本，功能尚未完整，不建议用于生产环境。

---

## 应用参数

| 项目 | 值 |
|---|---|
| 应用名 | CubeLauncher |
| 包名 | `com.frzn.cube` |
| 版本名 | `1.0-Beta.1` |
| 版本代码 | `3426` |
| 最低系统 | Android 12 (API 31) |
| 目标系统 | Android 16 (API 36) |
| 屏幕方向 | 横屏 |

---

## UI 布局

### 首次进入界面

```
┌──────────────────────────────────────────────────────────────┐
│ [64dp 应用栏]  surfaceContainer 背景 · 标题 titleLarge 居中 │
├──────────────────────────────────────────────────────────────┤
│                                                              │
│                    引导界面（背景层）                         │
│              CubeLauncher                                    │
│   Minecraft Java Edition Launcher for Android™              │
│                                                              │
│   ┌──── 616dp 宽 · ModalBottomSheet ────────────────┐       │
│   │  ▬▬▬ (拖动条)                                    │       │
│   │  CubeLauncher (45sp 粗体，靠左)                  │       │
│   │  中文描述 (28sp，居中)                            │       │
│   │  英文描述 (28sp，居中)                            │       │
│   │  ─── 分割线 (1dp outlineVariant) ───              │       │
│   │  ┌─卡片 112dp──┐  GitHub  [→]                   │       │
│   │  │ 作者 Author  │  45sp    按钮                 │       │
│   │  └──────────────┘                         108dp       │       │
│   │  [──── 大 CTA 按钮 592×100dp 胶囊形 ────]            │       │
│   └───────────────────────────────────────────────────────┘       │
└──────────────────────────────────────────────────────────────┘
```

### 组件参数

| 组件 | 参数 |
|---|---|
| 应用栏 | 64dp 高，`surfaceContainer` 背景，标题居中 |
| 底部面板 | 616dp 宽，上方圆角 28dp，`surfaceContainerHighest` 背景 |
| 标题 | 45sp 粗体 |
| 描述 | 28sp，行高 40sp，`onSurfaceVariant` 色 |
| 分割线 | 1dp `outlineVariant` |
| 作者卡片 | 112dp 高，14dp 圆角，`surfaceContainerLow` + Level 1 阴影 |
| GitHub 按钮 | 108×56dp 胶囊，`PressMorphButton`（idle 28dp → press 10dp） |
| CTA 大按钮 | 592×100dp 胶囊，`PressMorphButton`（idle 50dp → press 20dp） |
| 启动遮罩·浅 | `#FAF6F1`（米白） |
| 启动遮罩·深 | `#1C1C20`（深灰） |

---

## 主题与配色

| 项目 | 值 |
|---|---|
| Material 库 | `androidx.compose.material3:material3:1.5.0`（stable 正式版） |
| 主题引擎 | MaterialKolor 6.1.0（Google 官方 material-color-utilities） |
| 调色板 | **CMF**（Color, Material, Finish） |
| 颜色规格 | **Spec 2026** |
| 动效 | `MotionScheme.expressive()`（回弹弹簧） |
| 动态取色 | Android 12+ 壁纸提取 → HCT 调色板 |
| 深色/浅色 | 全 M3E 配色，跟随系统 |

---

## 构建信息

| 项目 | 值 |
|---|---|
| AGP | 9.1.1 |
| Gradle | 9.6.0 |
| Kotlin | 2.4.0 |
| Compose Compiler | 2.4.0 |
| compileSdk | 37.1（Android 17 QPR1） |
| targetSdk | 36 |
| minSdk | 31 |
| 签名 | `cubelauncher.jks`（RSA 2048，SHA-256，SHA-256 指纹 `A4:6D:31:CE:CF:3A:95:3A:BE:88:0A:A3:93:58:3B:5F:32:DF:2D:14:05:41:A9:2E:20:83:A0:A6:C9:3C:59:34`） |
| CI | GitHub Actions（push 自动构建 → 上传 APK artifact） |
| cubegit.txt | 每次构建自动生成（完整 git log 的 base64 编码，存于 `assets/`） |

---

## 版本规则

| 类型 | versionName 格式 | 示例 |
|---|---|---|
| Canary（默认） | `1.0-Can.N`（N = 构建号） | `1.0-Can.24` |
| Beta | `1.0-Beta.N`（N = 第几次 Beta） | `1.0-Beta.1` |
| Release | `1.0`（无后缀） | `1.0` |

**版本代码公式**：`构建号 × 100 + 年份后两位`（如构建 #34，2026 年 → `3426`）
