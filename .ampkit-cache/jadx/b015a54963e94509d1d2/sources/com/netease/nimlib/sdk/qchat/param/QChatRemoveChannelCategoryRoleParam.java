package com.netease.nimlib.sdk.qchat.param;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes4.dex */
public class QChatRemoveChannelCategoryRoleParam {

    @NonNull
    private final Long categoryId;

    @NonNull
    private final Long roleId;

    @NonNull
    private final Long serverId;

    public QChatRemoveChannelCategoryRoleParam(long j, long j2, long j3) {
        this.serverId = Long.valueOf(j);
        this.categoryId = Long.valueOf(j2);
        this.roleId = Long.valueOf(j3);
    }

    @NonNull
    public Long getCategoryId() {
        return this.categoryId;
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
