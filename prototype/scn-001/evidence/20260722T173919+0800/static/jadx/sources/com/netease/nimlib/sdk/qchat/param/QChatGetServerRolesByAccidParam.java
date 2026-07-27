package com.netease.nimlib.sdk.qchat.param;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes4.dex */
public class QChatGetServerRolesByAccidParam {

    @NonNull
    private final String accid;

    @NonNull
    private final Integer limit;

    @NonNull
    private final Long serverId;

    @NonNull
    private final Long timeTag;

    public QChatGetServerRolesByAccidParam(long j, @NonNull String str, long j2, int i) {
        this.serverId = Long.valueOf(j);
        this.accid = str;
        this.timeTag = Long.valueOf(j2);
        this.limit = Integer.valueOf(i);
    }

    @NonNull
    public String getAccid() {
        return this.accid;
    }

    @NonNull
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
