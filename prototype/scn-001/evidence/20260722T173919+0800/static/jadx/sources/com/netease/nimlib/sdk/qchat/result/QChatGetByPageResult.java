package com.netease.nimlib.sdk.qchat.result;

/* JADX INFO: loaded from: classes4.dex */
public abstract class QChatGetByPageResult {
    protected final boolean hasMore;
    protected final long nextTimeTag;

    protected QChatGetByPageResult() {
        this.hasMore = false;
        this.nextTimeTag = 0L;
    }

    public long getNextTimeTag() {
        return this.nextTimeTag;
    }

    public boolean isHasMore() {
        return this.hasMore;
    }

    public String toString() {
        return "QChatGetByPageResult{hasMore=" + this.hasMore + ", nextTimeTag=" + this.nextTimeTag + '}';
    }

    protected QChatGetByPageResult(boolean z, long j) {
        this.hasMore = z;
        this.nextTimeTag = j;
    }
}
