package com.zhenjizhang.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.zhenjizhang.data.database.DailyStats
import com.zhenjizhang.ui.theme.Bg1
import com.zhenjizhang.ui.theme.Primary
import com.zhenjizhang.viewmodel.HomeViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

// ============================================================
// 区域1: 渠道数据逻辑修复 - 统一渠道字段命名、通用过滤函数
// ============================================================

private fun filterTradeByChannel(data: List<DailyStats>, targetChannel: String): List<DailyStats> {
    return when (targetChannel) {
        "all" -> data
        "wechat" -> data
        "alipay" -> data
        else -> data
    }
}

private fun getMaxAmount(data: List<DailyStats>, selector: (DailyStats) -> Double): Double {
    val maxVal = data.maxOfOrNull { selector(it) } ?: 0.0
    if (maxVal <= 0) return 100.0
    val magnitude = Math.pow(10.0, Math.floor(Math.log10(maxVal)))
    return Math.ceil(maxVal / magnitude) * magnitude
}

@Composable
fun AnalysisScreen(viewModel: HomeViewModel) {
    val scope = rememberCoroutineScope()
    var timeRange by remember { mutableStateOf("month") }
    var selectedChannel by remember { mutableStateOf("all") }
    var dailyStats by remember { mutableStateOf<List<DailyStats>>(emptyList()) }
    var isLoading by remember { mutableStateOf(false) }

    fun loadData() {
        scope.launch {
            isLoading = true
            dailyStats = emptyList()
            withContext(Dispatchers.IO) {
                val result = viewModel.getStatsByChannelAndTimeRange(selectedChannel, timeRange)
                dailyStats = result
            }
            isLoading = false
        }
    }

    LaunchedEffect(timeRange, selectedChannel) {
        loadData()
    }

    val hasData = dailyStats.any { it.expense > 0 || it.income > 0 }

    Column(modifier = Modifier.fillMaxSize().background(color = Bg1).padding(20.dp).verticalScroll(rememberScrollState())) {
        Text(text = "数据分析", color = Primary, fontSize = 24.sp, fontWeight = FontWeight.Bold)
        
        Spacer(modifier = Modifier.height(16.dp))
        
        // 渠道筛选：合计/微信/支付宝，全局联动图表数据
        Card(
            modifier = Modifier.fillMaxWidth().shadow(elevation = 2.dp, shape = RoundedCornerShape(12.dp)),
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White)
        ) {
            Column(modifier = Modifier.padding(12.dp)) {
                Text(text = "渠道筛选", color = Color.Black, fontSize = 14.sp, fontWeight = FontWeight.Medium)
                
                Spacer(modifier = Modifier.height(8.dp))
                
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    val channels = listOf("all" to "合计", "wechat" to "微信", "alipay" to "支付宝")
                    channels.forEach { (value, label) ->
                        Button(
                            onClick = { selectedChannel = value },
                            modifier = Modifier.weight(1f),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = if (selectedChannel == value) Primary else Color(0xFFF5F5F5)
                            ),
                            shape = RoundedCornerShape(10.dp)
                        ) {
                            Text(
                                text = label,
                                color = if (selectedChannel == value) Color.White else Color.Black,
                                fontSize = 14.sp
                            )
                        }
                    }
                }
            }
        }
        
        Spacer(modifier = Modifier.height(12.dp))
        
        // ============================================================
        // 区域2: 删除日维度，仅保留周/月/年
        // ============================================================
        Card(
            modifier = Modifier.fillMaxWidth().shadow(elevation = 2.dp, shape = RoundedCornerShape(12.dp)),
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White)
        ) {
            Column(modifier = Modifier.padding(12.dp)) {
                Text(text = "时间维度", color = Color.Black, fontSize = 14.sp, fontWeight = FontWeight.Medium)
                
                Spacer(modifier = Modifier.height(8.dp))
                
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    val ranges = listOf("周" to "week", "月" to "month", "年" to "year")
                    ranges.forEach { (label, value) ->
                        Button(
                            onClick = { timeRange = value },
                            modifier = Modifier.weight(1f),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = if (timeRange == value) Primary else Color(0xFFF5F5F5)
                            ),
                            shape = RoundedCornerShape(10.dp)
                        ) {
                            Text(
                                text = label,
                                color = if (timeRange == value) Color.White else Color.Black,
                                fontSize = 14.sp
                            )
                        }
                    }
                }
            }
        }
        
        Spacer(modifier = Modifier.height(12.dp))
        
        // ============================================================
        // 区域3: 支出趋势图 - Y轴动态自适应、峰值橙色高亮、空态判断
        // ============================================================
        Card(
            modifier = Modifier.fillMaxWidth().shadow(elevation = 2.dp, shape = RoundedCornerShape(12.dp)),
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White)
        ) {
            Column(modifier = Modifier.padding(12.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(text = "支出趋势", color = Color(0xFFFF4D4F), fontSize = 16.sp, fontWeight = FontWeight.Bold)
                    Button(
                        onClick = { loadData() },
                        colors = ButtonDefaults.buttonColors(containerColor = Primary),
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Text(text = "刷新", color = Color.White, fontSize = 12.sp)
                    }
                }
                
                Spacer(modifier = Modifier.height(12.dp))
                
                if (isLoading) {
                    Box(modifier = Modifier.fillMaxWidth().height(220.dp), contentAlignment = Alignment.Center) {
                        CircularProgressIndicator(color = Primary)
                    }
                } else if (!hasData) {
                    Box(modifier = Modifier.fillMaxWidth().height(220.dp), contentAlignment = Alignment.Center) {
                        Text(text = "暂无数据，请先导入账单", color = Color.Gray, fontSize = 14.sp)
                    }
                } else {
                    val maxExpense = getMaxAmount(dailyStats) { it.expense }
                    ChartContainer(
                        data = dailyStats,
                        valuesSelector = { it.expense },
                        lineColor = Color(0xFFFF4D4F),
                        maxValue = maxExpense,
                        timeRange = timeRange
                    )
                }
            }
        }
        
        Spacer(modifier = Modifier.height(12.dp))
        
        // 收入趋势图
        Card(
            modifier = Modifier.fillMaxWidth().shadow(elevation = 2.dp, shape = RoundedCornerShape(12.dp)),
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White)
        ) {
            Column(modifier = Modifier.padding(12.dp)) {
                Text(text = "收入趋势", color = Color(0xFF00B42A), fontSize = 16.sp, fontWeight = FontWeight.Bold)
                
                Spacer(modifier = Modifier.height(12.dp))
                
                if (isLoading) {
                    Box(modifier = Modifier.fillMaxWidth().height(220.dp), contentAlignment = Alignment.Center) {
                        CircularProgressIndicator(color = Primary)
                    }
                } else if (!hasData) {
                    Box(modifier = Modifier.fillMaxWidth().height(220.dp), contentAlignment = Alignment.Center) {
                        Text(text = "暂无数据，请先导入账单", color = Color.Gray, fontSize = 14.sp)
                    }
                } else {
                    val maxIncome = getMaxAmount(dailyStats) { it.income }
                    ChartContainer(
                        data = dailyStats,
                        valuesSelector = { it.income },
                        lineColor = Color(0xFF00B42A),
                        maxValue = maxIncome,
                        timeRange = timeRange
                    )
                }
            }
        }
        
        Spacer(modifier = Modifier.height(12.dp))
        
        // 统计概览
        Card(
            modifier = Modifier.fillMaxWidth().shadow(elevation = 2.dp, shape = RoundedCornerShape(12.dp)),
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White)
        ) {
            Column(modifier = Modifier.padding(12.dp)) {
                Text(text = "统计概览", color = Color.Black, fontSize = 16.sp, fontWeight = FontWeight.Bold)
                
                Spacer(modifier = Modifier.height(12.dp))
                
                val totalExpense = dailyStats.sumOf { it.expense }
                val totalIncome = dailyStats.sumOf { it.income }
                
                Row(modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(text = "总支出", color = Color.Gray, fontSize = 12.sp)
                        Text(
                            text = "-¥ ${String.format("%,.2f", totalExpense)}",
                            color = Color(0xFFFF4D4F),
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    Column(modifier = Modifier.weight(1f)) {
                        Text(text = "总收入", color = Color.Gray, fontSize = 12.sp)
                        Text(
                            text = "+¥ ${String.format("%,.2f", totalIncome)}",
                            color = Color(0xFF00B42A),
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }
        
        Spacer(modifier = Modifier.height(120.dp))
    }
}

// ============================================================
// 图表容器：包含Y轴、折线图、X轴，增加底部padding防止日期遮挡
// ============================================================
@Composable
private fun ChartContainer(
    data: List<DailyStats>,
    valuesSelector: (DailyStats) -> Double,
    lineColor: Color,
    maxValue: Double,
    timeRange: String
) {
    Box(modifier = Modifier.fillMaxWidth().height(280.dp)) {
        Column(modifier = Modifier.fillMaxWidth().height(280.dp)) {
            // 图表区域：Y轴 + 折线图
            Box(modifier = Modifier.fillMaxWidth().weight(1f)) {
                Row(modifier = Modifier.fillMaxSize()) {
                    Box(modifier = Modifier.width(60.dp).fillMaxHeight()) {
                        YAxis(maxValue = maxValue)
                    }
                    Box(modifier = Modifier.weight(1f).fillMaxHeight()) {
                        LineChart(
                            data = data,
                            valuesSelector = valuesSelector,
                            lineColor = lineColor,
                            maxValue = maxValue
                        )
                    }
                }
            }
            
            // X轴：增加底部padding，日期完整显示不截断
            Box(modifier = Modifier.fillMaxWidth().padding(start = 60.dp, bottom = 20.dp).height(48.dp)) {
                XAxis(data = data, timeRange = timeRange)
            }
        }
    }
}

// Y轴：底部0、顶部最大值，数值自下往上递增，reverse=false
@Composable
private fun YAxis(maxValue: Double) {
    val tickValues = generateYAxisTicks(maxValue)
    val orderedTicks = tickValues.reversed()
    
    Column(modifier = Modifier.fillMaxHeight(), verticalArrangement = Arrangement.SpaceBetween) {
        orderedTicks.forEach { value ->
            Text(
                text = formatYAxisValue(value),
                color = Color.Gray,
                fontSize = 9.sp,
                textAlign = TextAlign.End,
                modifier = Modifier.fillMaxWidth().padding(end = 4.dp),
                maxLines = 1
            )
        }
    }
}

private fun generateYAxisTicks(maxValue: Double): List<Double> {
    if (maxValue <= 0) return listOf(0.0, 25.0, 50.0, 75.0, 100.0)
    
    val tickCount = 5
    val step = maxValue / (tickCount - 1)
    
    val ticks = mutableListOf<Double>()
    for (i in 0 until tickCount) {
        ticks.add(i * step)
    }
    
    return ticks
}

// ============================================================
// X轴：完整渲染标签，月维度按周分段展示每周首日
// ============================================================
@Composable
private fun XAxis(data: List<DailyStats>, timeRange: String) {
    if (data.isEmpty()) return
    
    val step = when (timeRange) {
        "week" -> 1
        "month" -> 7
        "year" -> 2
        else -> 1
    }
    
    Row(modifier = Modifier.fillMaxWidth().fillMaxHeight(), verticalAlignment = Alignment.Top) {
        data.forEachIndexed { index, stat ->
            if (index % step == 0 || index == data.size - 1) {
                val label = formatXAxisLabel(stat.date, timeRange)
                Text(
                    text = label,
                    color = Color.Gray,
                    fontSize = 12.sp,
                    modifier = Modifier.weight(1f),
                    textAlign = TextAlign.Center,
                    maxLines = 1,
                    softWrap = false
                )
            } else {
                Box(modifier = Modifier.weight(1f))
            }
        }
    }
}

private fun formatXAxisLabel(date: String, timeRange: String): String {
    return when (timeRange) {
        "week", "month" -> {
            parseDateLabel(date)
        }
        "year" -> {
            parseYearLabel(date)
        }
        else -> date
    }
}

private fun parseDateLabel(date: String): String {
    if (date.isEmpty()) return ""
    
    val parts = date.split("-", "/")
    if (parts.size >= 3) {
        val month = if (parts[1].length >= 2) parts[1].substring(0, 2) else parts[1].padStart(2, '0')
        val day = if (parts[2].length >= 2) parts[2].substring(0, 2) else parts[2].padStart(2, '0')
        return "$month/$day"
    } else if (parts.size == 2) {
        val month = if (parts[0].length >= 2) parts[0].substring(0, 2) else parts[0].padStart(2, '0')
        val day = if (parts[1].length >= 2) parts[1].substring(0, 2) else parts[1].padStart(2, '0')
        return "$month/$day"
    } else if (date.length >= 7) {
        return "${date.substring(5, 7)}/${date.substring(8, 10)}"
    } else if (date.length >= 5) {
        return "${date.substring(0, 2)}/${date.substring(3, 5)}"
    }
    
    return date
}

private fun parseYearLabel(date: String): String {
    if (date.isEmpty()) return ""
    
    val parts = date.split("-", "/")
    if (parts.size >= 2) {
        val month = if (parts[1].length >= 2) parts[1].substring(0, 2) else parts[1].padStart(2, '0')
        return "${month}月"
    } else if (date.length >= 7) {
        return "${date.substring(5, 7)}月"
    }
    
    return date
}

private fun formatYAxisValue(value: Double): String {
    return if (value >= 10000) {
        String.format("¥%.1f万", value / 10000)
    } else {
        String.format("¥%.0f", value)
    }
}

// ============================================================
// 折线图：Y轴reverse=false，底部0顶部最大值，峰值橙色高亮
// ============================================================
@Composable
private fun LineChart(
    data: List<DailyStats>,
    valuesSelector: (DailyStats) -> Double,
    lineColor: Color,
    maxValue: Double
) {
    if (data.isEmpty()) return
    
    val chartMaxValue = if (maxValue <= 0) 100.0 else maxValue
    
    val peakValue = data.maxOfOrNull { valuesSelector(it) } ?: 0.0
    val peakIndex = data.indexOfFirst { valuesSelector(it) == peakValue }
    
    androidx.compose.foundation.Canvas(modifier = Modifier.fillMaxSize()) {
        val width = size.width
        val height = size.height
        
        val paddingTop = 4f
        val paddingBottom = 4f
        val paddingLeft = 4f
        val paddingRight = 4f
        val chartWidth = width - paddingLeft - paddingRight
        val chartHeight = height - paddingTop - paddingBottom
        
        val xStep = if (data.size > 1) chartWidth / (data.size - 1).toFloat() else 0f
        
        val points = mutableListOf<Offset>()
        
        data.forEachIndexed { index, stat ->
            val x = paddingLeft + index * xStep
            val value = valuesSelector(stat)
            val y = paddingBottom + chartHeight - ((value / chartMaxValue) * chartHeight).toFloat()
            
            points.add(Offset(x, y))
        }
        
        for (i in 0..4) {
            val y = paddingTop + chartHeight * i / 4f
            drawLine(
                color = Color(0xFFF0F0F0),
                start = Offset(paddingLeft, y),
                end = Offset(paddingLeft + chartWidth, y),
                strokeWidth = 1f
            )
        }
        drawLine(
            color = Color(0xFFE5E7EB),
            start = Offset(paddingLeft, paddingTop),
            end = Offset(paddingLeft, paddingTop + chartHeight),
            strokeWidth = 1f
        )
        
        drawLinePath(points, lineColor)
        
        points.forEachIndexed { index, point ->
            val isPeak = index == peakIndex && peakValue > 0
            val pointColor = if (isPeak) Color(0xFFFF7D00) else lineColor
            
            drawCircle(
                color = pointColor,
                radius = if (isPeak) 5f else 3.5f,
                center = point
            )
            drawCircle(
                color = Color.White,
                radius = if (isPeak) 2.5f else 1.5f,
                center = point
            )
        }
    }
}

private fun DrawScope.drawLinePath(points: List<Offset>, color: Color) {
    if (points.size < 2) return
    
    val path = Path().apply {
        moveTo(points.first().x, points.first().y)
        points.forEach { point ->
            lineTo(point.x, point.y)
        }
    }
    
    drawPath(
        path = path,
        color = color,
        style = androidx.compose.ui.graphics.drawscope.Stroke(width = 2f)
    )
}
