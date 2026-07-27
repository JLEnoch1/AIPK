package com.netease.nimlib.sdk.qchat.result;

import com.netease.nimlib.sdk.qchat.model.QChatMessage;
import com.netease.nimlib.sdk.qchat.model.QChatMessageThreadInfo;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class QChatGetThreadMessagesResult implements Serializable {
    private final List<QChatMessage> messages;
    private final QChatMessageThreadInfo threadInfo;
    private final QChatMessage threadMessage;

    public QChatGetThreadMessagesResult(QChatMessage qChatMessage, QChatMessageThreadInfo qChatMessageThreadInfo, List<QChatMessage> list) {
        this.threadMessage = qChatMessage;
        this.threadInfo = qChatMessageThreadInfo;
        this.messages = list;
    }

    public List<QChatMessage> getMessages() {
        return this.messages;
    }

    public QChatMessageThreadInfo getThreadInfo() {
        return this.threadInfo;
    }

    public QChatMessage getThreadMessage() {
        return this.threadMessage;
    }

    public String toString() {
        return "QChatGetThreadMessagesResult{threadMessage=" + this.threadMessage + ", threadInfo=" + this.threadInfo + ", messages=" + this.messages + '}';
    }
}
