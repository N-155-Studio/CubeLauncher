package com.frzn.cube.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialExpressiveTheme
import androidx.compose.material3.MotionScheme
import androidx.compose.runtime.Composable
import com.materialkolor.PaletteStyle
import com.materialkolor.DynamicMaterialExpressiveTheme

/**
 * CubeLauncher 全局主题。
 *
 * - 调色板样式：CMF（Color, Material, Finish）
 * - 颜色规格：Spec 2026（由 CMF 自动使用）
 * - 深色 + 浅色全 M3E 配色
 * - 动效：MotionScheme.expressive()（回弹弹簧）
 *
 * CMF 接受两个种子色：primary seed（来自壁纸/品牌色）+ tertiarySeedColor。
 * 未指定 tertiarySeedColor 时，tertiary 从 primary seed 降彩度生成。
 */
@Composable
fun CubeLauncherTheme(
    seedColor: androidx.compose.ui.graphics.Color? = null,
    tertiarySeedColor: androidx.compose.ui.graphics.Color? = null,
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit,
) {
    DynamicMaterialExpressiveTheme(
        seedColor = seedColor,
        tertiarySeedColor = tertiarySeedColor,
        style = PaletteStyle.Cmf(tertiarySeedColor),
        isDark = darkTheme,
        animate = true,
        motionScheme = MotionScheme.expressive(),
        content = {
            content()
        },
    )
}
