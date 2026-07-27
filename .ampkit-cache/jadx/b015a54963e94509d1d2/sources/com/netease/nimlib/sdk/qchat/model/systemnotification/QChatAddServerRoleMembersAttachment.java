package com.netease.nimlib.sdk.qchat.model.systemnotification;

import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public interface QChatAddServerRoleMembersAttachment extends QChatSystemNotificationAttachment {
    List<String> getAddAccids();

    Long getRoleId();

    Long getServerId();
}
