package com.netease.nimlib.sdk.qchat.param;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes4.dex */
public class QChatAddChannelCategoryRoleParam {

    @NonNull
    private final Long categoryId;

    @NonNull
    private final Long serverId;

    @NonNull
    private final Long serverRoleId;

    public QChatAddChannelCategoryRoleParam(long j, long j2, long j3) {
        this.serverId = Long.valueOf(j);
        this.categoryId = Long.valueOf(j2);
        this.serverRoleId = Long.valueOf(j3);
    }

    @NonNull
    public Long getCategoryId() {
        return this.categoryId;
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
