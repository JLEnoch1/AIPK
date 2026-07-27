package com.netease.nimlib.sdk.v2.message;

/* JADX INFO: loaded from: classes4.dex */
public interface V2NIMTeamMessageReadReceipt {
    String getConversationId();

    String getLatestReadAccount();

    String getMessageClientId();

    String getMessageServerId();

    int getReadCount();

    int getUnreadCount();
}
