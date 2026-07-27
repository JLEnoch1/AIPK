package com.netease.nimlib.sdk.qchat.param;

import androidx.annotation.NonNull;
import com.netease.nimlib.sdk.qchat.enums.QChatRoleOption;
import com.netease.nimlib.sdk.qchat.enums.QChatRoleResource;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class QChatUpdateChannelRoleParam {

    @NonNull
    private final Long channelId;

    @NonNull
    private final Map<QChatRoleResource, QChatRoleOption> resourceAuths;

    @NonNull
    private final Long roleId;

    @NonNull
    private final Long serverId;

    public QChatUpdateChannelRoleParam(long j, long j2, long j3, @NonNull Map<QChatRoleResource, QChatRoleOption> map) {
        this.serverId = Long.valueOf(j);
        this.channelId = Long.valueOf(j2);
        this.roleId = Long.valueOf(j3);
        this.resourceAuths = map;
    }

    @NonNull
    public Long getChannelId() {
        return this.channelId;
    }

    @NonNull
    public Map<QChatRoleResource, QChatRoleOption> getResourceAuths() {
        return this.resourceAuths;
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
