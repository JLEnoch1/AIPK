package com.netease.nimlib.sdk.qchat.param;

import androidx.annotation.NonNull;
import com.netease.nimlib.sdk.qchat.enums.QChatChannelSyncMode;

/* JADX INFO: loaded from: classes4.dex */
public class QChatUpdateCategoryInfoOfChannelParam {
    private Long categoryId;

    @NonNull
    private final Long channelId;
    private QChatChannelSyncMode syncMode;

    public QChatUpdateCategoryInfoOfChannelParam(long j) {
        this.channelId = Long.valueOf(j);
    }

    public Long getCategoryId() {
        return this.categoryId;
    }

    @NonNull
    public Long getChannelId() {
        return this.channelId;
    }

    public QChatChannelSyncMode getSyncMode() {
        return this.syncMode;
    }

    public void setCategoryId(Long l) {
        this.categoryId = l;
    }

    public void setSyncMode(QChatChannelSyncMode qChatChannelSyncMode) {
        this.syncMode = qChatChannelSyncMode;
    }

    public QChatUpdateCategoryInfoOfChannelParam(long j, Long l, QChatChannelSyncMode qChatChannelSyncMode) {
        this.channelId = Long.valueOf(j);
        this.categoryId = l;
        this.syncMode = qChatChannelSyncMode;
    }
}
