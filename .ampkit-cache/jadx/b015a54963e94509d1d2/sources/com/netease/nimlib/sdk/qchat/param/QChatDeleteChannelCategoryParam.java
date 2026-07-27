package com.netease.nimlib.sdk.qchat.param;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes4.dex */
public class QChatDeleteChannelCategoryParam {

    @NonNull
    private final Long categoryId;

    public QChatDeleteChannelCategoryParam(long j) {
        this.categoryId = Long.valueOf(j);
    }

    @NonNull
    public Long getCategoryId() {
        return this.categoryId;
    }
}
