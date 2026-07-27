package com.netease.nimlib.sdk.qchat.model.systemnotification;

import com.netease.nimlib.sdk.qchat.model.QChatServer;

/* JADX INFO: loaded from: classes4.dex */
public interface QChatApplyJoinServerMemberDoneAttachment extends QChatSystemNotificationAttachment {
    Long getRequestId();

    QChatServer getServer();
}
