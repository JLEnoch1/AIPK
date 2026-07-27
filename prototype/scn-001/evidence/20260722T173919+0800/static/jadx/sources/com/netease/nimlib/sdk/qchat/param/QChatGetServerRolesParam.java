package com.netease.nimlib.sdk.qchat.param;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes4.dex */
public class QChatGetServerRolesParam {
    private Long categoryId;
    private Long channelId;

    @NonNull
    private final Integer limit;

    @NonNull
    private final Long priority;

    @NonNull
    private final Long serverId;

    public QChatGetServerRolesParam(long j, long j2, int i) {
        this.serverId = Long.valueOf(j);
        this.priority = Long.valueOf(j2);
        this.limit = Integer.valueOf(i);
    }

    public Long getCategoryId() {
        return this.categoryId;
    }

    public Long getChannelId() {
        return this.channelId;
    }

    @NonNull
    public Integer getLimit() {
        return this.limit;
    }

    public Long getPriority() {
        return this.priority;
    }

    @NonNull
    public Long getServerId() {
        return this.serverId;
    }

    public void setCategoryId(Long l) {
        this.categoryId = l;
    }

    public void setChannelId(Long l) {
        this.channelId = l;
    }
}
