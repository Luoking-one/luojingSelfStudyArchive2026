package com.zhenjizhang.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.zhenjizhang.R
import com.zhenjizhang.ui.theme.Muted
import com.zhenjizhang.ui.theme.Primary

@Composable
fun BottomNav(
    selectedTab: String,
    onTabChange: (String) -> Unit
) {
    val tabs = listOf("首页", "分析", "导入", "设置")

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(64.dp)
            .background(
                color = Color(0xE6FFFFFF),
                shape = RoundedCornerShape(topStart = 20.dp, topEnd = 20.dp)
            )
            .shadow(
                elevation = 8.dp,
                spotColor = Color(0x40000000)
            )
            .padding(horizontal = 20.dp, vertical = 8.dp),
        horizontalArrangement = androidx.compose.foundation.layout.Arrangement.SpaceEvenly,
        verticalAlignment = Alignment.CenterVertically
    ) {
        tabs.forEach { tab ->
            val isSelected = tab == selectedTab
            Box(
                modifier = Modifier
                    .weight(1f)
                    .height(48.dp)
                    .padding(vertical = 4.dp)
                    .clickable { onTabChange(tab) },
                contentAlignment = Alignment.Center
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = androidx.compose.foundation.layout.Arrangement.Center
                ) {
                    androidx.compose.foundation.Image(
                        painter = painterResource(
                            id = when (tab) {
                                "首页" -> R.drawable.ic_home
                                "分析" -> R.drawable.ic_analysis
                                "导入" -> R.drawable.ic_import
                                else -> R.drawable.ic_settings
                            }
                        ),
                        contentDescription = tab,
                        modifier = Modifier.size(22.dp),
                        colorFilter = ColorFilter.tint(
                            if (isSelected) Primary else Muted
                        )
                    )
                    Text(
                        text = tab,
                        color = if (isSelected) Primary else Muted,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Normal
                    )
                }
            }
        }
    }
}
