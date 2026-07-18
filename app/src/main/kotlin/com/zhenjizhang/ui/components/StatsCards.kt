package com.zhenjizhang.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.zhenjizhang.data.model.MonthStats
import com.zhenjizhang.utils.formatAmount
import com.zhenjizhang.ui.theme.*

@Composable
fun StatsCards(
    stats: MonthStats
) {
    Column(
        modifier = Modifier.fillMaxWidth()
    ) {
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
                .padding(16.dp)
        ) {
            Column {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "本月总支出",
                        color = Muted,
                        fontSize = 12.sp
                    )
                    Box(
                        modifier = Modifier.background(
                            color = Color(0x14EF4444),
                            shape = RoundedCornerShape(100.dp)
                        )
                    ) {
                        Text(
                            text = "支出",
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp),
                            color = Danger,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                }
                Text(
                    text = "¥ ${formatAmount(stats.totalExpense)}",
                    modifier = Modifier.padding(top = 8.dp),
                    color = Danger,
                    fontSize = 32.sp,
                    fontWeight = FontWeight.Bold,
                    fontFamily = androidx.compose.ui.text.font.FontFamily.Monospace
                )
                Text(
                    text = "交易 ${stats.expenseCount} 笔 · 日均 ¥ ${formatAmount(stats.dailyAverage)}",
                    modifier = Modifier.padding(top = 4.dp),
                    color = Muted,
                    fontSize = 12.sp
                )
            }
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 12.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Box(
                modifier = Modifier
                    .weight(1f)
                    .heightIn(min = 140.dp)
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
                    .padding(20.dp)
            ) {
                Column(modifier = Modifier.fillMaxWidth()) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = "本月总收入",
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
                                text = "收入",
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp),
                                color = Success,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                    }
                    Text(
                        text = "¥ ${formatAmount(stats.totalIncome)}",
                        modifier = Modifier.padding(top = 8.dp),
                        color = Success,
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold,
                        fontFamily = androidx.compose.ui.text.font.FontFamily.Monospace
                    )
                    Text(
                        text = "交易 ${stats.incomeCount} 笔",
                        modifier = Modifier.padding(top = 8.dp),
                        color = Muted,
                        fontSize = 12.sp
                    )
                }
            }

            Box(
                modifier = Modifier
                    .weight(1f)
                    .heightIn(min = 140.dp)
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
                    .padding(20.dp)
            ) {
                Column(modifier = Modifier.fillMaxWidth()) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = "净额",
                            color = Muted,
                            fontSize = 12.sp
                        )
                        Box(
                            modifier = Modifier.background(
                                color = Color(0x146366F1),
                                shape = RoundedCornerShape(100.dp)
                            )
                        ) {
                            Text(
                                text = "结余",
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp),
                                color = Primary,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                    }
                    Text(
                        text = "¥ ${formatAmount(stats.netAmount)}",
                        modifier = Modifier.padding(top = 8.dp),
                        color = Primary,
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold,
                        fontFamily = androidx.compose.ui.text.font.FontFamily.Monospace
                    )
                    Text(
                        text = "较上月 +${stats.monthOnMonthChange}%",
                        modifier = Modifier.padding(top = 8.dp),
                        color = Muted,
                        fontSize = 12.sp
                    )
                }
            }
        }
    }
}
