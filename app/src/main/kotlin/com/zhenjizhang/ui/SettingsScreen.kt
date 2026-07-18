package com.zhenjizhang.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.zhenjizhang.ui.theme.Bg1
import com.zhenjizhang.ui.theme.Primary
import com.zhenjizhang.viewmodel.HomeViewModel

@Composable
fun SettingsScreen(viewModel: HomeViewModel) {
    var showClearConfirm by remember { mutableStateOf(false) }

    Column(modifier = Modifier.fillMaxSize().background(color = Bg1).padding(20.dp)) {
        Text(text = "设置", color = Primary, fontSize = 24.sp, fontWeight = FontWeight.Bold)
        
        Spacer(modifier = Modifier.height(20.dp))
        
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                SettingItem(
                    title = "清除所有数据",
                    description = "删除已导入的所有账单数据",
                    icon = "🗑️",
                    onClick = { showClearConfirm = true }
                )
            }
        }
        
        Spacer(modifier = Modifier.height(16.dp))
        
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                SettingItem(
                    title = "关于应用",
                    description = "真记账 v1.0.0",
                    icon = "ℹ️",
                    onClick = {}
                )
                SettingItem(
                    title = "帮助与反馈",
                    description = "查看使用说明",
                    icon = "❓",
                    onClick = {}
                )
            }
        }
    }
    
    if (showClearConfirm) {
        AlertDialog(
            onDismissRequest = { showClearConfirm = false },
            title = { Text(text = "确认清除") },
            text = { Text(text = "确定要清除所有已导入的账单数据吗？此操作不可撤销。") },
            confirmButton = {
                Button(
                    onClick = {
                        viewModel.confirmClearData()
                        showClearConfirm = false
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFEF4444))
                ) {
                    Text(text = "确认清除")
                }
            },
            dismissButton = {
                Button(onClick = { showClearConfirm = false }) {
                    Text(text = "取消")
                }
            }
        )
    }
}

@Composable
fun SettingItem(
    title: String,
    description: String,
    icon: String,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
            .clickable(onClick = onClick),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(text = icon, fontSize = 24.sp, modifier = Modifier.padding(end = 12.dp))
        Column(modifier = Modifier.weight(1f)) {
                Text(text = title, color = Color.Black, fontSize = 16.sp)
                Text(text = description, color = Color.Gray, fontSize = 14.sp)
            }
            Text(text = "›", color = Color.Gray, fontSize = 24.sp)
    }
}
