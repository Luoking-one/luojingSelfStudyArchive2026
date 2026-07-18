package com.zhenjizhang.data.parser

import com.zhenjizhang.data.model.ParseResult
import com.zhenjizhang.data.model.TransactionRecord
import org.apache.poi.ss.usermodel.*
import org.apache.poi.xssf.usermodel.XSSFWorkbook
import java.io.FileInputStream
import java.text.SimpleDateFormat
import java.util.*

class WeChatXlsxParser : BillParser {

    private val DATE_FORMATS = listOf(
        SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault()),
        SimpleDateFormat("yyyy/MM/dd HH:mm:ss", Locale.getDefault()),
        SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.getDefault()),
        SimpleDateFormat("yyyy/MM/dd HH:mm", Locale.getDefault()),
        SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()),
        SimpleDateFormat("yyyy/MM/dd", Locale.getDefault())
    )

    override fun parse(filePath: String): ParseResult {
        val records = mutableListOf<TransactionRecord>()
        var failedCount = 0
        
        try {
            FileInputStream(filePath).use { fis ->
                XSSFWorkbook(fis).use { workbook ->
                    val sheet = workbook.getSheetAt(0)
                    if (sheet == null) {
                        return ParseResult(
                            success = false,
                            errorMessage = "Excel文件中没有工作表"
                        )
                    }
                    
                    var headerRowIndex = findHeaderRow(sheet)
                    
                    if (headerRowIndex == -1) {
                        return ParseResult(
                            success = false,
                            errorMessage = "无法识别表头，请确保文件是微信账单XLSX格式"
                        )
                    }
                    
                    println("【微信账单解析】表头位于第 ${headerRowIndex + 1} 行")
                    
                    for (rowIndex in headerRowIndex + 1..sheet.lastRowNum) {
                        val row = sheet.getRow(rowIndex) ?: continue
                        
                        val record = parseTransaction(row)
                        if (record != null) {
                            records.add(record)
                        } else {
                            failedCount++
                        }
                    }
                }
            }
        } catch (e: Exception) {
            return ParseResult(
                success = false,
                errorMessage = "解析失败：${e.message}"
            )
        }
        
        println("【微信账单解析完成】成功: ${records.size} 条, 失败: $failedCount 条")
        
        return ParseResult(
            success = true,
            records = records,
            parsedCount = records.size,
            failedCount = failedCount
        )
    }

    private fun findHeaderRow(sheet: Sheet): Int {
        val headerKeywords = listOf("交易时间", "交易类型", "交易对方", "收/支", "金额")
        
        for (rowIndex in 0..minOf(30, sheet.lastRowNum)) {
            val row = sheet.getRow(rowIndex) ?: continue
            
            var keywordCount = 0
            for (cellIndex in 0..10) {
                val cellValue = getCellValue(row.getCell(cellIndex)).trim()
                if (headerKeywords.any { cellValue.contains(it) }) {
                    keywordCount++
                }
            }
            
            if (keywordCount >= 3) {
                return rowIndex
            }
        }
        
        return -1
    }

    private fun parseTransaction(row: Row): TransactionRecord? {
        val dateTimeCell = row.getCell(0) ?: return null
        val dateTimeStr = getCellValue(dateTimeCell).trim()
        
        if (dateTimeStr.isEmpty() || dateTimeStr == "交易时间") {
            return null
        }
        
        val parsedDateTime = parseDateTime(dateTimeStr)
        if (parsedDateTime == null) {
            println("【微信账单解析】时间解析失败: $dateTimeStr")
            return null
        }
        
        val date = formatDate(parsedDateTime)
        val time = formatTime(parsedDateTime)
        
        val transactionType = getCellValue(row.getCell(1)).trim()
        val merchant = getCellValue(row.getCell(2)).trim()
        val description = getCellValue(row.getCell(3)).trim()
        val incomeExpense = getCellValue(row.getCell(4)).trim()
        val amountStr = getCellValue(row.getCell(5)).trim()
        
        val amount = try {
            val cleanAmount = amountStr.replace("¥", "").replace(",", "").trim()
            cleanAmount.toDouble()
        } catch (e: NumberFormatException) {
            println("【微信账单解析】金额解析失败: $amountStr")
            return null
        }
        
        val type = when {
            incomeExpense.contains("收入") -> "收入"
            incomeExpense.contains("支出") -> "支出"
            else -> "支出"
        }
        val category = extractCategory(transactionType, description)
        val status = "成功"
        
        return TransactionRecord(
            channel = "wechat",
            transactionType = type,
            category = category,
            amount = amount,
            date = date,
            time = time,
            description = description,
            merchant = merchant,
            status = status
        )
    }

    private fun parseDateTime(dateTimeStr: String): Date? {
        DATE_FORMATS.forEach { format ->
            try {
                format.isLenient = false
                return format.parse(dateTimeStr)
            } catch (e: Exception) {
            }
        }
        
        return null
    }

    private fun formatDate(date: Date): String {
        val calendar = Calendar.getInstance().apply { time = date }
        val year = calendar.get(Calendar.YEAR)
        val month = String.format("%02d", calendar.get(Calendar.MONTH) + 1)
        val day = String.format("%02d", calendar.get(Calendar.DAY_OF_MONTH))
        return "$year-$month-$day"
    }

    private fun formatTime(date: Date): String {
        val calendar = Calendar.getInstance().apply { time = date }
        val hour = String.format("%02d", calendar.get(Calendar.HOUR_OF_DAY))
        val minute = String.format("%02d", calendar.get(Calendar.MINUTE))
        val second = String.format("%02d", calendar.get(Calendar.SECOND))
        return "$hour:$minute:$second"
    }

    private fun getCellValue(cell: Cell?): String {
        if (cell == null) return ""
        
        return when (cell.cellType) {
            CellType.STRING -> cell.stringCellValue
            CellType.NUMERIC -> {
                if (DateUtil.isCellDateFormatted(cell)) {
                    formatDate(cell.dateCellValue)
                } else {
                    val value = cell.numericCellValue
                    if (value == value.toLong().toDouble()) {
                        value.toLong().toString()
                    } else {
                        value.toString()
                    }
                }
            }
            CellType.BOOLEAN -> cell.booleanCellValue.toString()
            CellType.FORMULA -> {
                try {
                    cell.stringCellValue
                } catch (e: Exception) {
                    cell.numericCellValue.toString()
                }
            }
            else -> ""
        }
    }

    private fun extractCategory(transactionType: String, description: String): String {
        val categories = mapOf(
            "红包" to listOf("红包"),
            "转账" to listOf("转账"),
            "购物" to listOf("购物", "消费"),
            "餐饮" to listOf("餐饮", "外卖"),
            "娱乐" to listOf("娱乐", "游戏", "电影"),
            "交通" to listOf("交通", "打车"),
            "充值" to listOf("充值", "缴费"),
            "理财" to listOf("理财", "基金", "股票"),
            "医疗" to listOf("医疗", "医院", "药店"),
            "教育" to listOf("教育", "培训")
        )
        
        categories.forEach { (category, keywords) ->
            if (keywords.any { transactionType.contains(it) || description.contains(it) }) {
                return category
            }
        }
        
        return transactionType
    }
}