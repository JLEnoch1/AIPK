package com.netease.nimlib.sdk.qchat.param;

import androidx.annotation.NonNull;
import com.netease.nimlib.sdk.qchat.enums.QChatPushMsgType;

/* JADX INFO: loaded from: classes4.dex */
public class QChatUpdateUserChannelCategoryPushConfigParam extends QChatUpdateUserPushConfigParam {

    @NonNull
    private final Long categoryId;

    @NonNull
    private final Long serverId;

    public QChatUpdateUserChannelCategoryPushConfigParam(@NonNull long j, @NonNull Long l, @NonNull QChatPushMsgType qChatPushMsgType) {
        super(qChatPushMsgType);
        this.serverId = Long.valueOf(j);
        this.categoryId = l;
    }

    @NonNull
    public Long getCategoryId() {
        return this.categoryId;
    }

    @Override // com.netease.nimlib.sdk.qchat.param.QChatUpdateUserPushConfigParam
    @NonNull
    public QChatPushMsgType getPushMsgType() {
        return super.getPushMsgType();
    }

    @NonNull
    public Long getServerId() {
        return this.serverId;
    }
}
