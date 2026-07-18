package com.zhenjizhang.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.zhenjizhang.data.model.BindingStatus
import com.zhenjizhang.ui.theme.Bg1
import com.zhenjizhang.ui.theme.Muted
import com.zhenjizhang.ui.theme.Rule
import com.zhenjizhang.ui.theme.Success

@Composable
fun BindingCard(
    status: BindingStatus
) {
    Column(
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
            .padding(12.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = androidx.compose.foundation.layout.Arrangement.SpaceBetween
        ) {
            Text(
                text = status.platform,
                color = Muted,
                fontSize = 12.sp
            )
            Box(
                modifier = Modifier.background(
                    color = Color(0x1410B981),
                    shape = RoundedCornerShape(100.dp)
                )
            ) {
                Text(
                    text = if (status.isBound) "已绑定" else "未绑定",
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp),
                    color = Success,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.SemiBold
                )
            }
        }
        Text(
            text = "本月已导入",
            modifier = Modifier.padding(top = 8.dp),
            fontSize = 14.sp,
            fontWeight = FontWeight.SemiBold
        )
        Text(
            text = "去重 ${status.deduplicated} 条 · 失败 ${status.failed}",
            modifier = Modifier.padding(top = 4.dp),
            color = Muted,
            fontSize = 12.sp
        )
    }
}
