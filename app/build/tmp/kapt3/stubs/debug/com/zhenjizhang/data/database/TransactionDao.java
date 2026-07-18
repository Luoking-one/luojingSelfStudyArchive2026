package com.zhenjizhang.data.database;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\bg\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0006J\u001c\u0010\u0007\u001a\u00020\u00032\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\tH\u00a7@\u00a2\u0006\u0002\u0010\nJ\u0016\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0006J\u0016\u0010\f\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0006J\u000e\u0010\r\u001a\u00020\u0003H\u00a7@\u00a2\u0006\u0002\u0010\u000eJ\u0014\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\t0\u0010H\'J\u001c\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\t0\u00102\u0006\u0010\u0012\u001a\u00020\u0013H\'J\u001c\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\t0\u00102\u0006\u0010\u0015\u001a\u00020\u0013H\'J\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u00a7@\u00a2\u0006\u0002\u0010\u000eJ\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u00a7@\u00a2\u0006\u0002\u0010\u000eJ\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0012\u001a\u00020\u0013H\u00a7@\u00a2\u0006\u0002\u0010\u001aJ\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0012\u001a\u00020\u0013H\u00a7@\u00a2\u0006\u0002\u0010\u001aJ\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u001d\u001a\u00020\u0013H\u00a7@\u00a2\u0006\u0002\u0010\u001aJ\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u001d\u001a\u00020\u0013H\u00a7@\u00a2\u0006\u0002\u0010\u001aJ \u0010\u001f\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0013H\u00a7@\u00a2\u0006\u0002\u0010 J \u0010!\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0013H\u00a7@\u00a2\u0006\u0002\u0010 J\u000e\u0010\"\u001a\u00020#H\u00a7@\u00a2\u0006\u0002\u0010\u000eJ\u000e\u0010$\u001a\u00020#H\u00a7@\u00a2\u0006\u0002\u0010\u000eJ\u0016\u0010%\u001a\u00020#2\u0006\u0010\u0012\u001a\u00020\u0013H\u00a7@\u00a2\u0006\u0002\u0010\u001aJ\u0016\u0010&\u001a\u00020#2\u0006\u0010\u0012\u001a\u00020\u0013H\u00a7@\u00a2\u0006\u0002\u0010\u001aJ\u0016\u0010\'\u001a\u00020#2\u0006\u0010\u001d\u001a\u00020\u0013H\u00a7@\u00a2\u0006\u0002\u0010\u001aJ\u0016\u0010(\u001a\u00020#2\u0006\u0010\u001d\u001a\u00020\u0013H\u00a7@\u00a2\u0006\u0002\u0010\u001aJ\u001e\u0010)\u001a\u00020#2\u0006\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0013H\u00a7@\u00a2\u0006\u0002\u0010 J\u001e\u0010*\u001a\u00020#2\u0006\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0013H\u00a7@\u00a2\u0006\u0002\u0010 J\u001c\u0010+\u001a\b\u0012\u0004\u0012\u00020,0\t2\u0006\u0010\u001d\u001a\u00020\u0013H\u00a7@\u00a2\u0006\u0002\u0010\u001aJ$\u0010-\u001a\b\u0012\u0004\u0012\u00020,0\t2\u0006\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0013H\u00a7@\u00a2\u0006\u0002\u0010 J$\u0010.\u001a\b\u0012\u0004\u0012\u00020,0\t2\u0006\u0010/\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0013H\u00a7@\u00a2\u0006\u0002\u0010 J$\u00100\u001a\b\u0012\u0004\u0012\u00020\u00050\t2\u0006\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0013H\u00a7@\u00a2\u0006\u0002\u0010 J\u000e\u00101\u001a\u00020#H\u00a7@\u00a2\u0006\u0002\u0010\u000eJ\u0016\u00102\u001a\u00020#2\u0006\u0010\u0012\u001a\u00020\u0013H\u00a7@\u00a2\u0006\u0002\u0010\u001aJ\u0014\u00103\u001a\b\u0012\u0004\u0012\u00020\u00130\tH\u00a7@\u00a2\u0006\u0002\u0010\u000eJ\u001e\u00104\u001a\u00020#2\u0006\u00105\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0013H\u00a7@\u00a2\u0006\u0002\u0010 \u00a8\u00066\u00c0\u0006\u0003"}, d2 = {"Lcom/zhenjizhang/data/database/TransactionDao;", "", "insert", "", "record", "Lcom/zhenjizhang/data/model/TransactionRecord;", "(Lcom/zhenjizhang/data/model/TransactionRecord;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertAll", "records", "", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "update", "delete", "deleteAll", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAllTransactions", "Lkotlinx/coroutines/flow/Flow;", "getTransactionsByChannel", "channel", "", "getTransactionsByDate", "datePattern", "getTotalExpense", "", "getTotalIncome", "getTotalExpenseByChannel", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTotalIncomeByChannel", "getTotalExpenseByMonth", "monthPattern", "getTotalIncomeByMonth", "getTotalExpenseByMonthAndChannel", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTotalIncomeByMonthAndChannel", "getExpenseCount", "", "getIncomeCount", "getExpenseCountByChannel", "getIncomeCountByChannel", "getExpenseCountByMonth", "getIncomeCountByMonth", "getExpenseCountByMonthAndChannel", "getIncomeCountByMonthAndChannel", "getDailyStatsByMonth", "Lcom/zhenjizhang/data/database/DailyStats;", "getDailyStatsByMonthAndChannel", "getMonthlyStatsByYearAndChannel", "yearPattern", "getTransactionsByDateAndChannel", "getCount", "getCountByChannel", "getDistinctDates", "getCountByDateAndChannel", "date", "app_debug"})
@androidx.room.Dao()
public abstract interface TransactionDao {
    
    @androidx.room.Insert()
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object insert(@org.jetbrains.annotations.NotNull()
    com.zhenjizhang.data.model.TransactionRecord record, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Insert()
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object insertAll(@org.jetbrains.annotations.NotNull()
    java.util.List<com.zhenjizhang.data.model.TransactionRecord> records, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Update()
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object update(@org.jetbrains.annotations.NotNull()
    com.zhenjizhang.data.model.TransactionRecord record, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Delete()
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object delete(@org.jetbrains.annotations.NotNull()
    com.zhenjizhang.data.model.TransactionRecord record, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Query(value = "DELETE FROM transactions")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object deleteAll(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Query(value = "SELECT * FROM transactions ORDER BY date DESC, time DESC")
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<com.zhenjizhang.data.model.TransactionRecord>> getAllTransactions();
    
    @androidx.room.Query(value = "SELECT * FROM transactions WHERE channel = :channel ORDER BY date DESC, time DESC")
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<com.zhenjizhang.data.model.TransactionRecord>> getTransactionsByChannel(@org.jetbrains.annotations.NotNull()
    java.lang.String channel);
    
    @androidx.room.Query(value = "SELECT * FROM transactions WHERE date LIKE :datePattern ORDER BY date DESC, time DESC")
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<com.zhenjizhang.data.model.TransactionRecord>> getTransactionsByDate(@org.jetbrains.annotations.NotNull()
    java.lang.String datePattern);
    
    @androidx.room.Query(value = "SELECT SUM(amount) FROM transactions WHERE transactionType = \'\u652f\u51fa\'")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getTotalExpense(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Double> $completion);
    
    @androidx.room.Query(value = "SELECT SUM(amount) FROM transactions WHERE transactionType = \'\u6536\u5165\'")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getTotalIncome(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Double> $completion);
    
    @androidx.room.Query(value = "SELECT SUM(amount) FROM transactions WHERE transactionType = \'\u652f\u51fa\' AND channel = :channel")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getTotalExpenseByChannel(@org.jetbrains.annotations.NotNull()
    java.lang.String channel, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Double> $completion);
    
    @androidx.room.Query(value = "SELECT SUM(amount) FROM transactions WHERE transactionType = \'\u6536\u5165\' AND channel = :channel")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getTotalIncomeByChannel(@org.jetbrains.annotations.NotNull()
    java.lang.String channel, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Double> $completion);
    
    @androidx.room.Query(value = "SELECT SUM(amount) FROM transactions WHERE transactionType = \'\u652f\u51fa\' AND date LIKE :monthPattern")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getTotalExpenseByMonth(@org.jetbrains.annotations.NotNull()
    java.lang.String monthPattern, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Double> $completion);
    
    @androidx.room.Query(value = "SELECT SUM(amount) FROM transactions WHERE transactionType = \'\u6536\u5165\' AND date LIKE :monthPattern")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getTotalIncomeByMonth(@org.jetbrains.annotations.NotNull()
    java.lang.String monthPattern, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Double> $completion);
    
    @androidx.room.Query(value = "SELECT SUM(amount) FROM transactions WHERE transactionType = \'\u652f\u51fa\' AND date LIKE :monthPattern AND channel = :channel")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getTotalExpenseByMonthAndChannel(@org.jetbrains.annotations.NotNull()
    java.lang.String monthPattern, @org.jetbrains.annotations.NotNull()
    java.lang.String channel, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Double> $completion);
    
    @androidx.room.Query(value = "SELECT SUM(amount) FROM transactions WHERE transactionType = \'\u6536\u5165\' AND date LIKE :monthPattern AND channel = :channel")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getTotalIncomeByMonthAndChannel(@org.jetbrains.annotations.NotNull()
    java.lang.String monthPattern, @org.jetbrains.annotations.NotNull()
    java.lang.String channel, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Double> $completion);
    
    @androidx.room.Query(value = "SELECT COUNT(*) FROM transactions WHERE transactionType = \'\u652f\u51fa\'")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getExpenseCount(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Integer> $completion);
    
    @androidx.room.Query(value = "SELECT COUNT(*) FROM transactions WHERE transactionType = \'\u6536\u5165\'")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getIncomeCount(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Integer> $completion);
    
    @androidx.room.Query(value = "SELECT COUNT(*) FROM transactions WHERE transactionType = \'\u652f\u51fa\' AND channel = :channel")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getExpenseCountByChannel(@org.jetbrains.annotations.NotNull()
    java.lang.String channel, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Integer> $completion);
    
    @androidx.room.Query(value = "SELECT COUNT(*) FROM transactions WHERE transactionType = \'\u6536\u5165\' AND channel = :channel")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getIncomeCountByChannel(@org.jetbrains.annotations.NotNull()
    java.lang.String channel, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Integer> $completion);
    
    @androidx.room.Query(value = "SELECT COUNT(*) FROM transactions WHERE transactionType = \'\u652f\u51fa\' AND date LIKE :monthPattern")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getExpenseCountByMonth(@org.jetbrains.annotations.NotNull()
    java.lang.String monthPattern, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Integer> $completion);
    
    @androidx.room.Query(value = "SELECT COUNT(*) FROM transactions WHERE transactionType = \'\u6536\u5165\' AND date LIKE :monthPattern")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getIncomeCountByMonth(@org.jetbrains.annotations.NotNull()
    java.lang.String monthPattern, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Integer> $completion);
    
    @androidx.room.Query(value = "SELECT COUNT(*) FROM transactions WHERE transactionType = \'\u652f\u51fa\' AND date LIKE :monthPattern AND channel = :channel")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getExpenseCountByMonthAndChannel(@org.jetbrains.annotations.NotNull()
    java.lang.String monthPattern, @org.jetbrains.annotations.NotNull()
    java.lang.String channel, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Integer> $completion);
    
    @androidx.room.Query(value = "SELECT COUNT(*) FROM transactions WHERE transactionType = \'\u6536\u5165\' AND date LIKE :monthPattern AND channel = :channel")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getIncomeCountByMonthAndChannel(@org.jetbrains.annotations.NotNull()
    java.lang.String monthPattern, @org.jetbrains.annotations.NotNull()
    java.lang.String channel, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Integer> $completion);
    
    @androidx.room.Query(value = "SELECT date, SUM(CASE WHEN transactionType = \'\u652f\u51fa\' THEN amount ELSE 0 END) as expense, SUM(CASE WHEN transactionType = \'\u6536\u5165\' THEN amount ELSE 0 END) as income FROM transactions WHERE date LIKE :monthPattern GROUP BY date ORDER BY date")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getDailyStatsByMonth(@org.jetbrains.annotations.NotNull()
    java.lang.String monthPattern, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<com.zhenjizhang.data.database.DailyStats>> $completion);
    
    @androidx.room.Query(value = "SELECT date, SUM(CASE WHEN transactionType = \'\u652f\u51fa\' THEN amount ELSE 0 END) as expense, SUM(CASE WHEN transactionType = \'\u6536\u5165\' THEN amount ELSE 0 END) as income FROM transactions WHERE date LIKE :monthPattern AND (:channel = \'all\' OR channel = :channel) GROUP BY date ORDER BY date")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getDailyStatsByMonthAndChannel(@org.jetbrains.annotations.NotNull()
    java.lang.String monthPattern, @org.jetbrains.annotations.NotNull()
    java.lang.String channel, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<com.zhenjizhang.data.database.DailyStats>> $completion);
    
    @androidx.room.Query(value = "SELECT substr(date, 1, 7) as date, SUM(CASE WHEN transactionType = \'\u652f\u51fa\' THEN amount ELSE 0 END) as expense, SUM(CASE WHEN transactionType = \'\u6536\u5165\' THEN amount ELSE 0 END) as income FROM transactions WHERE date LIKE :yearPattern AND (:channel = \'all\' OR channel = :channel) GROUP BY substr(date, 1, 7) ORDER BY date")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getMonthlyStatsByYearAndChannel(@org.jetbrains.annotations.NotNull()
    java.lang.String yearPattern, @org.jetbrains.annotations.NotNull()
    java.lang.String channel, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<com.zhenjizhang.data.database.DailyStats>> $completion);
    
    @androidx.room.Query(value = "SELECT * FROM transactions WHERE date LIKE :datePattern AND (:channel = \'all\' OR channel = :channel) ORDER BY date ASC, time ASC")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getTransactionsByDateAndChannel(@org.jetbrains.annotations.NotNull()
    java.lang.String datePattern, @org.jetbrains.annotations.NotNull()
    java.lang.String channel, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<com.zhenjizhang.data.model.TransactionRecord>> $completion);
    
    @androidx.room.Query(value = "SELECT COUNT(*) FROM transactions")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getCount(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Integer> $completion);
    
    @androidx.room.Query(value = "SELECT COUNT(*) FROM transactions WHERE channel = :channel")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getCountByChannel(@org.jetbrains.annotations.NotNull()
    java.lang.String channel, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Integer> $completion);
    
    @androidx.room.Query(value = "SELECT DISTINCT date FROM transactions ORDER BY date DESC")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getDistinctDates(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<java.lang.String>> $completion);
    
    @androidx.room.Query(value = "SELECT COUNT(*) FROM transactions WHERE date = :date AND channel = :channel")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getCountByDateAndChannel(@org.jetbrains.annotations.NotNull()
    java.lang.String date, @org.jetbrains.annotations.NotNull()
    java.lang.String channel, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Integer> $completion);
}