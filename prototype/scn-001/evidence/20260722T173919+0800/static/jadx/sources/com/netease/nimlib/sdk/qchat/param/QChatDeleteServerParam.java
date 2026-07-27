package com.netease.nimlib.sdk.qchat.param;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes4.dex */
public class QChatDeleteServerParam {

    @NonNull
    private final Long serverId;

    public QChatDeleteServerParam(long j) {
        this.serverId = Long.valueOf(j);
    }

    @NonNull
    public Long getServerId() {
        return this.serverId;
    }
}
