package com.zhenjizhang.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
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
import com.zhenjizhang.data.model.DayRecord
import com.zhenjizhang.utils.formatAmount
import com.zhenjizhang.ui.theme.Bg1
import com.zhenjizhang.ui.theme.Danger
import com.zhenjizhang.ui.theme.Muted
import com.zhenjizhang.ui.theme.Success

@Composable
fun RecentDaysList(
    days: List<DayRecord>,
    onRefresh: () -> Unit
) {
    Column(
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = androidx.compose.foundation.layout.Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "最近 3 天",
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "下拉刷新",
                modifier = Modifier
                    .clickable { onRefresh() }
                    .padding(vertical = 4.dp),
                color = Muted,
                fontSize = 12.sp,
                textDecoration = androidx.compose.ui.text.style.TextDecoration.Underline
            )
        }

        Column(
            modifier = Modifier.padding(top = 12.dp),
            verticalArrangement = androidx.compose.foundation.layout.Arrangement.spacedBy(8.dp)
        ) {
            days.forEach { day ->
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { }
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
                        .padding(16.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = androidx.compose.foundation.layout.Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text(
                                text = "${day.date} · ${day.dayOfWeek}",
                                fontSize = 14.sp,
                                fontWeight = FontWeight.SemiBold
                            )
                            Text(
                                text = "微信 ${day.wechatCount} 笔 · 支付宝 ${day.alipayCount} 笔",
                                modifier = Modifier.padding(top = 4.dp),
                                color = Muted,
                                fontSize = 12.sp
                            )
                        }
                        Column(
                            horizontalAlignment = Alignment.End
                        ) {
                            Text(
                                text = "-¥${formatAmount(day.expense)}",
                                color = Danger,
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold,
                                fontFamily = androidx.compose.ui.text.font.FontFamily.Monospace
                            )
                            Text(
                                text = "+¥${formatAmount(day.income)}",
                                modifier = Modifier.padding(top = 2.dp),
                                color = Success,
                                fontSize = 12.sp,
                                fontFamily = androidx.compose.ui.text.font.FontFamily.Monospace
                            )
                        }
                    }
                }
            }
        }
    }
}