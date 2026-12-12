package com.increment.app

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp

/**
 * 首次启动的三步引导卡。
 *
 * 依据：试用问卷里「首页让我一眼知道下一步」是全场最低分（3.33/5），
 * 另有 3 位同学的原话是「不知道从哪开始」「新手指引做得不够好」。
 * 点过「知道了」之后写入本地标记，不再出现；换设备或清数据后会重新提示一次。
 */
@Composable
fun OnboardingCard(modifier: Modifier = Modifier) {
    val context = LocalContext.current
    val prefs = remember { context.getSharedPreferences("onboarding", android.content.Context.MODE_PRIVATE) }
    var visible by remember { mutableStateOf(!prefs.getBoolean("seen_v1", false)) }
    if (!visible) return
    val palette = MaterialTheme.colorScheme
    Panel(modifier, color = palette.secondaryContainer) {
        Text("三步上手", color = palette.onSecondaryContainer, style = MaterialTheme.typography.titleMedium)
        Text(
            "1. 点「开始今日练习」，第一遍只听前 1 分钟，抓住主旨就行。\n" +
                "2. 精读时点一下字幕框，用「句子聚焦」看这句话的语法和语境。\n" +
                "3. 写完摘要点「写作自查」，可以让 AI 指出具体哪句有问题。",
            color = palette.onSecondaryContainer,
            style = MaterialTheme.typography.bodyMedium
        )
        Spacer(Modifier.height(4.dp))
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End, verticalAlignment = Alignment.CenterVertically) {
            TextButton(
                onClick = {
                    prefs.edit().putBoolean("seen_v1", true).apply()
                    visible = false
                },
                modifier = Modifier.height(48.dp)
            ) {
                Text("知道了，开始练习", color = palette.onSecondaryContainer)
            }
        }
    }
}
