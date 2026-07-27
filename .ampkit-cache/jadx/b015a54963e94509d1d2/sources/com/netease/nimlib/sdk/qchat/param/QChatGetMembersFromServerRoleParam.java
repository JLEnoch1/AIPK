package com.netease.nimlib.sdk.qchat.param;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes4.dex */
public class QChatGetMembersFromServerRoleParam {
    private String accid;

    @NonNull
    private final Integer limit;

    @NonNull
    private final Long roleId;

    @NonNull
    private final Long serverId;

    @NonNull
    private final Long timeTag;

    public QChatGetMembersFromServerRoleParam(long j, long j2, long j3, int i) {
        this.serverId = Long.valueOf(j);
        this.roleId = Long.valueOf(j2);
        this.timeTag = Long.valueOf(j3);
        this.limit = Integer.valueOf(i);
    }

    public String getAccid() {
        return this.accid;
    }

    @NonNull
    public Integer getLimit() {
        return this.limit;
    }

    @NonNull
    public Long getRoleId() {
        return this.roleId;
    }

    @NonNull
    public Long getServerId() {
        return this.serverId;
    }

    @NonNull
    public Long getTimeTag() {
        return this.timeTag;
    }

    public void setAccid(String str) {
        this.accid = str;
    }
}
