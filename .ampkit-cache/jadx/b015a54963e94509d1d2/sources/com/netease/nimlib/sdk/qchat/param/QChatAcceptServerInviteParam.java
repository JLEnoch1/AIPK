package com.netease.nimlib.sdk.qchat.param;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes4.dex */
public class QChatAcceptServerInviteParam extends QChatJoinServerOperationParam {

    @NonNull
    private final String accid;

    @NonNull
    private final Long serverId;

    public QChatAcceptServerInviteParam(@NonNull Long l, @NonNull String str, Long l2) {
        super(l2);
        this.serverId = l;
        this.accid = str;
    }

    @NonNull
    public String getAccid() {
        return this.accid;
    }

    @Override // com.netease.nimlib.sdk.qchat.param.QChatJoinServerOperationParam
    public Long getRequestId() {
        return super.getRequestId();
    }

    @NonNull
    public Long getServerId() {
        return this.serverId;
    }
}
