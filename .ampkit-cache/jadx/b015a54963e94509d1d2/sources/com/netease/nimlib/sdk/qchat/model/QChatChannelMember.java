package com.netease.nimlib.sdk.qchat.model;

import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public interface QChatChannelMember extends Serializable {
    String getAccid();

    String getAvatar();

    long getChannelId();

    long getCreateTime();

    String getNick();

    long getServerId();

    long getUpdateTime();
}
