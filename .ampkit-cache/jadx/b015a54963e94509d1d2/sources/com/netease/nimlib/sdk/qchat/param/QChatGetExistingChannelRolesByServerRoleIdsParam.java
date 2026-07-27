package com.netease.nimlib.sdk.qchat.param;

import androidx.annotation.NonNull;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class QChatGetExistingChannelRolesByServerRoleIdsParam {

    @NonNull
    private final Long channelId;

    @NonNull
    private final List<Long> roleIds;

    @NonNull
    private final Long serverId;

    public QChatGetExistingChannelRolesByServerRoleIdsParam(@NonNull Long l, @NonNull Long l2, @NonNull List<Long> list) {
        this.serverId = l;
        this.channelId = l2;
        this.roleIds = list;
    }

    @NonNull
    public Long getChannelId() {
        return this.channelId;
    }

    @NonNull
    public List<Long> getRoleIds() {
        return this.roleIds;
    }

    @NonNull
    public Long getServerId() {
        return this.serverId;
    }

    public String toString() {
        return "QChatGetExistingChannelRolesByServerRoleIdsParam{serverId=" + this.serverId + ", channelId=" + this.channelId + ", roleIds=" + this.roleIds + '}';
    }
}
