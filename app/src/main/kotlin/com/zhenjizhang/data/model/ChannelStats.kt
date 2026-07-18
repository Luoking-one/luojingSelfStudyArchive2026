package com.zhenjizhang.data.model

data class ChannelStats(
    val channel: String,
    val totalExpense: Double,
    val totalIncome: Double,
    val expenseCount: Int,
    val incomeCount: Int,
    val dailyAverage: Double
)
