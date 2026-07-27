package com.netease.nimlib.sdk.qchat.param;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes4.dex */
public class QChatGetServersByPageParam {

    @NonNull
    private final Integer limit;

    @NonNull
    private final Long timeTag;

    public QChatGetServersByPageParam(long j, int i) {
        this.timeTag = Long.valueOf(j);
        this.limit = Integer.valueOf(i);
    }

    @NonNull
    public Integer getLimit() {
        return this.limit;
    }

    @NonNull
    public Long getTimeTag() {
        return this.timeTag;
    }
}
