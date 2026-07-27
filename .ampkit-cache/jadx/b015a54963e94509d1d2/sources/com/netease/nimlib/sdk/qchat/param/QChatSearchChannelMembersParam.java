package com.netease.nimlib.sdk.qchat.param;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.netease.nimlib.o.w;

/* JADX INFO: loaded from: classes4.dex */
public class QChatSearchChannelMembersParam {
    private final long channelId;

    @NonNull
    private final String keyword;

    @Nullable
    private Integer limit;
    private final long serverId;

    public QChatSearchChannelMembersParam(long j, long j2, @NonNull String str) {
        this.serverId = j;
        this.channelId = j2;
        this.keyword = str;
    }

    public long getChannelId() {
        return this.channelId;
    }

    public String getKeyword() {
        return this.keyword;
    }

    @Nullable
    public Integer getLimit() {
        return this.limit;
    }

    public long getServerId() {
        return this.serverId;
    }

    public boolean isValid() {
        if (w.a((CharSequence) this.keyword) || this.serverId <= 0 || this.channelId <= 0) {
            return false;
        }
        Integer num = this.limit;
        return num == null || num.intValue() >= 0;
    }

    public void setLimit(@Nullable Integer num) {
        this.limit = num;
    }

    public String toString() {
        return "QChatSearchChannelMembersParam{serverId=" + this.serverId + ", channelId=" + this.channelId + ", keyword='" + this.keyword + "', limit=" + this.limit + '}';
    }
}
