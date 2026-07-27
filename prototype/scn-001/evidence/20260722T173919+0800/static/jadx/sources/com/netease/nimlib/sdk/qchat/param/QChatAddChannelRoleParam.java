package com.netease.nimlib.sdk.qchat.param;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes4.dex */
public class QChatAddChannelRoleParam {

    @NonNull
    private final Long channelId;

    @NonNull
    private final Long serverId;

    @NonNull
    private final Long serverRoleId;

    public QChatAddChannelRoleParam(long j, long j2, long j3) {
        this.serverId = Long.valueOf(j);
        this.channelId = Long.valueOf(j2);
        this.serverRoleId = Long.valueOf(j3);
    }

    @NonNull
    public Long getChannelId() {
        return this.channelId;
    }

    @NonNull
    public Long getServerId() {
        return this.serverId;
    }

    @NonNull
    public Long getServerRoleId() {
        return this.serverRoleId;
    }
}
