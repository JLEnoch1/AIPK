package com.netease.nimlib.sdk.qchat.param;

import androidx.annotation.NonNull;
import com.netease.nimlib.sdk.qchat.enums.QChatChannelBlackWhiteOperateType;
import com.netease.nimlib.sdk.qchat.enums.QChatChannelBlackWhiteType;

/* JADX INFO: loaded from: classes4.dex */
public class QChatUpdateChannelCategoryBlackWhiteRolesParam {

    @NonNull
    private final Long categoryId;

    @NonNull
    private final QChatChannelBlackWhiteOperateType operateType;

    @NonNull
    private final Long roleId;

    @NonNull
    private final Long serverId;

    @NonNull
    private final QChatChannelBlackWhiteType type;

    public QChatUpdateChannelCategoryBlackWhiteRolesParam(@NonNull Long l, @NonNull Long l2, @NonNull QChatChannelBlackWhiteType qChatChannelBlackWhiteType, @NonNull QChatChannelBlackWhiteOperateType qChatChannelBlackWhiteOperateType, @NonNull Long l3) {
        this.serverId = l;
        this.categoryId = l2;
        this.type = qChatChannelBlackWhiteType;
        this.operateType = qChatChannelBlackWhiteOperateType;
        this.roleId = l3;
    }

    @NonNull
    public Long getCategoryId() {
        return this.categoryId;
    }

    @NonNull
    public QChatChannelBlackWhiteOperateType getOperateType() {
        return this.operateType;
    }

    @NonNull
    public Long getRoleId() {
        return this.roleId;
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
