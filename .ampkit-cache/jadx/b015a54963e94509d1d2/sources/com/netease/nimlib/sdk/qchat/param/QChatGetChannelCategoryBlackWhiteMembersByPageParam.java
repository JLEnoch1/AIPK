package com.netease.nimlib.sdk.qchat.param;

import androidx.annotation.NonNull;
import com.netease.nimlib.sdk.qchat.enums.QChatChannelBlackWhiteType;

/* JADX INFO: loaded from: classes4.dex */
public class QChatGetChannelCategoryBlackWhiteMembersByPageParam {

    @NonNull
    private final Long categoryId;
    private Integer limit;

    @NonNull
    private final Long serverId;

    @NonNull
    private final Long timeTag;

    @NonNull
    private final QChatChannelBlackWhiteType type;

    public QChatGetChannelCategoryBlackWhiteMembersByPageParam(@NonNull Long l, @NonNull Long l2, @NonNull QChatChannelBlackWhiteType qChatChannelBlackWhiteType, @NonNull Long l3) {
        this.serverId = l;
        this.categoryId = l2;
        this.type = qChatChannelBlackWhiteType;
        this.timeTag = l3;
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

    @NonNull
    public QChatChannelBlackWhiteType getType() {
        return this.type;
    }

    public void setLimit(Integer num) {
        this.limit = num;
    }
}
