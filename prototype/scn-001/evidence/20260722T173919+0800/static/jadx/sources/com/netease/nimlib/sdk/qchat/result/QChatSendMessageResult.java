package com.netease.nimlib.sdk.qchat.result;

import com.netease.nimlib.sdk.qchat.model.QChatMessage;
import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public class QChatSendMessageResult implements Serializable {
    private final QChatMessage sentMessage;

    public QChatSendMessageResult(QChatMessage qChatMessage) {
        this.sentMessage = qChatMessage;
    }

    public QChatMessage getSentMessage() {
        return this.sentMessage;
    }

    public String toString() {
        return "QChatSendMessageResult{sentMessage=" + this.sentMessage + '}';
    }
}
