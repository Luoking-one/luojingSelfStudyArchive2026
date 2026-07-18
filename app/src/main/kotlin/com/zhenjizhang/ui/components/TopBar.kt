package com.zhenjizhang.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.zhenjizhang.ui.theme.Ink
import com.zhenjizhang.ui.theme.White

@Composable
fun TopBar() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 16.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = androidx.compose.foundation.layout.Arrangement.SpaceBetween
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier.background(
                    color = Color(0x20FFFFFF),
                    shape = RoundedCornerShape(20.dp)
                )
            ) {
                Text(
                    text = "2026年7月",
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp),
                    color = White,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.SemiBold
                )
            }
            Text(
                text = "更新于 10:21",
                modifier = Modifier.padding(start = 8.dp),
                color = Color(0xD9FFFFFF),
                fontSize = 12.sp
            )
        }

        Text(
            text = "真记账",
            color = White,
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold
        )
    }
}
