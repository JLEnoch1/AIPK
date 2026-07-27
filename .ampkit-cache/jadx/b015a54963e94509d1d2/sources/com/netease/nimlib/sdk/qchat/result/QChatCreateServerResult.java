package com.netease.nimlib.sdk.qchat.result;

import com.netease.nimlib.sdk.qchat.model.QChatServer;
import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public class QChatCreateServerResult implements Serializable {
    private final QChatServer server;

    public QChatCreateServerResult(QChatServer qChatServer) {
        this.server = qChatServer;
    }

    public QChatServer getServer() {
        return this.server;
    }

    public String toString() {
        return "QChatCreateServerResult{server=" + this.server + '}';
    }
}
