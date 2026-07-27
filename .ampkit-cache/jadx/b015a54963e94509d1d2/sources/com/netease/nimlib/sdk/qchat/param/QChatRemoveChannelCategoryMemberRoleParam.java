package com.netease.nimlib.sdk.qchat.param;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes4.dex */
public class QChatRemoveChannelCategoryMemberRoleParam {

    @NonNull
    private final String accid;

    @NonNull
    private final Long categoryId;

    @NonNull
    private final Long serverId;

    public QChatRemoveChannelCategoryMemberRoleParam(long j, long j2, @NonNull String str) {
        this.serverId = Long.valueOf(j);
        this.categoryId = Long.valueOf(j2);
        this.accid = str;
    }

    @NonNull
    public String getAccid() {
        return this.accid;
    }

    @NonNull
    public Long getCategoryId() {
        return this.categoryId;
    }

    @NonNull
    public Long getServerId() {
        return this.serverId;
    }
}
