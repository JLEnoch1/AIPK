package com.netease.nimlib.sdk.qchat.model;

import androidx.annotation.NonNull;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public class QChatChannelCategoryIdInfo implements Serializable {

    @NonNull
    private final Long categoryId;

    @NonNull
    private final Long serverId;

    public QChatChannelCategoryIdInfo(long j, long j2) {
        this.serverId = Long.valueOf(j);
        this.categoryId = Long.valueOf(j2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        QChatChannelCategoryIdInfo qChatChannelCategoryIdInfo = (QChatChannelCategoryIdInfo) obj;
        return Objects.equals(this.serverId, qChatChannelCategoryIdInfo.serverId) && Objects.equals(this.categoryId, qChatChannelCategoryIdInfo.categoryId);
    }

    @NonNull
    public Long getCategoryId() {
        return this.categoryId;
    }

    @NonNull
    public Long getServerId() {
        return this.serverId;
    }

    public int hashCode() {
        return Objects.hash(this.serverId, this.categoryId);
    }

    public String toString() {
        return "QChatChannelCategoryIdInfo{serverId=" + this.serverId + ", categoryId=" + this.categoryId + '}';
    }
}
