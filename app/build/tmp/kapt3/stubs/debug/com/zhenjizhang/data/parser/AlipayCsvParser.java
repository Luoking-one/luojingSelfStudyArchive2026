package com.zhenjizhang.data.parser;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u001d\u0010\b\u001a\u0004\u0018\u00010\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u000bH\u0002\u00a2\u0006\u0002\u0010\fJ\u0010\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u0007H\u0002\u00a8\u0006\u000f"}, d2 = {"Lcom/zhenjizhang/data/parser/AlipayCsvParser;", "Lcom/zhenjizhang/data/parser/BillParser;", "<init>", "()V", "parse", "Lcom/zhenjizhang/data/model/ParseResult;", "filePath", "", "parseTransaction", "Lcom/zhenjizhang/data/model/TransactionRecord;", "line", "", "([Ljava/lang/String;)Lcom/zhenjizhang/data/model/TransactionRecord;", "normalizeDate", "date", "app_debug"})
public final class AlipayCsvParser implements com.zhenjizhang.data.parser.BillParser {
    
    public AlipayCsvParser() {
        super();
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public com.zhenjizhang.data.model.ParseResult parse(@org.jetbrains.annotations.NotNull()
    java.lang.String filePath) {
        return null;
    }
    
    private final com.zhenjizhang.data.model.TransactionRecord parseTransaction(java.lang.String[] line) {
        return null;
    }
    
    private final java.lang.String normalizeDate(java.lang.String date) {
        return null;
    }
}