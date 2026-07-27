package com.netease.nimlib.qchat.inner.sdk.param;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes4.dex */
public class QChatGetRTCChannelOnlineMembersParam {

    @NonNull
    private final Long channelId;

    @NonNull
    private final Long serverId;

    public QChatGetRTCChannelOnlineMembersParam(@NonNull Long l, @NonNull Long l2) {
        this.serverId = l;
        this.channelId = l2;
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
