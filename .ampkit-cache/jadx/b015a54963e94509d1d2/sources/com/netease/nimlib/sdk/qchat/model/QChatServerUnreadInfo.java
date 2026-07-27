package com.netease.nimlib.sdk.qchat.model;

import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public interface QChatServerUnreadInfo extends Serializable {
    int getMaxCount();

    int getMentionedCount();

    long getServerId();

    int getUnreadCount();
}
