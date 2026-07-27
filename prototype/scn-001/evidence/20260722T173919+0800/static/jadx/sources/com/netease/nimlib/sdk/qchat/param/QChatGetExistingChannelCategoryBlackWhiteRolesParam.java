package com.netease.nimlib.sdk.qchat.param;

import androidx.annotation.NonNull;
import com.netease.nimlib.sdk.qchat.enums.QChatChannelBlackWhiteType;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class QChatGetExistingChannelCategoryBlackWhiteRolesParam {

    @NonNull
    private final Long categoryId;

    @NonNull
    private final List<Long> roleIds;

    @NonNull
    private final Long serverId;

    @NonNull
    private final QChatChannelBlackWhiteType type;

    public QChatGetExistingChannelCategoryBlackWhiteRolesParam(@NonNull Long l, @NonNull Long l2, @NonNull QChatChannelBlackWhiteType qChatChannelBlackWhiteType, @NonNull List<Long> list) {
        this.serverId = l;
        this.categoryId = l2;
        this.type = qChatChannelBlackWhiteType;
        this.roleIds = list;
    }

    @NonNull
    public Long getCategoryId() {
        return this.categoryId;
    }

    @NonNull
    public List<Long> getRoleIds() {
        return this.roleIds;
    }

    @NonNull
    public Long getServerId() {
        return this.serverId;
    }

    @NonNull
    public QChatChannelBlackWhiteType getType() {
        return this.type;
    }
}
