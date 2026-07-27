package com.netease.nimlib.sdk.qchat.model.systemnotification;

import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public interface QChatDeleteServerRoleMembersAttachment extends QChatSystemNotificationAttachment {
    List<String> getDeleteAccids();

    Long getRoleId();

    Long getServerId();
}
