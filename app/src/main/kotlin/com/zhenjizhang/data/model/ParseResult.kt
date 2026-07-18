package com.zhenjizhang.data.model

data class ParseResult(
    val success: Boolean,
    val records: List<TransactionRecord> = emptyList(),
    val errorMessage: String = "",
    val parsedCount: Int = 0,
    val failedCount: Int = 0
)
