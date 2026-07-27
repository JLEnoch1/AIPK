package com.netease.nimlib.sdk.qchat.result;

import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class QChatServerMarkReadResult implements Serializable {
    private final List<Long> failedServerIds;
    private final List<Long> successServerIds;
    private final long timestamp;

    public QChatServerMarkReadResult(List<Long> list, List<Long> list2, long j) {
        this.successServerIds = list;
        this.failedServerIds = list2;
        this.timestamp = j;
    }

    public List<Long> getFailedServerIds() {
        return this.failedServerIds;
    }

    public List<Long> getSuccessServerIds() {
        return this.successServerIds;
    }

    public long getTimestamp() {
        return this.timestamp;
    }

    public String toString() {
        return "QChatServerMarkReadResult{successServerIds=" + this.successServerIds + ", failedServerIds=" + this.failedServerIds + '}';
    }
}
