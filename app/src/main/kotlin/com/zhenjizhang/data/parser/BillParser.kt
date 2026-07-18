package com.zhenjizhang.data.parser

import com.zhenjizhang.data.model.ParseResult
import com.zhenjizhang.data.model.TransactionRecord

interface BillParser {
    fun parse(filePath: String): ParseResult
}
