package com.zhenjizhang.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.zhenjizhang.ui.components.*
import com.zhenjizhang.ui.theme.Bg1
import com.zhenjizhang.ui.theme.Primary
import com.zhenjizhang.viewmodel.HomeViewModel
import com.zhenjizhang.viewmodel.HomeViewModelFactory

@Composable
fun MainScreen(
    context: android.content.Context,
    viewModel: HomeViewModel = viewModel(
        key = "homeViewModel",
        factory = HomeViewModelFactory(context)
    )
) {
    androidx.compose.runtime.LaunchedEffect(Unit) {
        viewModel.loadData()
    }

    val bindingStatuses by viewModel.bindingStatuses.collectAsState()
    val selectedChannel by viewModel.selectedChannel.collectAsState()
    val monthStats by viewModel.monthStats.collectAsState()
    val showToast by viewModel.showToast.collectAsState()
    val toastMessage by viewModel.toastMessage.collectAsState()
    val showConfirmDialog by viewModel.showConfirmDialog.collectAsState()
    val isRefreshing by viewModel.isRefreshing.collectAsState()

    var selectedTab by remember { mutableStateOf("首页") }
    var showDailySummary by remember { mutableStateOf(false) }

    Box(modifier = Modifier.fillMaxSize()) {
        when {
            showDailySummary -> {
                DailySummaryScreen(
                    viewModel = viewModel,
                    onBack = { showDailySummary = false }
                )
            }
            else -> {
                when (selectedTab) {
                    "首页" -> HomeContent(
                        bindingStatuses = bindingStatuses,
                        selectedChannel = selectedChannel,
                        monthStats = monthStats,
                        isRefreshing = isRefreshing,
                        onChannelChange = {
                            viewModel.setSelectedChannel(it)
                            viewModel.showToastMessage("已切换到 $it")
                        },
                        onDetailClick = { showDailySummary = true },
                        onRefresh = { viewModel.refreshData() },
                        onClearDataClick = { viewModel.openConfirmDialog() }
                    )
                    "分析" -> AnalysisScreen(viewModel = viewModel)
                    "导入" -> ImportScreen(onImportSuccess = { viewModel.importTransactions(it) })
                    "设置" -> SettingsScreen(viewModel = viewModel)
                }

                androidx.compose.foundation.layout.Box(
                    modifier = Modifier.fillMaxSize().padding(bottom = 80.dp),
                    contentAlignment = androidx.compose.ui.Alignment.BottomCenter
                ) {
                    Toast(show = showToast, message = toastMessage)
                }

                androidx.compose.foundation.layout.Box(
                    modifier = Modifier.fillMaxWidth().align(androidx.compose.ui.Alignment.BottomCenter)
                ) {
                    BottomNav(
                        selectedTab = selectedTab,
                        onTabChange = { selectedTab = it }
                    )
                }
            }
        }

        ConfirmDialog(
            show = showConfirmDialog,
            onDismiss = { viewModel.closeConfirmDialog() },
            onConfirm = { viewModel.confirmClearData() }
        )
    }
}

@Composable
fun HomeContent(
    bindingStatuses: List<com.zhenjizhang.data.model.BindingStatus>,
    selectedChannel: String,
    monthStats: com.zhenjizhang.data.model.MonthStats?,
    isRefreshing: Boolean,
    onChannelChange: (String) -> Unit,
    onDetailClick: () -> Unit,
    onRefresh: () -> Unit,
    onClearDataClick: () -> Unit
) {
    Column(modifier = Modifier.fillMaxSize().background(color = Bg1)) {
        TopBar()

        if (isRefreshing) {
            Box(modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp), contentAlignment = Alignment.Center) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    CircularProgressIndicator(modifier = Modifier.size(16.dp), color = Primary)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(text = "正在刷新...", color = Primary, fontSize = 12.sp)
                }
            }
        }

        LazyColumn(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp),
            contentPadding = PaddingValues(bottom = 100.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    bindingStatuses.forEach { status ->
                        androidx.compose.foundation.layout.Box(modifier = Modifier.weight(1f)) {
                            BindingCard(status = status)
                        }
                    }
                }
            }

            item {
                ChannelSegmented(
                    selectedChannel = selectedChannel,
                    onChannelChange = onChannelChange
                )
            }

            monthStats?.let { stats ->
                item { StatsCards(stats = stats) }
            }

            item { DayDetailCard(onDetailClick = onDetailClick) }
        }
    }
}
