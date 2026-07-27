package com.netease.nimlib.sdk.qchat.param;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes4.dex */
public class QChatGetChannelMembersByPageParam {

    @NonNull
    private final Long channelId;
    private Integer limit;

    @NonNull
    private final Long serverId;

    @NonNull
    private final Long timeTag;

    public QChatGetChannelMembersByPageParam(@NonNull Long l, @NonNull Long l2, @NonNull Long l3) {
        this.serverId = l;
        this.channelId = l2;
        this.timeTag = l3;
    }

    @NonNull
    public Long getChannelId() {
        return this.channelId;
    }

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

    public void setLimit(Integer num) {
        this.limit = num;
    }
}
