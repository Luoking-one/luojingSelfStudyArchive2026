package com.zhenjizhang.data.parser;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0015\u001a\u00020\nH\u0002J\u0010\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u0014H\u0002J\u0010\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u0014H\u0002J\u0012\u0010\u0019\u001a\u00020\n2\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0002J\u0018\u0010\u001c\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\nH\u0002R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001f"}, d2 = {"Lcom/zhenjizhang/data/parser/WeChatXlsxParser;", "Lcom/zhenjizhang/data/parser/BillParser;", "<init>", "()V", "DATE_FORMATS", "", "Ljava/text/SimpleDateFormat;", "parse", "Lcom/zhenjizhang/data/model/ParseResult;", "filePath", "", "findHeaderRow", "", "sheet", "Lorg/apache/poi/ss/usermodel/Sheet;", "parseTransaction", "Lcom/zhenjizhang/data/model/TransactionRecord;", "row", "Lorg/apache/poi/ss/usermodel/Row;", "parseDateTime", "Ljava/util/Date;", "dateTimeStr", "formatDate", "date", "formatTime", "getCellValue", "cell", "Lorg/apache/poi/ss/usermodel/Cell;", "extractCategory", "transactionType", "description", "app_debug"})
public final class WeChatXlsxParser implements com.zhenjizhang.data.parser.BillParser {
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<java.text.SimpleDateFormat> DATE_FORMATS = null;
    
    public WeChatXlsxParser() {
        super();
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public com.zhenjizhang.data.model.ParseResult parse(@org.jetbrains.annotations.NotNull()
    java.lang.String filePath) {
        return null;
    }
    
    private final int findHeaderRow(org.apache.poi.ss.usermodel.Sheet sheet) {
        return 0;
    }
    
    private final com.zhenjizhang.data.model.TransactionRecord parseTransaction(org.apache.poi.ss.usermodel.Row row) {
        return null;
    }
    
    private final java.util.Date parseDateTime(java.lang.String dateTimeStr) {
        return null;
    }
    
    private final java.lang.String formatDate(java.util.Date date) {
        return null;
    }
    
    private final java.lang.String formatTime(java.util.Date date) {
        return null;
    }
    
    private final java.lang.String getCellValue(org.apache.poi.ss.usermodel.Cell cell) {
        return null;
    }
    
    private final java.lang.String extractCategory(java.lang.String transactionType, java.lang.String description) {
        return null;
    }
}