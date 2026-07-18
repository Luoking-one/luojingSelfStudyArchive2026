package com.zhenjizhang.data.model

data class DayRecord(
    val date: String,
    val dayOfWeek: String,
    val wechatCount: Int,
    val alipayCount: Int,
    val expense: Double,
    val income: Double
)
