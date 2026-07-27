package com.netease.nimlib.sdk.qchat.result;

import com.netease.nimlib.sdk.qchat.model.QChatMessage;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class QChatGetMessageHistoryResult implements Serializable {
    private final List<QChatMessage> messages;

    public QChatGetMessageHistoryResult(List<QChatMessage> list) {
        this.messages = list;
    }

    public List<QChatMessage> getMessages() {
        return this.messages;
    }

    public String toString() {
        return "QChatGetMessageHistoryResult{messages=" + this.messages + '}';
    }
}
