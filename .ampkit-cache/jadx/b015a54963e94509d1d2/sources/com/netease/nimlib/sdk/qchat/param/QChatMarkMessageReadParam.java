package com.netease.nimlib.sdk.qchat.param;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes4.dex */
public class QChatMarkMessageReadParam {

    @NonNull
    private final Long ackTimestamp;

    @NonNull
    private final Long channelId;

    @NonNull
    private final Long serverId;

    public QChatMarkMessageReadParam(long j, long j2, long j3) {
        this.serverId = Long.valueOf(j);
        this.channelId = Long.valueOf(j2);
        this.ackTimestamp = Long.valueOf(j3);
    }

    @NonNull
    public Long getAckTimestamp() {
        return this.ackTimestamp;
    }

    @NonNull
    public Long getChannelId() {
        return this.channelId;
    }

    @NonNull
    public Long getServerId() {
        return this.serverId;
    }
}
