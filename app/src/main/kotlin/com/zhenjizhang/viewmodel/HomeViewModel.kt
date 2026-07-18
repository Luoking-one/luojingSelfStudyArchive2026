package com.zhenjizhang.viewmodel

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.zhenjizhang.data.database.DailyStats
import com.zhenjizhang.data.model.BindingStatus
import com.zhenjizhang.data.model.MonthStats
import com.zhenjizhang.data.model.TransactionRecord
import com.zhenjizhang.data.repository.DataRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class HomeViewModel(
    private val context: Context
) : ViewModel() {

    private val repository by lazy { DataRepository(context) }

    private val _selectedChannel = MutableStateFlow("all")
    val selectedChannel: StateFlow<String> = _selectedChannel.asStateFlow()

    private val _bindingStatuses = MutableStateFlow<List<BindingStatus>>(emptyList())
    val bindingStatuses: StateFlow<List<BindingStatus>> = _bindingStatuses.asStateFlow()

    private val _monthStats = MutableStateFlow<MonthStats?>(null)
    val monthStats: StateFlow<MonthStats?> = _monthStats.asStateFlow()

    private val _showToast = MutableStateFlow(false)
    val showToast: StateFlow<Boolean> = _showToast.asStateFlow()

    private val _toastMessage = MutableStateFlow("")
    val toastMessage: StateFlow<String> = _toastMessage.asStateFlow()

    private val _showConfirmDialog = MutableStateFlow(false)
    val showConfirmDialog: StateFlow<Boolean> = _showConfirmDialog.asStateFlow()

    private val _isRefreshing = MutableStateFlow(false)
    val isRefreshing: StateFlow<Boolean> = _isRefreshing.asStateFlow()

    private val _totalRecordCount = MutableStateFlow(0)
    val totalRecordCount: StateFlow<Int> = _totalRecordCount.asStateFlow()

    fun loadData() {
        viewModelScope.launch {
            try {
                _isRefreshing.value = true
                _bindingStatuses.value = repository.getBindingStatuses()
                _totalRecordCount.value = repository.getTotalCount()
                updateMonthStats()
            } catch (e: Exception) {
                _bindingStatuses.value = listOf(
                    BindingStatus("微信", false, 0, 0),
                    BindingStatus("支付宝", false, 0, 0)
                )
                _monthStats.value = null
                _totalRecordCount.value = 0
            } finally {
                _isRefreshing.value = false
            }
        }
    }

    fun setSelectedChannel(channel: String) {
        _selectedChannel.value = channel
        updateMonthStats()
    }

    private fun updateMonthStats() {
        viewModelScope.launch {
            try {
                _monthStats.value = repository.getMonthStats(_selectedChannel.value)
            } catch (e: Exception) {
                _monthStats.value = null
            }
        }
    }

    fun refreshData() {
        showToastMessage("正在刷新...")
        loadData()
    }

    fun showToastMessage(message: String) {
        viewModelScope.launch {
            _toastMessage.value = message
            _showToast.value = true
            kotlinx.coroutines.delay(2000)
            _showToast.value = false
        }
    }

    fun openConfirmDialog() {
        _showConfirmDialog.value = true
    }

    fun closeConfirmDialog() {
        _showConfirmDialog.value = false
    }

    fun confirmClearData() {
        viewModelScope.launch {
            try {
                repository.deleteAllTransactions()
                _showConfirmDialog.value = false
                showToastMessage("数据已清空")
                loadData()
            } catch (e: Exception) {
                showToastMessage("清除失败: ${e.message}")
            }
        }
    }

    fun importTransactions(records: List<TransactionRecord>) {
        viewModelScope.launch {
            try {
                _isRefreshing.value = true
                repository.insertTransactions(records)
                showToastMessage("成功导入 ${records.size} 条记录")
                loadData()
            } catch (e: Exception) {
                showToastMessage("导入失败: ${e.message}")
            } finally {
                _isRefreshing.value = false
            }
        }
    }

    suspend fun getDailyStatsByMonth(month: String): List<DailyStats> {
        return try {
            repository.getDailyStatsByMonth(month)
        } catch (e: Exception) {
            emptyList()
        }
    }

    suspend fun getDailyStatsForSummary(): List<DailyStats> {
        return repository.getDailyStatsForSummary()
    }

    suspend fun getStatsByChannelAndTimeRange(channel: String, timeRange: String): List<DailyStats> {
        return try {
            repository.getStatsByChannelAndTimeRange(channel, timeRange)
        } catch (e: Exception) {
            emptyList()
        }
    }

    suspend fun getTotalCount(): Int {
        return try {
            repository.getTotalCount()
        } catch (e: Exception) {
            0
        }
    }
}
