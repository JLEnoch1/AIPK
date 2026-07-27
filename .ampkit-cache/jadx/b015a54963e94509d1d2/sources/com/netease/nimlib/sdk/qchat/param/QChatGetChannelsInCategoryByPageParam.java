package com.netease.nimlib.sdk.qchat.param;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes4.dex */
public class QChatGetChannelsInCategoryByPageParam {

    @NonNull
    private final Long categoryId;
    private Integer limit;

    @NonNull
    private final Long serverId;

    @NonNull
    private final Long timeTag;

    public QChatGetChannelsInCategoryByPageParam(long j, long j2, long j3) {
        this.serverId = Long.valueOf(j);
        this.categoryId = Long.valueOf(j2);
        this.timeTag = Long.valueOf(j3);
    }

    @NonNull
    public Long getCategoryId() {
        return this.categoryId;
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
