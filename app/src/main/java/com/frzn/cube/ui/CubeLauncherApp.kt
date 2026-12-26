@file:OptIn(ExperimentalMaterial3Api::class)

package com.frzn.cube.ui

import android.os.Build
import android.content.Intent
import android.net.Uri
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Logout
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.blur
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.frzn.cube.ui.components.PressMorphTonalButton
import com.frzn.cube.ui.screen.OnboardingScreen
import com.frzn.cube.ui.screen.WelcomeSheetContent
import com.frzn.cube.ui.theme.CubeLauncherTheme
import kotlinx.coroutines.launch

@Composable
fun CubeLauncherApp() {
    val context = LocalContext.current
    val isDark = isSystemInDarkTheme()

    // Android 12+ 动态取色种子；否则品牌蓝
    val seedColor = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
        val sysScheme = if (isDark) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        sysScheme.primary
    } else {
        Color(0xFF0B57D0)
    }

    CubeLauncherTheme(seedColor = seedColor) {
        var showSheet by remember { mutableStateOf(true) }
        val sheetState = rememberModalBottomSheetState()
        val scope = rememberCoroutineScope()

        LaunchedEffect(Unit) { sheetState.show() }

        LaunchedEffect(sheetState.currentValue) {
            if (showSheet && sheetState.currentValue == SheetValue.Hidden) {
                showSheet = false
            }
        }

        BackHandler(enabled = showSheet) {
            scope.launch { sheetState.hide() }
        }

        Box(modifier = Modifier.fillMaxSize()) {
            OnboardingScreen(
                modifier = Modifier
                    .fillMaxSize()
                    .blur(if (showSheet) 8.dp else 0.dp)
                    .alpha(if (showSheet) 0.5f else 1f),
            )
        }

        // 顶部应用栏 64dp
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(64.dp)
                .background(MaterialTheme.colorScheme.surfaceContainer)
                .statusBarsPadding()
                .padding(horizontal = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            // 退出按钮：48×48dp 圆形
            PressMorphTonalButton(
                onClick = {
                    (context as? android.app.Activity)?.finishAffinity()
                },
                modifier = Modifier
                    .size(48.dp),
                idleCorner = 24.dp,
                pressCorner = 12.dp,
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.Logout,
                    contentDescription = "Logout",
                    modifier = Modifier.size(36.dp),
                    tint = MaterialTheme.colorScheme.onSurface,
                )
            }

            Spacer(Modifier.width(12.dp))

            Text(
                text = "CubeLauncher",
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onSurface,
            )
        }

        // 底部面板
        if (showSheet) {
            ModalBottomSheet(
                onDismissRequest = { scope.launch { sheetState.hide() } },
                sheetState = sheetState,
                containerColor = MaterialTheme.colorScheme.surfaceContainerHighest,
                shape = RoundedCornerShape(
                    topStart = 28.dp,
                    topEnd = 28.dp,
                    bottomStart = 0.dp,
                    bottomEnd = 0.dp,
                ),
                scrimColor = Color.Black.copy(alpha = 0.32f),
                modifier = Modifier.width(616.dp),
            ) {
                WelcomeSheetContent(
                    onGithubClick = {
                        context.startActivity(
                            Intent(Intent.ACTION_VIEW, Uri.parse("https://github.com/N-155S/CubeLauncher")),
                        )
                    },
                    onDismiss = { scope.launch { sheetState.hide() } },
                )
            }
        }
    }
}
