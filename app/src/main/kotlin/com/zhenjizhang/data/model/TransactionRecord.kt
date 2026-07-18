package com.zhenjizhang.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.UUID

@Entity(tableName = "transactions")
data class TransactionRecord(
    @PrimaryKey val id: String = UUID.randomUUID().toString(),
    val channel: String,
    val transactionType: String,
    val category: String,
    val amount: Double,
    val date: String,
    val time: String,
    val description: String,
    val merchant: String,
    val status: String
)
