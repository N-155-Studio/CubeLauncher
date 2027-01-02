@file:OptIn(ExperimentalMaterial3Api::class)

package com.frzn.cube.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.frzn.cube.ui.components.PressMorphButton

/**
 * 首次进入应用时的第一个引导页面（语言选择）。
 */
@Composable
fun OnboardingScreen(
    modifier: Modifier = Modifier,
    onNext: () -> Unit = {},
) {
    var selectedLang by remember { mutableStateOf("zh") }

    Row(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        // 中部靠左：填充卡片（高 624dp）
        ElevatedCard(
            modifier = Modifier
                .height(624.dp)
                .weight(1f),
        ) {
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(20.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                // 标题 + 正文
                Column {
                    Text(
                        text = "CubeLauncher for Android",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurface,
                    )
                    Spacer(Modifier.height(4.dp))
                    Text(
                        text = AnnotatedString(
                            "来瞧瞧新生代的Minecraft Java版启动器\n" +
                            "Check out the new generation of Minecraft Java launchers"
                        ),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }

                Spacer(Modifier.width(16.dp))

                // "你好 Hello👋"（45sp）
                Text(
                    text = "你好 Hello👋",
                    fontSize = 45.sp,
                    color = MaterialTheme.colorScheme.onSurface,
                )
            }
        }

        Spacer(Modifier.width(16.dp))

        // 右侧区域
        Column(
            modifier = Modifier
                .widthIn(min = 300.dp, max = 400.dp)
                .fillMaxHeight(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceEvenly,
        ) {
            // 简体中文 单选按钮
            Row(verticalAlignment = Alignment.CenterVertically) {
                RadioButton(
                    selected = selectedLang == "zh",
                    onClick = { selectedLang = "zh" },
                )
                Spacer(Modifier.width(8.dp))
                Text(
                    text = "简体中文",
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurface,
                )
            }

            // English 单选按钮
            Row(verticalAlignment = Alignment.CenterVertically) {
                RadioButton(
                    selected = selectedLang == "en",
                    onClick = { selectedLang = "en" },
                )
                Spacer(Modifier.width(8.dp))
                Text(
                    text = "English",
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurface,
                )
            }

            // 下部靠右：CTA 按钮（788×72dp）
            PressMorphButton(
                onClick = onNext,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(72.dp),
                idleCorner = 36.dp,
                pressCorner = 14.dp,
            ) {
                Icon(
                    imageVector = Icons.Filled.ArrowForward,
                    contentDescription = "Next",
                    modifier = Modifier.size(32.dp),
                )
            }
        }
    }
}
