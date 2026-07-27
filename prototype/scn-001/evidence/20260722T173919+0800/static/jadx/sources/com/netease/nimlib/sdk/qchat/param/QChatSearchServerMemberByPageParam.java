package com.netease.nimlib.sdk.qchat.param;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.netease.nimlib.o.w;

/* JADX INFO: loaded from: classes4.dex */
public class QChatSearchServerMemberByPageParam {

    @NonNull
    private final String keyword;

    @Nullable
    private Integer limit;
    private final long serverId;

    public QChatSearchServerMemberByPageParam(@NonNull String str, long j) {
        this(str, j, null);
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
        if (w.a((CharSequence) this.keyword) || this.serverId <= 0) {
            return false;
        }
        Integer num = this.limit;
        return num == null || num.intValue() >= 0;
    }

    public void setLimit(@Nullable Integer num) {
        this.limit = num;
    }

    public String toString() {
        return "QChatSearchServerMemberByPageParam{keyword='" + this.keyword + "', serverId=" + this.serverId + ", limit=" + this.limit + '}';
    }

    public QChatSearchServerMemberByPageParam(@NonNull String str, long j, @Nullable Integer num) {
        this.keyword = str;
        this.serverId = j;
        this.limit = num;
    }
}
