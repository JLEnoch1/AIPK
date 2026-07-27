package com.netease.nimlib.sdk.qchat.param;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes4.dex */
public class QChatRejectServerApplyParam extends QChatJoinServerOperationParam {

    @NonNull
    private final String accid;

    @NonNull
    private String postscript;

    @NonNull
    private final Long serverId;

    public QChatRejectServerApplyParam(long j, @NonNull String str, Long l) {
        super(l);
        this.postscript = "";
        this.serverId = Long.valueOf(j);
        this.accid = str;
    }

    @NonNull
    public String getAccid() {
        return this.accid;
    }

    @NonNull
    public String getPostscript() {
        return this.postscript;
    }

    @Override // com.netease.nimlib.sdk.qchat.param.QChatJoinServerOperationParam
    public Long getRequestId() {
        return super.getRequestId();
    }

    @NonNull
    public Long getServerId() {
        return this.serverId;
    }

    public void setPostscript(@NonNull String str) {
        this.postscript = str;
    }
}
