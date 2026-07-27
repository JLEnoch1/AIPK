package com.netease.nimlib.sdk.qchat.result;

/* JADX INFO: loaded from: classes4.dex */
public abstract class QChatGetByPageWithCursorResult extends QChatGetByPageResult {
    protected String cursor;

    protected QChatGetByPageWithCursorResult() {
        this.cursor = null;
    }

    public String getCursor() {
        return this.cursor;
    }

    public void setCursor(String str) {
        this.cursor = str;
    }

    @Override // com.netease.nimlib.sdk.qchat.result.QChatGetByPageResult
    public String toString() {
        return "QChatGetByPageWithCursorResult{hasMore=" + this.hasMore + ", nextTimeTag=" + this.nextTimeTag + ", cursor='" + this.cursor + "'}";
    }

    protected QChatGetByPageWithCursorResult(String str) {
        this.cursor = str;
    }

    protected QChatGetByPageWithCursorResult(boolean z, long j, String str) {
        super(z, j);
        this.cursor = str;
    }
}
