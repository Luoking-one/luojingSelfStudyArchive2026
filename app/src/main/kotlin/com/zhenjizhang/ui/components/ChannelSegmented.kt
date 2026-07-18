package com.zhenjizhang.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.zhenjizhang.ui.theme.Bg1
import com.zhenjizhang.ui.theme.Bg2
import com.zhenjizhang.ui.theme.Ink
import com.zhenjizhang.ui.theme.Muted
import com.zhenjizhang.ui.theme.Rule

@Composable
fun ChannelSegmented(
    selectedChannel: String,
    onChannelChange: (String) -> Unit
) {
    val channels = listOf(
        "all" to "合计",
        "wechat" to "微信",
        "alipay" to "支付宝"
    )

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                color = Bg1,
                shape = RoundedCornerShape(16.dp)
            )
            .shadow(
                elevation = 2.dp,
                shape = RoundedCornerShape(16.dp),
                ambientColor = Color(0x10000000),
                spotColor = Color(0x20000000)
            )
            .padding(4.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            channels.forEach { (value, label) ->
                val isSelected = value == selectedChannel
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .clickable { onChannelChange(value) }
                        .background(
                            color = if (isSelected) Bg2 else Color.Transparent,
                            shape = RoundedCornerShape(12.dp)
                        )
                        .padding(vertical = 8.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = label,
                        color = if (isSelected) Ink else Muted,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }
        }
    }
}
