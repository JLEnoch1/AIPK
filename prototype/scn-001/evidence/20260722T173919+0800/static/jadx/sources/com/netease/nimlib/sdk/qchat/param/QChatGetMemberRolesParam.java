package com.netease.nimlib.sdk.qchat.param;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes4.dex */
public class QChatGetMemberRolesParam {

    @NonNull
    private final Long channelId;

    @NonNull
    private final Integer limit;

    @NonNull
    private final Long serverId;

    @NonNull
    private final Long timeTag;

    public QChatGetMemberRolesParam(long j, long j2, long j3, int i) {
        this.serverId = Long.valueOf(j);
        this.channelId = Long.valueOf(j2);
        this.timeTag = Long.valueOf(j3);
        this.limit = Integer.valueOf(i);
    }

    @NonNull
    public Long getChannelId() {
        return this.channelId;
    }

    public Integer getLimit() {
        return this.limit;
    }

    @NonNull
    public Long getServerId() {
        return this.serverId;
    }

    @NonNull
    public Long getTimeTag() {
        return this.timeTag;
    }
}
