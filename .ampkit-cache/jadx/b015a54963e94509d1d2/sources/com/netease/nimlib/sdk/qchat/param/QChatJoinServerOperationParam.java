package com.netease.nimlib.sdk.qchat.param;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes4.dex */
abstract class QChatJoinServerOperationParam {

    @NonNull
    private final Long requestId;

    protected QChatJoinServerOperationParam(@NonNull Long l) {
        this.requestId = l;
    }

    public Long getRequestId() {
        return this.requestId;
    }
}
