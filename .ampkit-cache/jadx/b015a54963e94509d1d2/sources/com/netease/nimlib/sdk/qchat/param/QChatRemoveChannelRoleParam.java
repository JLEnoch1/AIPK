package com.netease.nimlib.sdk.qchat.param;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes4.dex */
public class QChatRemoveChannelRoleParam {

    @NonNull
    private final Long channelId;

    @NonNull
    private final Long roleId;

    @NonNull
    private final Long serverId;

    public QChatRemoveChannelRoleParam(long j, long j2, long j3) {
        this.serverId = Long.valueOf(j);
        this.channelId = Long.valueOf(j2);
        this.roleId = Long.valueOf(j3);
    }

    @NonNull
    public Long getChannelId() {
        return this.channelId;
    }

    @NonNull
    public Long getRoleId() {
        return this.roleId;
    }

    @NonNull
    public Long getServerId() {
        return this.serverId;
    }
}
