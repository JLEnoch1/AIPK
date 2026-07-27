package com.netease.nimlib.sdk.qchat.model.systemnotification;

import com.netease.nimlib.sdk.qchat.model.QChatServer;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public interface QChatInviteServerMembersDoneAttachment extends QChatSystemNotificationAttachment {
    List<String> getInvitedAccids();

    Long getRequestId();

    QChatServer getServer();
}
