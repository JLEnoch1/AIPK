package com.netease.nimlib.sdk.qchat.param;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes4.dex */
public class QChatApplyServerJoinParam extends QChatServerJoinParam {

    @NonNull
    private String postscript = "";

    @NonNull
    private final Long serverId;

    public QChatApplyServerJoinParam(long j) {
        this.serverId = Long.valueOf(j);
    }

    @NonNull
    public String getPostscript() {
        return this.postscript;
    }

    @NonNull
    public Long getServerId() {
        return this.serverId;
    }

    @Override // com.netease.nimlib.sdk.qchat.param.QChatServerJoinParam
    public Long getTtl() {
        return super.getTtl();
    }

    public void setPostscript(@NonNull String str) {
        this.postscript = str;
    }

    @Override // com.netease.nimlib.sdk.qchat.param.QChatServerJoinParam
    public void setTtl(Long l) {
        super.setTtl(l);
    }
}
