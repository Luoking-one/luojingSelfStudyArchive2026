package com.zhenjizhang.data.database

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.zhenjizhang.data.model.TransactionRecord
import kotlinx.coroutines.flow.Flow

@Dao
interface TransactionDao {
    @Insert
    suspend fun insert(record: TransactionRecord)

    @Insert
    suspend fun insertAll(records: List<TransactionRecord>)

    @Update
    suspend fun update(record: TransactionRecord)

    @Delete
    suspend fun delete(record: TransactionRecord)

    @Query("DELETE FROM transactions")
    suspend fun deleteAll()

    @Query("SELECT * FROM transactions ORDER BY date DESC, time DESC")
    fun getAllTransactions(): Flow<List<TransactionRecord>>

    @Query("SELECT * FROM transactions WHERE channel = :channel ORDER BY date DESC, time DESC")
    fun getTransactionsByChannel(channel: String): Flow<List<TransactionRecord>>

    @Query("SELECT * FROM transactions WHERE date LIKE :datePattern ORDER BY date DESC, time DESC")
    fun getTransactionsByDate(datePattern: String): Flow<List<TransactionRecord>>

    @Query("SELECT SUM(amount) FROM transactions WHERE transactionType = '支出'")
    suspend fun getTotalExpense(): Double?

    @Query("SELECT SUM(amount) FROM transactions WHERE transactionType = '收入'")
    suspend fun getTotalIncome(): Double?

    @Query("SELECT SUM(amount) FROM transactions WHERE transactionType = '支出' AND channel = :channel")
    suspend fun getTotalExpenseByChannel(channel: String): Double?

    @Query("SELECT SUM(amount) FROM transactions WHERE transactionType = '收入' AND channel = :channel")
    suspend fun getTotalIncomeByChannel(channel: String): Double?

    @Query("SELECT SUM(amount) FROM transactions WHERE transactionType = '支出' AND date LIKE :monthPattern")
    suspend fun getTotalExpenseByMonth(monthPattern: String): Double?

    @Query("SELECT SUM(amount) FROM transactions WHERE transactionType = '收入' AND date LIKE :monthPattern")
    suspend fun getTotalIncomeByMonth(monthPattern: String): Double?

    @Query("SELECT SUM(amount) FROM transactions WHERE transactionType = '支出' AND date LIKE :monthPattern AND channel = :channel")
    suspend fun getTotalExpenseByMonthAndChannel(monthPattern: String, channel: String): Double?

    @Query("SELECT SUM(amount) FROM transactions WHERE transactionType = '收入' AND date LIKE :monthPattern AND channel = :channel")
    suspend fun getTotalIncomeByMonthAndChannel(monthPattern: String, channel: String): Double?

    @Query("SELECT COUNT(*) FROM transactions WHERE transactionType = '支出'")
    suspend fun getExpenseCount(): Int

    @Query("SELECT COUNT(*) FROM transactions WHERE transactionType = '收入'")
    suspend fun getIncomeCount(): Int

    @Query("SELECT COUNT(*) FROM transactions WHERE transactionType = '支出' AND channel = :channel")
    suspend fun getExpenseCountByChannel(channel: String): Int

    @Query("SELECT COUNT(*) FROM transactions WHERE transactionType = '收入' AND channel = :channel")
    suspend fun getIncomeCountByChannel(channel: String): Int

    @Query("SELECT COUNT(*) FROM transactions WHERE transactionType = '支出' AND date LIKE :monthPattern")
    suspend fun getExpenseCountByMonth(monthPattern: String): Int

    @Query("SELECT COUNT(*) FROM transactions WHERE transactionType = '收入' AND date LIKE :monthPattern")
    suspend fun getIncomeCountByMonth(monthPattern: String): Int

    @Query("SELECT COUNT(*) FROM transactions WHERE transactionType = '支出' AND date LIKE :monthPattern AND channel = :channel")
    suspend fun getExpenseCountByMonthAndChannel(monthPattern: String, channel: String): Int

    @Query("SELECT COUNT(*) FROM transactions WHERE transactionType = '收入' AND date LIKE :monthPattern AND channel = :channel")
    suspend fun getIncomeCountByMonthAndChannel(monthPattern: String, channel: String): Int

    @Query("SELECT date, SUM(CASE WHEN transactionType = '支出' THEN amount ELSE 0 END) as expense, SUM(CASE WHEN transactionType = '收入' THEN amount ELSE 0 END) as income FROM transactions WHERE date LIKE :monthPattern GROUP BY date ORDER BY date")
    suspend fun getDailyStatsByMonth(monthPattern: String): List<DailyStats>

    @Query("SELECT date, SUM(CASE WHEN transactionType = '支出' THEN amount ELSE 0 END) as expense, SUM(CASE WHEN transactionType = '收入' THEN amount ELSE 0 END) as income FROM transactions WHERE date LIKE :monthPattern AND (:channel = 'all' OR channel = :channel) GROUP BY date ORDER BY date")
    suspend fun getDailyStatsByMonthAndChannel(monthPattern: String, channel: String): List<DailyStats>

    @Query("SELECT substr(date, 1, 7) as date, SUM(CASE WHEN transactionType = '支出' THEN amount ELSE 0 END) as expense, SUM(CASE WHEN transactionType = '收入' THEN amount ELSE 0 END) as income FROM transactions WHERE date LIKE :yearPattern AND (:channel = 'all' OR channel = :channel) GROUP BY substr(date, 1, 7) ORDER BY date")
    suspend fun getMonthlyStatsByYearAndChannel(yearPattern: String, channel: String): List<DailyStats>

    @Query("SELECT * FROM transactions WHERE date LIKE :datePattern AND (:channel = 'all' OR channel = :channel) ORDER BY date ASC, time ASC")
    suspend fun getTransactionsByDateAndChannel(datePattern: String, channel: String): List<TransactionRecord>

    @Query("SELECT COUNT(*) FROM transactions")
    suspend fun getCount(): Int

    @Query("SELECT COUNT(*) FROM transactions WHERE channel = :channel")
    suspend fun getCountByChannel(channel: String): Int

    @Query("SELECT DISTINCT date FROM transactions ORDER BY date DESC")
    suspend fun getDistinctDates(): List<String>

    @Query("SELECT COUNT(*) FROM transactions WHERE date = :date AND channel = :channel")
    suspend fun getCountByDateAndChannel(date: String, channel: String): Int
}

data class DailyStats(
    val date: String,
    val expense: Double,
    val income: Double
)
