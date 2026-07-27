package com.netease.nimlib.sdk.msg.model;

import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public class QueryMySessionOption implements Serializable {
    private int limit;
    private long maxTimestamp;
    private long minTimestamp;
    private boolean needLastMsg;

    public QueryMySessionOption() {
        this.minTimestamp = 0L;
        this.maxTimestamp = 0L;
        this.needLastMsg = true;
        this.limit = 100;
    }

    public int getLimit() {
        return this.limit;
    }

    public long getMaxTimestamp() {
        return this.maxTimestamp;
    }

    public long getMinTimestamp() {
        return this.minTimestamp;
    }

    public boolean isNeedLastMsg() {
        return this.needLastMsg;
    }

    public void setLimit(int i) {
        this.limit = i;
    }

    public void setMaxTimestamp(long j) {
        this.maxTimestamp = j;
    }

    public void setMinTimestamp(long j) {
        this.minTimestamp = j;
    }

    public void setNeedLastMsg(boolean z) {
        this.needLastMsg = z;
    }

    public String toString() {
        return "QueryMySessionOption{minTimestamp=" + this.minTimestamp + ", maxTimestamp=" + this.maxTimestamp + ", needLastMsg=" + this.needLastMsg + ", limit=" + this.limit + '}';
    }

    public QueryMySessionOption(long j, long j2, boolean z, int i) {
        this.minTimestamp = j;
        this.maxTimestamp = j2;
        this.needLastMsg = z;
        this.limit = i;
    }
}
