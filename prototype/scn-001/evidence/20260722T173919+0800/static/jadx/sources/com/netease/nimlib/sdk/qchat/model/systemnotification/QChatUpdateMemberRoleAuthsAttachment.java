package com.netease.nimlib.sdk.qchat.model.systemnotification;

import com.netease.nimlib.sdk.qchat.enums.QChatRoleOption;
import com.netease.nimlib.sdk.qchat.enums.QChatRoleResource;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public interface QChatUpdateMemberRoleAuthsAttachment extends QChatSystemNotificationAttachment {
    String getAccid();

    Long getChannelId();

    Long getServerId();

    Map<QChatRoleResource, QChatRoleOption> getUpdateAuths();
}
