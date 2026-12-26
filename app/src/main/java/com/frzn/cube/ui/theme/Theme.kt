package com.frzn.cube.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.MotionScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import com.materialkolor.PaletteStyle
import com.materialkolor.dynamiccolor.ColorSpec
import com.materialkolor.material3.DynamicMaterialExpressiveTheme

/**
 * CubeLauncher 全局主题。
 *
 * - 调色板样式：CMF（Color, Material, Finish）
 * - 颜色规格：SPEC_2026（CMF 自动使用）
 * - 深色 + 浅色全 M3E
 * - 动效：MotionScheme.expressive()
 */
@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun CubeLauncherTheme(
    seedColor: Color,
    tertiarySeedColor: Color? = null,
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit,
) {
    DynamicMaterialExpressiveTheme(
        seedColor = seedColor,
        style = PaletteStyle.Cmf(tertiarySeedColor),
        specVersion = ColorSpec.SpecVersion.SPEC_2026,
        isDark = darkTheme,
        animate = true,
        motionScheme = MotionScheme.expressive(),
        content = content,
    )
}
