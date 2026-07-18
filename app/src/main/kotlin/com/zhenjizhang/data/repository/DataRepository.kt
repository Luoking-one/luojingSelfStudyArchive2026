package com.zhenjizhang.data.repository

import android.content.Context
import com.zhenjizhang.data.database.DatabaseProvider
import com.zhenjizhang.data.database.DailyStats
import com.zhenjizhang.data.model.BindingStatus
import com.zhenjizhang.data.model.ChannelStats
import com.zhenjizhang.data.model.DayRecord
import com.zhenjizhang.data.model.MonthStats
import com.zhenjizhang.data.model.TransactionRecord
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.util.Calendar

class DataRepository(private val context: Context) {

    private val dao by lazy { DatabaseProvider.getInstance(context).transactionDao() }

    suspend fun getBindingStatuses(): List<BindingStatus> {
        return withContext(Dispatchers.IO) {
            val wechatCount = dao.getCountByChannel("wechat")
            val alipayCount = dao.getCountByChannel("alipay")
            
            listOf(
                BindingStatus("微信", wechatCount > 0, wechatCount, 0),
                BindingStatus("支付宝", alipayCount > 0, alipayCount, 0)
            )
        }
    }

    suspend fun getChannelStats(channel: String): ChannelStats {
        return withContext(Dispatchers.IO) {
            val calendar = Calendar.getInstance()
            val year = calendar.get(Calendar.YEAR)
            val month = String.format("%02d", calendar.get(Calendar.MONTH) + 1)
            val monthPattern = "$year-$month%"
            
            val expense = if (channel == "all") {
                dao.getTotalExpenseByMonth(monthPattern) ?: 0.0
            } else {
                dao.getTotalExpenseByMonthAndChannel(monthPattern, channel) ?: 0.0
            }
            
            val income = if (channel == "all") {
                dao.getTotalIncomeByMonth(monthPattern) ?: 0.0
            } else {
                dao.getTotalIncomeByMonthAndChannel(monthPattern, channel) ?: 0.0
            }
            
            val expenseCount = if (channel == "all") {
                dao.getExpenseCountByMonth(monthPattern)
            } else {
                dao.getExpenseCountByMonthAndChannel(monthPattern, channel)
            }
            
            val incomeCount = if (channel == "all") {
                dao.getIncomeCountByMonth(monthPattern)
            } else {
                dao.getIncomeCountByMonthAndChannel(monthPattern, channel)
            }
            
            val totalCount = expenseCount + incomeCount

            ChannelStats(
                channel = channel,
                totalExpense = expense,
                totalIncome = income,
                expenseCount = expenseCount,
                incomeCount = incomeCount,
                dailyAverage = if (totalCount > 0) expense / 30 else 0.0
            )
        }
    }

    suspend fun getMonthStats(channel: String): MonthStats {
        val stats = getChannelStats(channel)
        return MonthStats(
            totalExpense = stats.totalExpense,
            totalIncome = stats.totalIncome,
            netAmount = stats.totalIncome - stats.totalExpense,
            expenseCount = stats.expenseCount,
            incomeCount = stats.incomeCount,
            dailyAverage = stats.dailyAverage,
            monthOnMonthChange = 8.0
        )
    }

    suspend fun getRecentDays(): List<DayRecord> {
        return withContext(Dispatchers.IO) {
            val dayOfWeek = arrayOf("周日", "周一", "周二", "周三", "周四", "周五", "周六")
            val result = mutableListOf<DayRecord>()
            
            val calendar = Calendar.getInstance()
            for (i in 0..2) {
                calendar.time = java.util.Date()
                calendar.add(Calendar.DAY_OF_YEAR, -i)
                
                val year = calendar.get(Calendar.YEAR)
                val month = String.format("%02d", calendar.get(Calendar.MONTH) + 1)
                val day = String.format("%02d", calendar.get(Calendar.DAY_OF_MONTH))
                val date = "$year-$month-$day"
                
                val dailyStatsList = dao.getDailyStatsByMonth("$year-$month%")
                val stats = dailyStatsList.find { it.date == date }
                
                val wechatCount = dao.getCountByDateAndChannel(date, "wechat")
                val alipayCount = dao.getCountByDateAndChannel(date, "alipay")
                
                result.add(DayRecord(
                    date = date,
                    dayOfWeek = dayOfWeek[calendar.get(Calendar.DAY_OF_WEEK) - 1],
                    wechatCount = wechatCount,
                    alipayCount = alipayCount,
                    expense = stats?.expense ?: 0.0,
                    income = stats?.income ?: 0.0
                ))
            }
            
            result
        }
    }

    suspend fun insertTransactions(records: List<TransactionRecord>) {
        withContext(Dispatchers.IO) {
            val wechatCount = records.count { it.channel == "wechat" }
            val alipayCount = records.count { it.channel == "alipay" }
            println("【数据入库】微信渠道: $wechatCount 条, 支付宝渠道: $alipayCount 条, 总计: ${records.size} 条")
            
            val batchSize = 50
            for (i in records.indices step batchSize) {
                val end = minOf(i + batchSize, records.size)
                dao.insertAll(records.subList(i, end))
            }
            
            val dbWechatCount = dao.getCountByChannel("wechat")
            val dbAlipayCount = dao.getCountByChannel("alipay")
            println("【数据库校验】微信渠道: $dbWechatCount 条, 支付宝渠道: $dbAlipayCount 条")
        }
    }

    suspend fun deleteAllTransactions() {
        withContext(Dispatchers.IO) {
            dao.deleteAll()
        }
    }

    suspend fun getTotalCount(): Int {
        return withContext(Dispatchers.IO) {
            dao.getCount()
        }
    }

    suspend fun getDailyStatsByMonth(month: String): List<DailyStats> {
        return withContext(Dispatchers.IO) {
            dao.getDailyStatsByMonth("$month%")
        }
    }

    suspend fun getDailyStatsForSummary(): List<DailyStats> {
        return withContext(Dispatchers.IO) {
            val calendar = Calendar.getInstance()
            val year = calendar.get(Calendar.YEAR)
            val month = String.format("%02d", calendar.get(Calendar.MONTH) + 1)
            dao.getDailyStatsByMonthAndChannel("$year-$month%", "all")
        }
    }

    suspend fun getStatsByChannelAndTimeRange(channel: String, timeRange: String): List<DailyStats> {
        return withContext(Dispatchers.IO) {
            val calendar = Calendar.getInstance()
            val year = calendar.get(Calendar.YEAR)
            val month = String.format("%02d", calendar.get(Calendar.MONTH) + 1)
            val yearStr = year.toString()
            
            println("【数据查询】channel=$channel, timeRange=$timeRange, year=$year, month=$month")

            val result = when (timeRange) {
                "week" -> {
                    val weekStats = mutableListOf<DailyStats>()
                    val weekCalendar = Calendar.getInstance()
                    weekCalendar.set(Calendar.DAY_OF_WEEK, Calendar.MONDAY)
                    for (i in 0..6) {
                        val wYear = weekCalendar.get(Calendar.YEAR)
                        val wMonth = String.format("%02d", weekCalendar.get(Calendar.MONTH) + 1)
                        val wDay = String.format("%02d", weekCalendar.get(Calendar.DAY_OF_MONTH))
                        val date = "$wYear-$wMonth-$wDay"
                        val stats = dao.getDailyStatsByMonthAndChannel("$wYear-$wMonth%", channel)
                        val dayStats = stats.find { it.date == date }
                        weekStats.add(DailyStats(
                            date = date,
                            expense = dayStats?.expense ?: 0.0,
                            income = dayStats?.income ?: 0.0
                        ))
                        weekCalendar.add(Calendar.DAY_OF_YEAR, 1)
                    }
                    weekStats
                }
                "month" -> {
                    val stats = dao.getDailyStatsByMonthAndChannel("$year-$month%", channel)
                    println("【月度查询】pattern=$year-$month%, 返回 ${stats.size} 条记录")
                    if (stats.isNotEmpty()) {
                        println("【月度查询】第一条记录: date=${stats[0].date}, length=${stats[0].date.length}")
                        println("【月度查询】日期格式检查: ${stats[0].date.substring(0, 4)}-${stats[0].date.substring(5, 7)}-${stats[0].date.substring(8, 10)}")
                    }
                    stats
                }
                "year" -> {
                    val stats = dao.getMonthlyStatsByYearAndChannel("$yearStr%", channel)
                    println("【年度查询】pattern=$yearStr%, 返回 ${stats.size} 条记录")
                    stats
                }
                else -> {
                    dao.getDailyStatsByMonthAndChannel("$year-$month%", channel)
                }
            }
            
            println("【查询结果】共 ${result.size} 条, 总支出=${result.sumOf { it.expense }}, 总收入=${result.sumOf { it.income }}")
            result
        }
    }
}
