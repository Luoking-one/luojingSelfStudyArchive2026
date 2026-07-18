package com.zhenjizhang.data.model

data class MonthStats(
    val totalExpense: Double,
    val totalIncome: Double,
    val netAmount: Double,
    val expenseCount: Int,
    val incomeCount: Int,
    val dailyAverage: Double,
    val monthOnMonthChange: Double
)
