package com.netease.nimlib.sdk.qchat.param;

import androidx.annotation.NonNull;
import com.netease.nimlib.sdk.qchat.enums.QChatChannelBlackWhiteOperateType;
import com.netease.nimlib.sdk.qchat.enums.QChatChannelBlackWhiteType;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class QChatUpdateChannelCategoryBlackWhiteMembersParam {

    @NonNull
    private final Long categoryId;

    @NonNull
    private final QChatChannelBlackWhiteOperateType operateType;

    @NonNull
    private final Long serverId;

    @NonNull
    private final List<String> toAccids;

    @NonNull
    private final QChatChannelBlackWhiteType type;

    public QChatUpdateChannelCategoryBlackWhiteMembersParam(@NonNull Long l, @NonNull Long l2, @NonNull QChatChannelBlackWhiteType qChatChannelBlackWhiteType, @NonNull QChatChannelBlackWhiteOperateType qChatChannelBlackWhiteOperateType, @NonNull List<String> list) {
        this.serverId = l;
        this.categoryId = l2;
        this.type = qChatChannelBlackWhiteType;
        this.operateType = qChatChannelBlackWhiteOperateType;
        this.toAccids = list;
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
    public Long getServerId() {
        return this.serverId;
    }

    @NonNull
    public List<String> getToAccids() {
        return this.toAccids;
    }

    @NonNull
    public QChatChannelBlackWhiteType getType() {
        return this.type;
    }
}
