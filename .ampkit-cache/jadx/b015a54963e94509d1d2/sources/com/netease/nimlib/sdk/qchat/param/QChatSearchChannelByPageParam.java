package com.netease.nimlib.sdk.qchat.param;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.netease.nimlib.o.w;
import com.netease.nimlib.sdk.qchat.enums.QChatChannelSearchSortEnum;

/* JADX INFO: loaded from: classes4.dex */
public class QChatSearchChannelByPageParam {
    private final boolean asc;
    private String cursor;

    @Nullable
    private Long endTime;

    @NonNull
    private final String keyword;

    @Nullable
    private Integer limit;

    @Nullable
    private Long serverId;
    private QChatChannelSearchSortEnum sort;

    @Nullable
    private Long startTime;

    public QChatSearchChannelByPageParam(@NonNull String str, boolean z) {
        this(str, z, null, null, null, null);
    }

    public String getCursor() {
        return this.cursor;
    }

    @Nullable
    public Long getEndTime() {
        return this.endTime;
    }

    public String getKeyword() {
        return this.keyword;
    }

    @Nullable
    public Integer getLimit() {
        return this.limit;
    }

    @Nullable
    public Long getServerId() {
        return this.serverId;
    }

    public QChatChannelSearchSortEnum getSort() {
        return this.sort;
    }

    @Nullable
    public Long getStartTime() {
        return this.startTime;
    }

    public boolean isAsc() {
        return this.asc;
    }

    public boolean isValid() {
        if (w.a((CharSequence) this.keyword)) {
            return false;
        }
        Long l = this.startTime;
        if (l != null && l.longValue() < 0) {
            return false;
        }
        Long l2 = this.endTime;
        if (l2 != null && l2.longValue() < 0) {
            return false;
        }
        Integer num = this.limit;
        if (num != null && num.intValue() < 0) {
            return false;
        }
        Long l3 = this.serverId;
        return l3 == null || l3.longValue() > 0;
    }

    public void setCursor(String str) {
        this.cursor = str;
    }

    public void setEndTime(@Nullable Long l) {
        this.endTime = l;
    }

    public void setLimit(@Nullable Integer num) {
        this.limit = num;
    }

    public void setServerId(@Nullable Long l) {
        this.serverId = l;
    }

    public void setSort(QChatChannelSearchSortEnum qChatChannelSearchSortEnum) {
        this.sort = qChatChannelSearchSortEnum;
    }

    public void setStartTime(@Nullable Long l) {
        this.startTime = l;
    }

    public String toString() {
        return "QChatSearchChannelByPageParam{keyword='" + this.keyword + "', asc=" + this.asc + ", startTime=" + this.startTime + ", endTime=" + this.endTime + ", limit=" + this.limit + ", serverId=" + this.serverId + '}';
    }

    public QChatSearchChannelByPageParam(@NonNull String str, boolean z, @Nullable Long l, @Nullable Long l2, @Nullable Integer num, @Nullable Long l3) {
        this.keyword = str;
        this.asc = z;
        this.startTime = l;
        this.endTime = l2;
        this.limit = num;
        this.serverId = l3;
    }

    public QChatSearchChannelByPageParam(@NonNull String str, boolean z, @Nullable Long l, @Nullable Long l2, @Nullable Integer num, @Nullable Long l3, @Nullable String str2) {
        this.keyword = str;
        this.asc = z;
        this.startTime = l;
        this.endTime = l2;
        this.limit = num;
        this.serverId = l3;
        this.cursor = str2;
    }

    public QChatSearchChannelByPageParam(@NonNull String str, boolean z, @Nullable Long l, @Nullable Long l2, @Nullable Integer num, @Nullable Long l3, QChatChannelSearchSortEnum qChatChannelSearchSortEnum, @Nullable String str2) {
        this.keyword = str;
        this.asc = z;
        this.startTime = l;
        this.endTime = l2;
        this.limit = num;
        this.serverId = l3;
        this.sort = qChatChannelSearchSortEnum;
        this.cursor = str2;
    }
}
