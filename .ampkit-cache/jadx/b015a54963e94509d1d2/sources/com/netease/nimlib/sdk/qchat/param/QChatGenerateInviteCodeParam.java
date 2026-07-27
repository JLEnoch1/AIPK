package com.netease.nimlib.sdk.qchat.param;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public class QChatGenerateInviteCodeParam {
    private final long serverId;
    private Long ttl;

    public QChatGenerateInviteCodeParam(long j) {
        this.serverId = j;
    }

    public long getServerId() {
        return this.serverId;
    }

    @Nullable
    public Long getTtl() {
        return this.ttl;
    }

    public boolean isValid() {
        return this.serverId > 0;
    }

    public void setTtl(@Nullable Long l) {
        this.ttl = l;
    }

    public String toString() {
        return "QChatGenerateInviteCodeParam{serverId=" + this.serverId + ", ttl=" + this.ttl + '}';
    }
}
