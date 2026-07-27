package com.netease.nimlib.sdk.qchat.result;

import com.netease.nimlib.sdk.qchat.model.QChatServer;
import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public class QChatUpdateServerResult implements Serializable {
    private final QChatServer server;

    public QChatUpdateServerResult(QChatServer qChatServer) {
        this.server = qChatServer;
    }

    public QChatServer getServer() {
        return this.server;
    }

    public String toString() {
        return "QChatUpdateServerResult{server=" + this.server + '}';
    }
}
