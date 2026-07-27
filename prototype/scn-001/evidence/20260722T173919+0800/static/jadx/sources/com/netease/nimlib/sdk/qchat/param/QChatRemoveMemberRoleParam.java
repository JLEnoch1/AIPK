package com.netease.nimlib.sdk.qchat.param;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes4.dex */
public class QChatRemoveMemberRoleParam {

    @NonNull
    private final String accid;

    @NonNull
    private final Long channelId;

    @NonNull
    private final Long serverId;

    public QChatRemoveMemberRoleParam(long j, long j2, @NonNull String str) {
        this.serverId = Long.valueOf(j);
        this.channelId = Long.valueOf(j2);
        this.accid = str;
    }

    @NonNull
    public String getAccid() {
        return this.accid;
    }

    @NonNull
    public Long getChannelId() {
        return this.channelId;
    }

    @NonNull
    public Long getServerId() {
        return this.serverId;
    }
}
