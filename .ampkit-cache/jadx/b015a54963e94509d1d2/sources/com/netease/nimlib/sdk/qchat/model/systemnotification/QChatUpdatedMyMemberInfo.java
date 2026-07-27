package com.netease.nimlib.sdk.qchat.model.systemnotification;

import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public interface QChatUpdatedMyMemberInfo extends Serializable {
    String getAvatar();

    String getNick();

    long getServerId();

    boolean isAvatarChanged();

    boolean isNickChanged();
}
