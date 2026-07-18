package com.zhenjizhang.data.parser

import com.opencsv.CSVReader
import com.opencsv.exceptions.CsvValidationException
import com.zhenjizhang.data.model.ParseResult
import com.zhenjizhang.data.model.TransactionRecord
import java.io.FileInputStream
import java.io.InputStreamReader
import java.nio.charset.Charset

class AlipayCsvParser : BillParser {

    override fun parse(filePath: String): ParseResult {
        val records = mutableListOf<TransactionRecord>()
        
        try {
            FileInputStream(filePath).use { fis ->
                InputStreamReader(fis, Charset.forName("GBK")).use { isr ->
                    CSVReader(isr).use { reader ->
                        var line: Array<String>?
                        var headerIndex = -1
                        var lineNumber = 0
                        
                        val headerKeywords = listOf("交易时间", "交易分类", "收/支", "金额")
                        
                        while (reader.readNext().also { line = it } != null) {
                            lineNumber++
                            val currentLine = line ?: continue
                            
                            if (headerIndex == -1) {
                                if (currentLine.any { headerKeywords.contains(it) }) {
                                    headerIndex = lineNumber - 1
                                    continue
                                }
                            } else {
                                if (currentLine.isEmpty() || currentLine.size < 5) continue
                                
                                val record = parseTransaction(currentLine)
                                if (record != null) {
                                    records.add(record)
                                }
                            }
                        }
                        
                        if (headerIndex == -1) {
                            return ParseResult(
                                success = false,
                                errorMessage = "无法识别表头，请确保文件是支付宝账单CSV格式"
                            )
                        }
                    }
                }
            }
        } catch (e: CsvValidationException) {
            return ParseResult(
                success = false,
                errorMessage = "CSV格式错误：${e.message}"
            )
        } catch (e: Exception) {
            return ParseResult(
                success = false,
                errorMessage = "解析失败：${e.message}"
            )
        }
        
        return ParseResult(
            success = true,
            records = records,
            parsedCount = records.size
        )
    }

    private fun parseTransaction(line: Array<String>): TransactionRecord? {
        if (line.size < 5) return null
        
        val dateTime = line[0].trim()
        if (dateTime.isEmpty() || dateTime == "交易时间") return null
        
        val dateParts = dateTime.split(" ")
        val rawDate = if (dateParts.size >= 2) dateParts[0] else dateTime
        val time = if (dateParts.size >= 2) dateParts[1] else ""
        
        val date = normalizeDate(rawDate)
        
        val category = line[1].trim()
        val merchant = if (line.size > 2) line[2].trim() else ""
        val incomeExpense = if (line.size > 3) line[3].trim() else ""
        val amountStr = if (line.size > 4) line[4].trim() else ""
        
        val amount = try {
            val cleanAmount = amountStr.replace("-", "").replace(",", "").trim()
            cleanAmount.toDouble()
        } catch (e: NumberFormatException) {
            return null
        }
        
        val description = if (line.size > 9) line[9].trim() else ""
        val status = if (line.size > 6) line[6].trim() else "成功"
        
        val type = if (incomeExpense == "收入") "收入" else "支出"
        
        return TransactionRecord(
            channel = "alipay",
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

    private fun normalizeDate(date: String): String {
        val normalized = date.replace("/", "-")
        val parts = normalized.split("-")
        if (parts.size == 3) {
            val year = parts[0].padStart(4, '0')
            val month = parts[1].padStart(2, '0')
            val day = parts[2].padStart(2, '0')
            return "$year-$month-$day"
        }
        return date
    }
}
