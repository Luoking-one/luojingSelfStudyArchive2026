package com.zhenjizhang.data.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.zhenjizhang.data.model.TransactionRecord

@Database(
    entities = [TransactionRecord::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun transactionDao(): TransactionDao
}
