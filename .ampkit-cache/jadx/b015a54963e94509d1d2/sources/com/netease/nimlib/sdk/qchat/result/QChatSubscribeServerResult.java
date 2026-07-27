package com.netease.nimlib.sdk.qchat.result;

import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class QChatSubscribeServerResult implements Serializable {
    private final List<Long> failedList;

    public QChatSubscribeServerResult(List<Long> list) {
        this.failedList = list;
    }

    public List<Long> getFailedList() {
        return this.failedList;
    }

    public String toString() {
        return "QChatSubscribeServerResult{failedList=" + this.failedList + '}';
    }
}
