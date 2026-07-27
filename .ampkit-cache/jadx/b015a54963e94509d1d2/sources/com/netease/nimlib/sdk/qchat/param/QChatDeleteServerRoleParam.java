package com.netease.nimlib.sdk.qchat.param;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes4.dex */
public class QChatDeleteServerRoleParam {

    @NonNull
    private final Long roleId;

    @NonNull
    private final Long serverId;

    public QChatDeleteServerRoleParam(long j, long j2) {
        this.serverId = Long.valueOf(j);
        this.roleId = Long.valueOf(j2);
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
