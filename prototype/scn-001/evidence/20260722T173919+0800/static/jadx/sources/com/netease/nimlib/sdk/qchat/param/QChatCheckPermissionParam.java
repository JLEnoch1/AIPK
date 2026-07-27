package com.netease.nimlib.sdk.qchat.param;

import androidx.annotation.NonNull;
import com.netease.nimlib.sdk.qchat.enums.QChatRoleResource;

/* JADX INFO: loaded from: classes4.dex */
public class QChatCheckPermissionParam {
    private final Long channelId;
    private final QChatRoleResource permission;

    @NonNull
    private final Long serverId;

    public QChatCheckPermissionParam(long j, QChatRoleResource qChatRoleResource) {
        this.serverId = Long.valueOf(j);
        this.channelId = null;
        this.permission = qChatRoleResource;
    }

    public Long getChannelId() {
        return this.channelId;
    }

    public QChatRoleResource getPermission() {
        return this.permission;
    }

    @NonNull
    public Long getServerId() {
        return this.serverId;
    }

    public QChatCheckPermissionParam(long j, long j2, QChatRoleResource qChatRoleResource) {
        this.serverId = Long.valueOf(j);
        this.channelId = Long.valueOf(j2);
        this.permission = qChatRoleResource;
    }
}
