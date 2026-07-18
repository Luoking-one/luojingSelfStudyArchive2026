package com.zhenjizhang.ui

import android.content.Context
import android.net.Uri
import android.provider.OpenableColumns
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.zhenjizhang.data.model.ParseResult
import com.zhenjizhang.data.model.TransactionRecord
import com.zhenjizhang.data.parser.AlipayCsvParser
import com.zhenjizhang.data.parser.WeChatXlsxParser
import com.zhenjizhang.ui.theme.Bg1
import com.zhenjizhang.ui.theme.Primary
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.File
import java.io.FileOutputStream

@Composable
fun ImportScreen(
    onImportSuccess: (List<TransactionRecord>) -> Unit = {}
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    
    var selectedFile by remember { mutableStateOf<String?>(null) }
    var fileName by remember { mutableStateOf("") }
    var fileType by remember { mutableStateOf("") }
    var isParsing by remember { mutableStateOf(false) }
    var parseProgress by remember { mutableStateOf(0) }
    var parseResult by remember { mutableStateOf<ParseResult?>(null) }
    var showError by remember { mutableStateOf(false) }
    var errorMessage by remember { mutableStateOf("") }

    val alipayFilePicker = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        handleFileSelection(uri, context, "csv") { path, name, type ->
            selectedFile = path
            fileName = name
            fileType = type
        }
    }

    val wechatFilePicker = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        handleFileSelection(uri, context, "xlsx") { path, name, type ->
            selectedFile = path
            fileName = name
            fileType = type
        }
    }

    Column(modifier = Modifier.fillMaxSize().background(color = Bg1).padding(20.dp)) {
        Text(text = "账单导入", color = Primary, fontSize = 24.sp, fontWeight = FontWeight.Bold)
        
        Spacer(modifier = Modifier.height(20.dp))
        
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White)
        ) {
            Column(modifier = Modifier.padding(20.dp)) {
                Text(text = "选择账单文件", color = Color.Black, fontSize = 18.sp, fontWeight = FontWeight.Medium)
                
                Spacer(modifier = Modifier.height(16.dp))
                
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Button(
                        onClick = {
                            alipayFilePicker.launch("*/*")
                        },
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1677FF)),
                        shape = RoundedCornerShape(12.dp),
                        contentPadding = PaddingValues(horizontal = 16.dp)
                    ) {
                        Text(
                            text = "选择支付宝账单",
                            color = Color.White,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Medium,
                            maxLines = 1
                        )
                    }
                    
                    Button(
                        onClick = {
                            wechatFilePicker.launch("*/*")
                        },
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF07C160)),
                        shape = RoundedCornerShape(12.dp),
                        contentPadding = PaddingValues(horizontal = 16.dp)
                    ) {
                        Text(
                            text = "选择微信账单",
                            color = Color.White,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Medium,
                            maxLines = 1
                        )
                    }
                }
            }
        }
        
        Spacer(modifier = Modifier.height(16.dp))
        
        if (selectedFile != null) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White)
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(48.dp)
                                .background(
                                    color = if (fileType == "支付宝") Color(0xFF1677FF) else Color(0xFF07C160),
                                    shape = RoundedCornerShape(12.dp)
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = if (fileType == "支付宝") "支" else "微",
                                color = Color.White,
                                fontSize = 20.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                        
                        Spacer(modifier = Modifier.width(12.dp))
                        
                        Column(modifier = Modifier.weight(1f)) {
                            Text(text = fileName, color = Color.Black, fontSize = 16.sp)
                            Text(text = "$fileType 账单文件", color = Color.Gray, fontSize = 14.sp)
                        }
                        
                        TextButton(onClick = {
                            selectedFile = null
                            fileName = ""
                            fileType = ""
                            parseResult = null
                        }) {
                            Text(text = "清除", color = Color.Gray, fontSize = 14.sp)
                        }
                    }
                    
                    Spacer(modifier = Modifier.height(16.dp))
                    
                    Button(
                        onClick = {
                            scope.launch {
                                isParsing = true
                                parseProgress = 0
                                
                                withContext(Dispatchers.IO) {
                                    parseProgress = 20
                                    
                                    val result = if (fileType == "支付宝") {
                                        AlipayCsvParser().parse(selectedFile!!)
                                    } else {
                                        WeChatXlsxParser().parse(selectedFile!!)
                                    }
                                    
                                    parseProgress = 80
                                    parseResult = result
                                    parseProgress = 100
                                }
                                
                                isParsing = false
                                
                                if (parseResult?.success == true && parseResult?.records?.isNotEmpty() == true) {
                                    onImportSuccess(parseResult!!.records)
                                }
                            }
                        },
                        modifier = Modifier.fillMaxWidth(),
                        enabled = !isParsing,
                        colors = ButtonDefaults.buttonColors(containerColor = Primary),
                        shape = RoundedCornerShape(10.dp)
                    ) {
                        if (isParsing) {
                            CircularProgressIndicator(modifier = Modifier.size(20.dp), color = Color.White)
                            Spacer(modifier = Modifier.width(8.dp))
                        }
                        Text(text = if (isParsing) "解析中..." else "开始解析", color = Color.White, fontSize = 16.sp)
                    }
                    
                    if (isParsing) {
                        Spacer(modifier = Modifier.height(12.dp))
                        LinearProgressIndicator(
                            progress = { parseProgress / 100f },
                            modifier = Modifier.fillMaxWidth(),
                            color = Primary
                        )
                    }
                }
            }
        }
        
        if (parseResult != null) {
            Spacer(modifier = Modifier.height(16.dp))
            
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(
                    containerColor = if (parseResult!!.success) Color(0xFFF0FDF4) else Color(0xFFFEF2F2)
                )
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    if (parseResult!!.success) {
                        Text(text = "解析成功", color = Color(0xFF16A34A), fontSize = 18.sp, fontWeight = FontWeight.Bold)
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(text = "共解析 ${parseResult!!.parsedCount} 条交易记录", color = Color.Black, fontSize = 14.sp)
                        
                        Spacer(modifier = Modifier.height(12.dp))
                        
                        Button(
                            onClick = {
                                if (parseResult?.records?.isNotEmpty() == true) {
                                    onImportSuccess(parseResult!!.records)
                                }
                            },
                            modifier = Modifier.fillMaxWidth(),
                            colors = ButtonDefaults.buttonColors(containerColor = Primary),
                            shape = RoundedCornerShape(10.dp)
                        ) {
                            Text(text = "导入到数据库", color = Color.White, fontSize = 16.sp)
                        }
                    } else {
                        Text(text = "解析失败", color = Color(0xFFDC2626), fontSize = 18.sp, fontWeight = FontWeight.Bold)
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(text = parseResult!!.errorMessage, color = Color.Black, fontSize = 14.sp)
                    }
                }
            }
        }
        
        Spacer(modifier = Modifier.height(20.dp))
        
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White)
        ) {
            Column(modifier = Modifier.padding(20.dp)) {
                Text(text = "导入说明", color = Color.Black, fontSize = 16.sp, fontWeight = FontWeight.Medium)
                Spacer(modifier = Modifier.height(12.dp))
                Text(text = "1. 支付宝账单：请导出CSV格式文件", color = Color.Gray, fontSize = 14.sp)
                Text(text = "2. 微信账单：请导出XLSX格式文件", color = Color.Gray, fontSize = 14.sp)
                Text(text = "3. 文件开头的说明文字会自动跳过", color = Color.Gray, fontSize = 14.sp)
                Text(text = "4. 系统会自动识别表头位置", color = Color.Gray, fontSize = 14.sp)
            }
        }
    }
    
    if (showError) {
        AlertDialog(
            onDismissRequest = { showError = false },
            title = { Text(text = "错误") },
            text = { Text(text = errorMessage) },
            confirmButton = {
                Button(onClick = { showError = false }) {
                    Text(text = "确定")
                }
            }
        )
    }
}

private fun handleFileSelection(
    uri: Uri?,
    context: Context,
    expectedExtension: String,
    onSuccess: (String, String, String) -> Unit
) {
    uri?.let {
        val path = getFilePath(context, it)
        if (path != null) {
            val name = getFileName(context, it)
            val lowerName = name.lowercase()
            
            val isValid = when (expectedExtension) {
                "csv" -> lowerName.endsWith(".csv")
                "xlsx" -> lowerName.endsWith(".xlsx")
                else -> true
            }
            
            if (isValid) {
                val fileType = if (lowerName.endsWith(".csv")) "支付宝" else "微信"
                onSuccess(path, name, fileType)
            } else {
                android.widget.Toast.makeText(context, "请选择${if (expectedExtension == "csv") "CSV" else "XLSX"}格式文件", android.widget.Toast.LENGTH_SHORT).show()
            }
        } else {
            android.widget.Toast.makeText(context, "无法获取文件路径，请选择其他文件", android.widget.Toast.LENGTH_SHORT).show()
        }
    }
}

private fun getFilePath(context: Context, uri: Uri): String? {
    try {
        val inputStream = context.contentResolver.openInputStream(uri)
        if (inputStream != null) {
            val fileName = getFileName(context, uri)
            val file = File(context.cacheDir, fileName)
            
            FileOutputStream(file).use { outputStream ->
                inputStream.copyTo(outputStream)
            }
            inputStream.close()
            return file.absolutePath
        }
    } catch (e: Exception) {
        e.printStackTrace()
    }
    return null
}

private fun getFileName(context: Context, uri: Uri): String {
    var result = "temp_file"
    context.contentResolver.query(uri, null, null, null, null)?.use { cursor ->
        val nameIndex = cursor.getColumnIndex(OpenableColumns.DISPLAY_NAME)
        if (cursor.moveToFirst() && nameIndex != -1) {
            result = cursor.getString(nameIndex)
        }
    }
    return result
}
