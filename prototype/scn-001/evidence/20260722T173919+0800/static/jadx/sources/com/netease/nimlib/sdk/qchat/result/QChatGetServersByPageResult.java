package com.netease.nimlib.sdk.qchat.result;

import com.netease.nimlib.sdk.qchat.model.QChatServer;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class QChatGetServersByPageResult extends QChatGetByPageResult implements Serializable {
    private final List<QChatServer> servers;

    public QChatGetServersByPageResult(List<QChatServer> list) {
        this.servers = list;
    }

    public List<QChatServer> getServers() {
        return this.servers;
    }

    @Override // com.netease.nimlib.sdk.qchat.result.QChatGetByPageResult
    public String toString() {
        return "QChatGetServersByPageResult{hasMore=" + this.hasMore + ", nextTimeTag=" + this.nextTimeTag + ", servers=" + this.servers + '}';
    }

    public QChatGetServersByPageResult(boolean z, long j, List<QChatServer> list) {
        super(z, j);
        this.servers = list;
    }
}
