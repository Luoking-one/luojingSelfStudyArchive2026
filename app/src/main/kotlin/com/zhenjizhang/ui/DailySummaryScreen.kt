package com.zhenjizhang.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import com.zhenjizhang.data.database.DailyStats
import com.zhenjizhang.ui.theme.Bg1
import com.zhenjizhang.ui.theme.Primary
import com.zhenjizhang.viewmodel.HomeViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

@Composable
fun DailySummaryScreen(
    viewModel: HomeViewModel,
    onBack: () -> Unit
) {
    val scope = rememberCoroutineScope()
    var dailyStatsList by remember { mutableStateOf<List<DailyStats>>(emptyList()) }
    var isLoading by remember { mutableStateOf(true) }

    LaunchedEffect(Unit) {
        scope.launch {
            isLoading = true
            withContext(Dispatchers.IO) {
                dailyStatsList = viewModel.getDailyStatsForSummary()
            }
            isLoading = false
        }
    }

    Column(modifier = Modifier.fillMaxSize().background(color = Bg1)) {
        TopBarWithBack(onBack = onBack, title = "每日收支汇总")
        
        if (isLoading) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator(color = Primary)
            }
        } else if (dailyStatsList.isEmpty()) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text(text = "暂无数据，请先导入账单", color = Color.Gray, fontSize = 16.sp)
            }
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp),
                contentPadding = PaddingValues(bottom = 80.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth().shadow(elevation = 2.dp, shape = RoundedCornerShape(12.dp)),
                        shape = RoundedCornerShape(12.dp),
                        colors = CardDefaults.cardColors(containerColor = Color.White)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(text = "本月总计", color = Color.Black, fontSize = 16.sp, fontWeight = FontWeight.Bold)
                            
                            Spacer(modifier = Modifier.height(12.dp))
                            
                            val totalExpense = dailyStatsList.sumOf { it.expense }
                            val totalIncome = dailyStatsList.sumOf { it.income }
                            
                            Row(modifier = Modifier.fillMaxWidth()) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(text = "总支出", color = Color.Gray, fontSize = 12.sp)
                                    Text(
                                        text = "-¥ ${String.format("%,.2f", totalExpense)}",
                                        color = Color(0xFFFF4D4F),
                                        fontSize = 20.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(text = "总收入", color = Color.Gray, fontSize = 12.sp)
                                    Text(
                                        text = "+¥ ${String.format("%,.2f", totalIncome)}",
                                        color = Color(0xFF00B42A),
                                        fontSize = 20.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                        }
                    }
                }

                items(dailyStatsList.size) { index ->
                    val stats = dailyStatsList[index]
                    Card(
                        modifier = Modifier.fillMaxWidth().shadow(elevation = 1.dp, shape = RoundedCornerShape(12.dp)),
                        shape = RoundedCornerShape(12.dp),
                        colors = CardDefaults.cardColors(containerColor = Color.White)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(text = formatDate(stats.date), color = Color.Black, fontSize = 16.sp, fontWeight = FontWeight.Medium)
                                Text(text = getDayOfWeek(stats.date), color = Color.Gray, fontSize = 12.sp)
                            }
                            
                            Spacer(modifier = Modifier.height(8.dp))
                            
                            Row(modifier = Modifier.fillMaxWidth()) {
                                if (stats.expense > 0) {
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(text = "支出", color = Color(0xFFFF4D4F), fontSize = 12.sp)
                                        Text(
                                            text = "-¥ ${String.format("%,.2f", stats.expense)}",
                                            color = Color(0xFFFF4D4F),
                                            fontSize = 16.sp,
                                            fontWeight = FontWeight.SemiBold
                                        )
                                    }
                                }
                                if (stats.income > 0) {
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(text = "收入", color = Color(0xFF00B42A), fontSize = 12.sp)
                                        Text(
                                            text = "+¥ ${String.format("%,.2f", stats.income)}",
                                            color = Color(0xFF00B42A),
                                            fontSize = 16.sp,
                                            fontWeight = FontWeight.SemiBold
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun TopBarWithBack(
    onBack: () -> Unit,
    title: String
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(color = Color.White)
            .padding(horizontal = 20.dp, vertical = 16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        IconButton(onClick = onBack) {
            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                contentDescription = "返回",
                tint = Color.Black
            )
        }
        Spacer(modifier = Modifier.width(12.dp))
        Text(text = title, color = Color.Black, fontSize = 18.sp, fontWeight = FontWeight.Bold)
    }
}

private fun formatDate(date: String): String {
    if (date.length >= 10) {
        val month = date.substring(5, 7)
        val day = date.substring(8, 10)
        return "${month}月${day}日"
    }
    return date
}

private fun getDayOfWeek(date: String): String {
    if (date.length >= 10) {
        val year = date.substring(0, 4).toInt()
        val month = date.substring(5, 7).toInt() - 1
        val day = date.substring(8, 10).toInt()
        
        val calendar = java.util.Calendar.getInstance()
        calendar.set(year, month, day)
        
        val dayOfWeek = calendar.get(java.util.Calendar.DAY_OF_WEEK)
        return when (dayOfWeek) {
            java.util.Calendar.MONDAY -> "周一"
            java.util.Calendar.TUESDAY -> "周二"
            java.util.Calendar.WEDNESDAY -> "周三"
            java.util.Calendar.THURSDAY -> "周四"
            java.util.Calendar.FRIDAY -> "周五"
            java.util.Calendar.SATURDAY -> "周六"
            java.util.Calendar.SUNDAY -> "周日"
            else -> ""
        }
    }
    return ""
}
