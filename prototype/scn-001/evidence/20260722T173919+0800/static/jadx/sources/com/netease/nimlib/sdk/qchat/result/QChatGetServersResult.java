package com.netease.nimlib.sdk.qchat.result;

import com.netease.nimlib.sdk.qchat.model.QChatServer;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class QChatGetServersResult implements Serializable {
    private final List<QChatServer> servers;

    public QChatGetServersResult(List<QChatServer> list) {
        this.servers = list;
    }

    public List<QChatServer> getServers() {
        return this.servers;
    }

    public String toString() {
        return "QChatGetServersResult{servers=" + this.servers + '}';
    }
}
