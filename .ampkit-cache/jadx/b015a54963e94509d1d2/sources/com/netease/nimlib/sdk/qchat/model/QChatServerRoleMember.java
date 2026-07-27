package com.netease.nimlib.sdk.qchat.model;

import com.netease.nimlib.sdk.qchat.enums.QChatMemberType;
import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public interface QChatServerRoleMember extends Serializable {
    String getAccid();

    String getAvatar();

    long getCreateTime();

    String getCustom();

    String getInviter();

    Long getJointime();

    String getNick();

    long getRoleId();

    long getServerId();

    QChatMemberType getType();

    long getUpdateTime();
}
