package com.netease.nimlib.sdk.qchat.result;

import com.netease.nimlib.sdk.qchat.model.QChatMessage;
import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public class QChatUpdateMessageResult implements Serializable {
    private final QChatMessage message;

    public QChatUpdateMessageResult(QChatMessage qChatMessage) {
        this.message = qChatMessage;
    }

    public QChatMessage getMessage() {
        return this.message;
    }

    public String toString() {
        return "QChatUpdateMessageResult{message=" + this.message + '}';
    }
}
