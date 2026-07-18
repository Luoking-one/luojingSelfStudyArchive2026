package com.zhenjizhang.data.database;

import androidx.annotation.NonNull;
import androidx.room.EntityDeleteOrUpdateAdapter;
import androidx.room.EntityInsertAdapter;
import androidx.room.RoomDatabase;
import androidx.room.coroutines.FlowUtil;
import androidx.room.util.DBUtil;
import androidx.room.util.SQLiteStatementUtil;
import androidx.sqlite.SQLiteStatement;
import com.zhenjizhang.data.model.TransactionRecord;
import java.lang.Class;
import java.lang.Double;
import java.lang.Integer;
import java.lang.NullPointerException;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import javax.annotation.processing.Generated;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation", "removal"})
public final class TransactionDao_Impl implements TransactionDao {
  private final RoomDatabase __db;

  private final EntityInsertAdapter<TransactionRecord> __insertAdapterOfTransactionRecord;

  private final EntityDeleteOrUpdateAdapter<TransactionRecord> __deleteAdapterOfTransactionRecord;

  private final EntityDeleteOrUpdateAdapter<TransactionRecord> __updateAdapterOfTransactionRecord;

  public TransactionDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertAdapterOfTransactionRecord = new EntityInsertAdapter<TransactionRecord>() {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR ABORT INTO `transactions` (`id`,`channel`,`transactionType`,`category`,`amount`,`date`,`time`,`description`,`merchant`,`status`) VALUES (?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SQLiteStatement statement,
          @NonNull final TransactionRecord entity) {
        if (entity.getId() == null) {
          statement.bindNull(1);
        } else {
          statement.bindText(1, entity.getId());
        }
        if (entity.getChannel() == null) {
          statement.bindNull(2);
        } else {
          statement.bindText(2, entity.getChannel());
        }
        if (entity.getTransactionType() == null) {
          statement.bindNull(3);
        } else {
          statement.bindText(3, entity.getTransactionType());
        }
        if (entity.getCategory() == null) {
          statement.bindNull(4);
        } else {
          statement.bindText(4, entity.getCategory());
        }
        statement.bindDouble(5, entity.getAmount());
        if (entity.getDate() == null) {
          statement.bindNull(6);
        } else {
          statement.bindText(6, entity.getDate());
        }
        if (entity.getTime() == null) {
          statement.bindNull(7);
        } else {
          statement.bindText(7, entity.getTime());
        }
        if (entity.getDescription() == null) {
          statement.bindNull(8);
        } else {
          statement.bindText(8, entity.getDescription());
        }
        if (entity.getMerchant() == null) {
          statement.bindNull(9);
        } else {
          statement.bindText(9, entity.getMerchant());
        }
        if (entity.getStatus() == null) {
          statement.bindNull(10);
        } else {
          statement.bindText(10, entity.getStatus());
        }
      }
    };
    this.__deleteAdapterOfTransactionRecord = new EntityDeleteOrUpdateAdapter<TransactionRecord>() {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `transactions` WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SQLiteStatement statement,
          @NonNull final TransactionRecord entity) {
        if (entity.getId() == null) {
          statement.bindNull(1);
        } else {
          statement.bindText(1, entity.getId());
        }
      }
    };
    this.__updateAdapterOfTransactionRecord = new EntityDeleteOrUpdateAdapter<TransactionRecord>() {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `transactions` SET `id` = ?,`channel` = ?,`transactionType` = ?,`category` = ?,`amount` = ?,`date` = ?,`time` = ?,`description` = ?,`merchant` = ?,`status` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SQLiteStatement statement,
          @NonNull final TransactionRecord entity) {
        if (entity.getId() == null) {
          statement.bindNull(1);
        } else {
          statement.bindText(1, entity.getId());
        }
        if (entity.getChannel() == null) {
          statement.bindNull(2);
        } else {
          statement.bindText(2, entity.getChannel());
        }
        if (entity.getTransactionType() == null) {
          statement.bindNull(3);
        } else {
          statement.bindText(3, entity.getTransactionType());
        }
        if (entity.getCategory() == null) {
          statement.bindNull(4);
        } else {
          statement.bindText(4, entity.getCategory());
        }
        statement.bindDouble(5, entity.getAmount());
        if (entity.getDate() == null) {
          statement.bindNull(6);
        } else {
          statement.bindText(6, entity.getDate());
        }
        if (entity.getTime() == null) {
          statement.bindNull(7);
        } else {
          statement.bindText(7, entity.getTime());
        }
        if (entity.getDescription() == null) {
          statement.bindNull(8);
        } else {
          statement.bindText(8, entity.getDescription());
        }
        if (entity.getMerchant() == null) {
          statement.bindNull(9);
        } else {
          statement.bindText(9, entity.getMerchant());
        }
        if (entity.getStatus() == null) {
          statement.bindNull(10);
        } else {
          statement.bindText(10, entity.getStatus());
        }
        if (entity.getId() == null) {
          statement.bindNull(11);
        } else {
          statement.bindText(11, entity.getId());
        }
      }
    };
  }

  @Override
  public Object insert(final TransactionRecord record,
      final Continuation<? super Unit> $completion) {
    if (record == null) throw new NullPointerException();
    return DBUtil.performSuspending(__db, false, true, (_connection) -> {
      __insertAdapterOfTransactionRecord.insert(_connection, record);
      return Unit.INSTANCE;
    }, $completion);
  }

  @Override
  public Object insertAll(final List<TransactionRecord> records,
      final Continuation<? super Unit> $completion) {
    if (records == null) throw new NullPointerException();
    return DBUtil.performSuspending(__db, false, true, (_connection) -> {
      __insertAdapterOfTransactionRecord.insert(_connection, records);
      return Unit.INSTANCE;
    }, $completion);
  }

  @Override
  public Object delete(final TransactionRecord record,
      final Continuation<? super Unit> $completion) {
    if (record == null) throw new NullPointerException();
    return DBUtil.performSuspending(__db, false, true, (_connection) -> {
      __deleteAdapterOfTransactionRecord.handle(_connection, record);
      return Unit.INSTANCE;
    }, $completion);
  }

  @Override
  public Object update(final TransactionRecord record,
      final Continuation<? super Unit> $completion) {
    if (record == null) throw new NullPointerException();
    return DBUtil.performSuspending(__db, false, true, (_connection) -> {
      __updateAdapterOfTransactionRecord.handle(_connection, record);
      return Unit.INSTANCE;
    }, $completion);
  }

  @Override
  public Flow<List<TransactionRecord>> getAllTransactions() {
    final String _sql = "SELECT * FROM transactions ORDER BY date DESC, time DESC";
    return FlowUtil.createFlow(__db, false, new String[] {"transactions"}, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        final int _columnIndexOfId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "id");
        final int _columnIndexOfChannel = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "channel");
        final int _columnIndexOfTransactionType = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "transactionType");
        final int _columnIndexOfCategory = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "category");
        final int _columnIndexOfAmount = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "amount");
        final int _columnIndexOfDate = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "date");
        final int _columnIndexOfTime = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "time");
        final int _columnIndexOfDescription = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "description");
        final int _columnIndexOfMerchant = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "merchant");
        final int _columnIndexOfStatus = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "status");
        final List<TransactionRecord> _result = new ArrayList<TransactionRecord>();
        while (_stmt.step()) {
          final TransactionRecord _item;
          final String _tmpId;
          if (_stmt.isNull(_columnIndexOfId)) {
            _tmpId = null;
          } else {
            _tmpId = _stmt.getText(_columnIndexOfId);
          }
          final String _tmpChannel;
          if (_stmt.isNull(_columnIndexOfChannel)) {
            _tmpChannel = null;
          } else {
            _tmpChannel = _stmt.getText(_columnIndexOfChannel);
          }
          final String _tmpTransactionType;
          if (_stmt.isNull(_columnIndexOfTransactionType)) {
            _tmpTransactionType = null;
          } else {
            _tmpTransactionType = _stmt.getText(_columnIndexOfTransactionType);
          }
          final String _tmpCategory;
          if (_stmt.isNull(_columnIndexOfCategory)) {
            _tmpCategory = null;
          } else {
            _tmpCategory = _stmt.getText(_columnIndexOfCategory);
          }
          final double _tmpAmount;
          _tmpAmount = _stmt.getDouble(_columnIndexOfAmount);
          final String _tmpDate;
          if (_stmt.isNull(_columnIndexOfDate)) {
            _tmpDate = null;
          } else {
            _tmpDate = _stmt.getText(_columnIndexOfDate);
          }
          final String _tmpTime;
          if (_stmt.isNull(_columnIndexOfTime)) {
            _tmpTime = null;
          } else {
            _tmpTime = _stmt.getText(_columnIndexOfTime);
          }
          final String _tmpDescription;
          if (_stmt.isNull(_columnIndexOfDescription)) {
            _tmpDescription = null;
          } else {
            _tmpDescription = _stmt.getText(_columnIndexOfDescription);
          }
          final String _tmpMerchant;
          if (_stmt.isNull(_columnIndexOfMerchant)) {
            _tmpMerchant = null;
          } else {
            _tmpMerchant = _stmt.getText(_columnIndexOfMerchant);
          }
          final String _tmpStatus;
          if (_stmt.isNull(_columnIndexOfStatus)) {
            _tmpStatus = null;
          } else {
            _tmpStatus = _stmt.getText(_columnIndexOfStatus);
          }
          _item = new TransactionRecord(_tmpId,_tmpChannel,_tmpTransactionType,_tmpCategory,_tmpAmount,_tmpDate,_tmpTime,_tmpDescription,_tmpMerchant,_tmpStatus);
          _result.add(_item);
        }
        return _result;
      } finally {
        _stmt.close();
      }
    });
  }

  @Override
  public Flow<List<TransactionRecord>> getTransactionsByChannel(final String channel) {
    final String _sql = "SELECT * FROM transactions WHERE channel = ? ORDER BY date DESC, time DESC";
    return FlowUtil.createFlow(__db, false, new String[] {"transactions"}, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        int _argIndex = 1;
        if (channel == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindText(_argIndex, channel);
        }
        final int _columnIndexOfId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "id");
        final int _columnIndexOfChannel = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "channel");
        final int _columnIndexOfTransactionType = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "transactionType");
        final int _columnIndexOfCategory = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "category");
        final int _columnIndexOfAmount = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "amount");
        final int _columnIndexOfDate = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "date");
        final int _columnIndexOfTime = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "time");
        final int _columnIndexOfDescription = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "description");
        final int _columnIndexOfMerchant = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "merchant");
        final int _columnIndexOfStatus = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "status");
        final List<TransactionRecord> _result = new ArrayList<TransactionRecord>();
        while (_stmt.step()) {
          final TransactionRecord _item;
          final String _tmpId;
          if (_stmt.isNull(_columnIndexOfId)) {
            _tmpId = null;
          } else {
            _tmpId = _stmt.getText(_columnIndexOfId);
          }
          final String _tmpChannel;
          if (_stmt.isNull(_columnIndexOfChannel)) {
            _tmpChannel = null;
          } else {
            _tmpChannel = _stmt.getText(_columnIndexOfChannel);
          }
          final String _tmpTransactionType;
          if (_stmt.isNull(_columnIndexOfTransactionType)) {
            _tmpTransactionType = null;
          } else {
            _tmpTransactionType = _stmt.getText(_columnIndexOfTransactionType);
          }
          final String _tmpCategory;
          if (_stmt.isNull(_columnIndexOfCategory)) {
            _tmpCategory = null;
          } else {
            _tmpCategory = _stmt.getText(_columnIndexOfCategory);
          }
          final double _tmpAmount;
          _tmpAmount = _stmt.getDouble(_columnIndexOfAmount);
          final String _tmpDate;
          if (_stmt.isNull(_columnIndexOfDate)) {
            _tmpDate = null;
          } else {
            _tmpDate = _stmt.getText(_columnIndexOfDate);
          }
          final String _tmpTime;
          if (_stmt.isNull(_columnIndexOfTime)) {
            _tmpTime = null;
          } else {
            _tmpTime = _stmt.getText(_columnIndexOfTime);
          }
          final String _tmpDescription;
          if (_stmt.isNull(_columnIndexOfDescription)) {
            _tmpDescription = null;
          } else {
            _tmpDescription = _stmt.getText(_columnIndexOfDescription);
          }
          final String _tmpMerchant;
          if (_stmt.isNull(_columnIndexOfMerchant)) {
            _tmpMerchant = null;
          } else {
            _tmpMerchant = _stmt.getText(_columnIndexOfMerchant);
          }
          final String _tmpStatus;
          if (_stmt.isNull(_columnIndexOfStatus)) {
            _tmpStatus = null;
          } else {
            _tmpStatus = _stmt.getText(_columnIndexOfStatus);
          }
          _item = new TransactionRecord(_tmpId,_tmpChannel,_tmpTransactionType,_tmpCategory,_tmpAmount,_tmpDate,_tmpTime,_tmpDescription,_tmpMerchant,_tmpStatus);
          _result.add(_item);
        }
        return _result;
      } finally {
        _stmt.close();
      }
    });
  }

  @Override
  public Flow<List<TransactionRecord>> getTransactionsByDate(final String datePattern) {
    final String _sql = "SELECT * FROM transactions WHERE date LIKE ? ORDER BY date DESC, time DESC";
    return FlowUtil.createFlow(__db, false, new String[] {"transactions"}, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        int _argIndex = 1;
        if (datePattern == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindText(_argIndex, datePattern);
        }
        final int _columnIndexOfId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "id");
        final int _columnIndexOfChannel = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "channel");
        final int _columnIndexOfTransactionType = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "transactionType");
        final int _columnIndexOfCategory = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "category");
        final int _columnIndexOfAmount = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "amount");
        final int _columnIndexOfDate = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "date");
        final int _columnIndexOfTime = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "time");
        final int _columnIndexOfDescription = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "description");
        final int _columnIndexOfMerchant = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "merchant");
        final int _columnIndexOfStatus = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "status");
        final List<TransactionRecord> _result = new ArrayList<TransactionRecord>();
        while (_stmt.step()) {
          final TransactionRecord _item;
          final String _tmpId;
          if (_stmt.isNull(_columnIndexOfId)) {
            _tmpId = null;
          } else {
            _tmpId = _stmt.getText(_columnIndexOfId);
          }
          final String _tmpChannel;
          if (_stmt.isNull(_columnIndexOfChannel)) {
            _tmpChannel = null;
          } else {
            _tmpChannel = _stmt.getText(_columnIndexOfChannel);
          }
          final String _tmpTransactionType;
          if (_stmt.isNull(_columnIndexOfTransactionType)) {
            _tmpTransactionType = null;
          } else {
            _tmpTransactionType = _stmt.getText(_columnIndexOfTransactionType);
          }
          final String _tmpCategory;
          if (_stmt.isNull(_columnIndexOfCategory)) {
            _tmpCategory = null;
          } else {
            _tmpCategory = _stmt.getText(_columnIndexOfCategory);
          }
          final double _tmpAmount;
          _tmpAmount = _stmt.getDouble(_columnIndexOfAmount);
          final String _tmpDate;
          if (_stmt.isNull(_columnIndexOfDate)) {
            _tmpDate = null;
          } else {
            _tmpDate = _stmt.getText(_columnIndexOfDate);
          }
          final String _tmpTime;
          if (_stmt.isNull(_columnIndexOfTime)) {
            _tmpTime = null;
          } else {
            _tmpTime = _stmt.getText(_columnIndexOfTime);
          }
          final String _tmpDescription;
          if (_stmt.isNull(_columnIndexOfDescription)) {
            _tmpDescription = null;
          } else {
            _tmpDescription = _stmt.getText(_columnIndexOfDescription);
          }
          final String _tmpMerchant;
          if (_stmt.isNull(_columnIndexOfMerchant)) {
            _tmpMerchant = null;
          } else {
            _tmpMerchant = _stmt.getText(_columnIndexOfMerchant);
          }
          final String _tmpStatus;
          if (_stmt.isNull(_columnIndexOfStatus)) {
            _tmpStatus = null;
          } else {
            _tmpStatus = _stmt.getText(_columnIndexOfStatus);
          }
          _item = new TransactionRecord(_tmpId,_tmpChannel,_tmpTransactionType,_tmpCategory,_tmpAmount,_tmpDate,_tmpTime,_tmpDescription,_tmpMerchant,_tmpStatus);
          _result.add(_item);
        }
        return _result;
      } finally {
        _stmt.close();
      }
    });
  }

  @Override
  public Object getTotalExpense(final Continuation<? super Double> $completion) {
    final String _sql = "SELECT SUM(amount) FROM transactions WHERE transactionType = '支出'";
    return DBUtil.performSuspending(__db, true, false, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        final Double _result;
        if (_stmt.step()) {
          final Double _tmp;
          if (_stmt.isNull(0)) {
            _tmp = null;
          } else {
            _tmp = _stmt.getDouble(0);
          }
          _result = _tmp;
        } else {
          _result = null;
        }
        return _result;
      } finally {
        _stmt.close();
      }
    }, $completion);
  }

  @Override
  public Object getTotalIncome(final Continuation<? super Double> $completion) {
    final String _sql = "SELECT SUM(amount) FROM transactions WHERE transactionType = '收入'";
    return DBUtil.performSuspending(__db, true, false, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        final Double _result;
        if (_stmt.step()) {
          final Double _tmp;
          if (_stmt.isNull(0)) {
            _tmp = null;
          } else {
            _tmp = _stmt.getDouble(0);
          }
          _result = _tmp;
        } else {
          _result = null;
        }
        return _result;
      } finally {
        _stmt.close();
      }
    }, $completion);
  }

  @Override
  public Object getTotalExpenseByChannel(final String channel,
      final Continuation<? super Double> $completion) {
    final String _sql = "SELECT SUM(amount) FROM transactions WHERE transactionType = '支出' AND channel = ?";
    return DBUtil.performSuspending(__db, true, false, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        int _argIndex = 1;
        if (channel == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindText(_argIndex, channel);
        }
        final Double _result;
        if (_stmt.step()) {
          final Double _tmp;
          if (_stmt.isNull(0)) {
            _tmp = null;
          } else {
            _tmp = _stmt.getDouble(0);
          }
          _result = _tmp;
        } else {
          _result = null;
        }
        return _result;
      } finally {
        _stmt.close();
      }
    }, $completion);
  }

  @Override
  public Object getTotalIncomeByChannel(final String channel,
      final Continuation<? super Double> $completion) {
    final String _sql = "SELECT SUM(amount) FROM transactions WHERE transactionType = '收入' AND channel = ?";
    return DBUtil.performSuspending(__db, true, false, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        int _argIndex = 1;
        if (channel == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindText(_argIndex, channel);
        }
        final Double _result;
        if (_stmt.step()) {
          final Double _tmp;
          if (_stmt.isNull(0)) {
            _tmp = null;
          } else {
            _tmp = _stmt.getDouble(0);
          }
          _result = _tmp;
        } else {
          _result = null;
        }
        return _result;
      } finally {
        _stmt.close();
      }
    }, $completion);
  }

  @Override
  public Object getTotalExpenseByMonth(final String monthPattern,
      final Continuation<? super Double> $completion) {
    final String _sql = "SELECT SUM(amount) FROM transactions WHERE transactionType = '支出' AND date LIKE ?";
    return DBUtil.performSuspending(__db, true, false, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        int _argIndex = 1;
        if (monthPattern == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindText(_argIndex, monthPattern);
        }
        final Double _result;
        if (_stmt.step()) {
          final Double _tmp;
          if (_stmt.isNull(0)) {
            _tmp = null;
          } else {
            _tmp = _stmt.getDouble(0);
          }
          _result = _tmp;
        } else {
          _result = null;
        }
        return _result;
      } finally {
        _stmt.close();
      }
    }, $completion);
  }

  @Override
  public Object getTotalIncomeByMonth(final String monthPattern,
      final Continuation<? super Double> $completion) {
    final String _sql = "SELECT SUM(amount) FROM transactions WHERE transactionType = '收入' AND date LIKE ?";
    return DBUtil.performSuspending(__db, true, false, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        int _argIndex = 1;
        if (monthPattern == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindText(_argIndex, monthPattern);
        }
        final Double _result;
        if (_stmt.step()) {
          final Double _tmp;
          if (_stmt.isNull(0)) {
            _tmp = null;
          } else {
            _tmp = _stmt.getDouble(0);
          }
          _result = _tmp;
        } else {
          _result = null;
        }
        return _result;
      } finally {
        _stmt.close();
      }
    }, $completion);
  }

  @Override
  public Object getTotalExpenseByMonthAndChannel(final String monthPattern, final String channel,
      final Continuation<? super Double> $completion) {
    final String _sql = "SELECT SUM(amount) FROM transactions WHERE transactionType = '支出' AND date LIKE ? AND channel = ?";
    return DBUtil.performSuspending(__db, true, false, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        int _argIndex = 1;
        if (monthPattern == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindText(_argIndex, monthPattern);
        }
        _argIndex = 2;
        if (channel == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindText(_argIndex, channel);
        }
        final Double _result;
        if (_stmt.step()) {
          final Double _tmp;
          if (_stmt.isNull(0)) {
            _tmp = null;
          } else {
            _tmp = _stmt.getDouble(0);
          }
          _result = _tmp;
        } else {
          _result = null;
        }
        return _result;
      } finally {
        _stmt.close();
      }
    }, $completion);
  }

  @Override
  public Object getTotalIncomeByMonthAndChannel(final String monthPattern, final String channel,
      final Continuation<? super Double> $completion) {
    final String _sql = "SELECT SUM(amount) FROM transactions WHERE transactionType = '收入' AND date LIKE ? AND channel = ?";
    return DBUtil.performSuspending(__db, true, false, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        int _argIndex = 1;
        if (monthPattern == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindText(_argIndex, monthPattern);
        }
        _argIndex = 2;
        if (channel == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindText(_argIndex, channel);
        }
        final Double _result;
        if (_stmt.step()) {
          final Double _tmp;
          if (_stmt.isNull(0)) {
            _tmp = null;
          } else {
            _tmp = _stmt.getDouble(0);
          }
          _result = _tmp;
        } else {
          _result = null;
        }
        return _result;
      } finally {
        _stmt.close();
      }
    }, $completion);
  }

  @Override
  public Object getExpenseCount(final Continuation<? super Integer> $completion) {
    final String _sql = "SELECT COUNT(*) FROM transactions WHERE transactionType = '支出'";
    return DBUtil.performSuspending(__db, true, false, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        final Integer _result;
        if (_stmt.step()) {
          final Integer _tmp;
          if (_stmt.isNull(0)) {
            _tmp = null;
          } else {
            _tmp = (int) (_stmt.getLong(0));
          }
          _result = _tmp;
        } else {
          _result = null;
        }
        return _result;
      } finally {
        _stmt.close();
      }
    }, $completion);
  }

  @Override
  public Object getIncomeCount(final Continuation<? super Integer> $completion) {
    final String _sql = "SELECT COUNT(*) FROM transactions WHERE transactionType = '收入'";
    return DBUtil.performSuspending(__db, true, false, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        final Integer _result;
        if (_stmt.step()) {
          final Integer _tmp;
          if (_stmt.isNull(0)) {
            _tmp = null;
          } else {
            _tmp = (int) (_stmt.getLong(0));
          }
          _result = _tmp;
        } else {
          _result = null;
        }
        return _result;
      } finally {
        _stmt.close();
      }
    }, $completion);
  }

  @Override
  public Object getExpenseCountByChannel(final String channel,
      final Continuation<? super Integer> $completion) {
    final String _sql = "SELECT COUNT(*) FROM transactions WHERE transactionType = '支出' AND channel = ?";
    return DBUtil.performSuspending(__db, true, false, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        int _argIndex = 1;
        if (channel == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindText(_argIndex, channel);
        }
        final Integer _result;
        if (_stmt.step()) {
          final Integer _tmp;
          if (_stmt.isNull(0)) {
            _tmp = null;
          } else {
            _tmp = (int) (_stmt.getLong(0));
          }
          _result = _tmp;
        } else {
          _result = null;
        }
        return _result;
      } finally {
        _stmt.close();
      }
    }, $completion);
  }

  @Override
  public Object getIncomeCountByChannel(final String channel,
      final Continuation<? super Integer> $completion) {
    final String _sql = "SELECT COUNT(*) FROM transactions WHERE transactionType = '收入' AND channel = ?";
    return DBUtil.performSuspending(__db, true, false, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        int _argIndex = 1;
        if (channel == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindText(_argIndex, channel);
        }
        final Integer _result;
        if (_stmt.step()) {
          final Integer _tmp;
          if (_stmt.isNull(0)) {
            _tmp = null;
          } else {
            _tmp = (int) (_stmt.getLong(0));
          }
          _result = _tmp;
        } else {
          _result = null;
        }
        return _result;
      } finally {
        _stmt.close();
      }
    }, $completion);
  }

  @Override
  public Object getExpenseCountByMonth(final String monthPattern,
      final Continuation<? super Integer> $completion) {
    final String _sql = "SELECT COUNT(*) FROM transactions WHERE transactionType = '支出' AND date LIKE ?";
    return DBUtil.performSuspending(__db, true, false, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        int _argIndex = 1;
        if (monthPattern == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindText(_argIndex, monthPattern);
        }
        final Integer _result;
        if (_stmt.step()) {
          final Integer _tmp;
          if (_stmt.isNull(0)) {
            _tmp = null;
          } else {
            _tmp = (int) (_stmt.getLong(0));
          }
          _result = _tmp;
        } else {
          _result = null;
        }
        return _result;
      } finally {
        _stmt.close();
      }
    }, $completion);
  }

  @Override
  public Object getIncomeCountByMonth(final String monthPattern,
      final Continuation<? super Integer> $completion) {
    final String _sql = "SELECT COUNT(*) FROM transactions WHERE transactionType = '收入' AND date LIKE ?";
    return DBUtil.performSuspending(__db, true, false, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        int _argIndex = 1;
        if (monthPattern == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindText(_argIndex, monthPattern);
        }
        final Integer _result;
        if (_stmt.step()) {
          final Integer _tmp;
          if (_stmt.isNull(0)) {
            _tmp = null;
          } else {
            _tmp = (int) (_stmt.getLong(0));
          }
          _result = _tmp;
        } else {
          _result = null;
        }
        return _result;
      } finally {
        _stmt.close();
      }
    }, $completion);
  }

  @Override
  public Object getExpenseCountByMonthAndChannel(final String monthPattern, final String channel,
      final Continuation<? super Integer> $completion) {
    final String _sql = "SELECT COUNT(*) FROM transactions WHERE transactionType = '支出' AND date LIKE ? AND channel = ?";
    return DBUtil.performSuspending(__db, true, false, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        int _argIndex = 1;
        if (monthPattern == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindText(_argIndex, monthPattern);
        }
        _argIndex = 2;
        if (channel == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindText(_argIndex, channel);
        }
        final Integer _result;
        if (_stmt.step()) {
          final Integer _tmp;
          if (_stmt.isNull(0)) {
            _tmp = null;
          } else {
            _tmp = (int) (_stmt.getLong(0));
          }
          _result = _tmp;
        } else {
          _result = null;
        }
        return _result;
      } finally {
        _stmt.close();
      }
    }, $completion);
  }

  @Override
  public Object getIncomeCountByMonthAndChannel(final String monthPattern, final String channel,
      final Continuation<? super Integer> $completion) {
    final String _sql = "SELECT COUNT(*) FROM transactions WHERE transactionType = '收入' AND date LIKE ? AND channel = ?";
    return DBUtil.performSuspending(__db, true, false, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        int _argIndex = 1;
        if (monthPattern == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindText(_argIndex, monthPattern);
        }
        _argIndex = 2;
        if (channel == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindText(_argIndex, channel);
        }
        final Integer _result;
        if (_stmt.step()) {
          final Integer _tmp;
          if (_stmt.isNull(0)) {
            _tmp = null;
          } else {
            _tmp = (int) (_stmt.getLong(0));
          }
          _result = _tmp;
        } else {
          _result = null;
        }
        return _result;
      } finally {
        _stmt.close();
      }
    }, $completion);
  }

  @Override
  public Object getDailyStatsByMonth(final String monthPattern,
      final Continuation<? super List<DailyStats>> $completion) {
    final String _sql = "SELECT date, SUM(CASE WHEN transactionType = '支出' THEN amount ELSE 0 END) as expense, SUM(CASE WHEN transactionType = '收入' THEN amount ELSE 0 END) as income FROM transactions WHERE date LIKE ? GROUP BY date ORDER BY date";
    return DBUtil.performSuspending(__db, true, false, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        int _argIndex = 1;
        if (monthPattern == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindText(_argIndex, monthPattern);
        }
        final int _columnIndexOfDate = 0;
        final int _columnIndexOfExpense = 1;
        final int _columnIndexOfIncome = 2;
        final List<DailyStats> _result = new ArrayList<DailyStats>();
        while (_stmt.step()) {
          final DailyStats _item;
          final String _tmpDate;
          if (_stmt.isNull(_columnIndexOfDate)) {
            _tmpDate = null;
          } else {
            _tmpDate = _stmt.getText(_columnIndexOfDate);
          }
          final double _tmpExpense;
          _tmpExpense = _stmt.getDouble(_columnIndexOfExpense);
          final double _tmpIncome;
          _tmpIncome = _stmt.getDouble(_columnIndexOfIncome);
          _item = new DailyStats(_tmpDate,_tmpExpense,_tmpIncome);
          _result.add(_item);
        }
        return _result;
      } finally {
        _stmt.close();
      }
    }, $completion);
  }

  @Override
  public Object getDailyStatsByMonthAndChannel(final String monthPattern, final String channel,
      final Continuation<? super List<DailyStats>> $completion) {
    final String _sql = "SELECT date, SUM(CASE WHEN transactionType = '支出' THEN amount ELSE 0 END) as expense, SUM(CASE WHEN transactionType = '收入' THEN amount ELSE 0 END) as income FROM transactions WHERE date LIKE ? AND (? = 'all' OR channel = ?) GROUP BY date ORDER BY date";
    return DBUtil.performSuspending(__db, true, false, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        int _argIndex = 1;
        if (monthPattern == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindText(_argIndex, monthPattern);
        }
        _argIndex = 2;
        if (channel == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindText(_argIndex, channel);
        }
        _argIndex = 3;
        if (channel == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindText(_argIndex, channel);
        }
        final int _columnIndexOfDate = 0;
        final int _columnIndexOfExpense = 1;
        final int _columnIndexOfIncome = 2;
        final List<DailyStats> _result = new ArrayList<DailyStats>();
        while (_stmt.step()) {
          final DailyStats _item;
          final String _tmpDate;
          if (_stmt.isNull(_columnIndexOfDate)) {
            _tmpDate = null;
          } else {
            _tmpDate = _stmt.getText(_columnIndexOfDate);
          }
          final double _tmpExpense;
          _tmpExpense = _stmt.getDouble(_columnIndexOfExpense);
          final double _tmpIncome;
          _tmpIncome = _stmt.getDouble(_columnIndexOfIncome);
          _item = new DailyStats(_tmpDate,_tmpExpense,_tmpIncome);
          _result.add(_item);
        }
        return _result;
      } finally {
        _stmt.close();
      }
    }, $completion);
  }

  @Override
  public Object getMonthlyStatsByYearAndChannel(final String yearPattern, final String channel,
      final Continuation<? super List<DailyStats>> $completion) {
    final String _sql = "SELECT substr(date, 1, 7) as date, SUM(CASE WHEN transactionType = '支出' THEN amount ELSE 0 END) as expense, SUM(CASE WHEN transactionType = '收入' THEN amount ELSE 0 END) as income FROM transactions WHERE date LIKE ? AND (? = 'all' OR channel = ?) GROUP BY substr(date, 1, 7) ORDER BY date";
    return DBUtil.performSuspending(__db, true, false, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        int _argIndex = 1;
        if (yearPattern == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindText(_argIndex, yearPattern);
        }
        _argIndex = 2;
        if (channel == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindText(_argIndex, channel);
        }
        _argIndex = 3;
        if (channel == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindText(_argIndex, channel);
        }
        final int _columnIndexOfDate = 0;
        final int _columnIndexOfExpense = 1;
        final int _columnIndexOfIncome = 2;
        final List<DailyStats> _result = new ArrayList<DailyStats>();
        while (_stmt.step()) {
          final DailyStats _item;
          final String _tmpDate;
          if (_stmt.isNull(_columnIndexOfDate)) {
            _tmpDate = null;
          } else {
            _tmpDate = _stmt.getText(_columnIndexOfDate);
          }
          final double _tmpExpense;
          _tmpExpense = _stmt.getDouble(_columnIndexOfExpense);
          final double _tmpIncome;
          _tmpIncome = _stmt.getDouble(_columnIndexOfIncome);
          _item = new DailyStats(_tmpDate,_tmpExpense,_tmpIncome);
          _result.add(_item);
        }
        return _result;
      } finally {
        _stmt.close();
      }
    }, $completion);
  }

  @Override
  public Object getTransactionsByDateAndChannel(final String datePattern, final String channel,
      final Continuation<? super List<TransactionRecord>> $completion) {
    final String _sql = "SELECT * FROM transactions WHERE date LIKE ? AND (? = 'all' OR channel = ?) ORDER BY date ASC, time ASC";
    return DBUtil.performSuspending(__db, true, false, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        int _argIndex = 1;
        if (datePattern == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindText(_argIndex, datePattern);
        }
        _argIndex = 2;
        if (channel == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindText(_argIndex, channel);
        }
        _argIndex = 3;
        if (channel == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindText(_argIndex, channel);
        }
        final int _columnIndexOfId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "id");
        final int _columnIndexOfChannel = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "channel");
        final int _columnIndexOfTransactionType = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "transactionType");
        final int _columnIndexOfCategory = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "category");
        final int _columnIndexOfAmount = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "amount");
        final int _columnIndexOfDate = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "date");
        final int _columnIndexOfTime = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "time");
        final int _columnIndexOfDescription = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "description");
        final int _columnIndexOfMerchant = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "merchant");
        final int _columnIndexOfStatus = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "status");
        final List<TransactionRecord> _result = new ArrayList<TransactionRecord>();
        while (_stmt.step()) {
          final TransactionRecord _item;
          final String _tmpId;
          if (_stmt.isNull(_columnIndexOfId)) {
            _tmpId = null;
          } else {
            _tmpId = _stmt.getText(_columnIndexOfId);
          }
          final String _tmpChannel;
          if (_stmt.isNull(_columnIndexOfChannel)) {
            _tmpChannel = null;
          } else {
            _tmpChannel = _stmt.getText(_columnIndexOfChannel);
          }
          final String _tmpTransactionType;
          if (_stmt.isNull(_columnIndexOfTransactionType)) {
            _tmpTransactionType = null;
          } else {
            _tmpTransactionType = _stmt.getText(_columnIndexOfTransactionType);
          }
          final String _tmpCategory;
          if (_stmt.isNull(_columnIndexOfCategory)) {
            _tmpCategory = null;
          } else {
            _tmpCategory = _stmt.getText(_columnIndexOfCategory);
          }
          final double _tmpAmount;
          _tmpAmount = _stmt.getDouble(_columnIndexOfAmount);
          final String _tmpDate;
          if (_stmt.isNull(_columnIndexOfDate)) {
            _tmpDate = null;
          } else {
            _tmpDate = _stmt.getText(_columnIndexOfDate);
          }
          final String _tmpTime;
          if (_stmt.isNull(_columnIndexOfTime)) {
            _tmpTime = null;
          } else {
            _tmpTime = _stmt.getText(_columnIndexOfTime);
          }
          final String _tmpDescription;
          if (_stmt.isNull(_columnIndexOfDescription)) {
            _tmpDescription = null;
          } else {
            _tmpDescription = _stmt.getText(_columnIndexOfDescription);
          }
          final String _tmpMerchant;
          if (_stmt.isNull(_columnIndexOfMerchant)) {
            _tmpMerchant = null;
          } else {
            _tmpMerchant = _stmt.getText(_columnIndexOfMerchant);
          }
          final String _tmpStatus;
          if (_stmt.isNull(_columnIndexOfStatus)) {
            _tmpStatus = null;
          } else {
            _tmpStatus = _stmt.getText(_columnIndexOfStatus);
          }
          _item = new TransactionRecord(_tmpId,_tmpChannel,_tmpTransactionType,_tmpCategory,_tmpAmount,_tmpDate,_tmpTime,_tmpDescription,_tmpMerchant,_tmpStatus);
          _result.add(_item);
        }
        return _result;
      } finally {
        _stmt.close();
      }
    }, $completion);
  }

  @Override
  public Object getCount(final Continuation<? super Integer> $completion) {
    final String _sql = "SELECT COUNT(*) FROM transactions";
    return DBUtil.performSuspending(__db, true, false, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        final Integer _result;
        if (_stmt.step()) {
          final Integer _tmp;
          if (_stmt.isNull(0)) {
            _tmp = null;
          } else {
            _tmp = (int) (_stmt.getLong(0));
          }
          _result = _tmp;
        } else {
          _result = null;
        }
        return _result;
      } finally {
        _stmt.close();
      }
    }, $completion);
  }

  @Override
  public Object getCountByChannel(final String channel,
      final Continuation<? super Integer> $completion) {
    final String _sql = "SELECT COUNT(*) FROM transactions WHERE channel = ?";
    return DBUtil.performSuspending(__db, true, false, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        int _argIndex = 1;
        if (channel == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindText(_argIndex, channel);
        }
        final Integer _result;
        if (_stmt.step()) {
          final Integer _tmp;
          if (_stmt.isNull(0)) {
            _tmp = null;
          } else {
            _tmp = (int) (_stmt.getLong(0));
          }
          _result = _tmp;
        } else {
          _result = null;
        }
        return _result;
      } finally {
        _stmt.close();
      }
    }, $completion);
  }

  @Override
  public Object getDistinctDates(final Continuation<? super List<String>> $completion) {
    final String _sql = "SELECT DISTINCT date FROM transactions ORDER BY date DESC";
    return DBUtil.performSuspending(__db, true, false, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        final List<String> _result = new ArrayList<String>();
        while (_stmt.step()) {
          final String _item;
          if (_stmt.isNull(0)) {
            _item = null;
          } else {
            _item = _stmt.getText(0);
          }
          _result.add(_item);
        }
        return _result;
      } finally {
        _stmt.close();
      }
    }, $completion);
  }

  @Override
  public Object getCountByDateAndChannel(final String date, final String channel,
      final Continuation<? super Integer> $completion) {
    final String _sql = "SELECT COUNT(*) FROM transactions WHERE date = ? AND channel = ?";
    return DBUtil.performSuspending(__db, true, false, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        int _argIndex = 1;
        if (date == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindText(_argIndex, date);
        }
        _argIndex = 2;
        if (channel == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindText(_argIndex, channel);
        }
        final Integer _result;
        if (_stmt.step()) {
          final Integer _tmp;
          if (_stmt.isNull(0)) {
            _tmp = null;
          } else {
            _tmp = (int) (_stmt.getLong(0));
          }
          _result = _tmp;
        } else {
          _result = null;
        }
        return _result;
      } finally {
        _stmt.close();
      }
    }, $completion);
  }

  @Override
  public Object deleteAll(final Continuation<? super Unit> $completion) {
    final String _sql = "DELETE FROM transactions";
    return DBUtil.performSuspending(__db, false, true, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        _stmt.step();
        return Unit.INSTANCE;
      } finally {
        _stmt.close();
      }
    }, $completion);
  }

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
