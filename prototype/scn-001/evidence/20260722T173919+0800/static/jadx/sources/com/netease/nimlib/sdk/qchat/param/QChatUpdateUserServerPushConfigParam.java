package com.netease.nimlib.sdk.qchat.param;

import androidx.annotation.NonNull;
import com.netease.nimlib.sdk.qchat.enums.QChatPushMsgType;

/* JADX INFO: loaded from: classes4.dex */
public class QChatUpdateUserServerPushConfigParam extends QChatUpdateUserPushConfigParam {

    @NonNull
    private final Long serverId;

    public QChatUpdateUserServerPushConfigParam(@NonNull long j, @NonNull QChatPushMsgType qChatPushMsgType) {
        super(qChatPushMsgType);
        this.serverId = Long.valueOf(j);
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

    public boolean isValid() {
        return this.serverId.longValue() > 0 && getPushMsgType() != null;
    }

    public String toString() {
        return "QChatUpdateUserServerPushConfigParam{pushMsgType=" + this.pushMsgType + ", serverId=" + this.serverId + '}';
    }
}
