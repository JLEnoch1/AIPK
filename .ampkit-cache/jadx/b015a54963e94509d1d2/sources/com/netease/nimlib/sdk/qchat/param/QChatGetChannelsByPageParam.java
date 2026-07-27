package com.netease.nimlib.sdk.qchat.param;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes4.dex */
public class QChatGetChannelsByPageParam {

    @NonNull
    private final Integer limit;

    @NonNull
    private final Long serverId;

    @NonNull
    private final Long timeTag;

    public QChatGetChannelsByPageParam(long j, long j2, int i) {
        this.serverId = Long.valueOf(j);
        this.timeTag = Long.valueOf(j2);
        this.limit = Integer.valueOf(i);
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
