package com.netease.nimlib.sdk.qchat.model;

import com.netease.nimlib.sdk.qchat.enums.QChatMemberType;
import com.netease.nimlib.sdk.qchat.enums.QChatRoleOption;
import com.netease.nimlib.sdk.qchat.enums.QChatRoleResource;
import java.io.Serializable;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public interface QChatMemberRole extends Serializable {
    String getAccid();

    String getAvatar();

    long getChannelId();

    long getCreateTime();

    String getCustom();

    long getId();

    String getInviter();

    Long getJointime();

    String getNick();

    Map<QChatRoleResource, QChatRoleOption> getResourceAuths();

    long getServerId();

    QChatMemberType getType();

    long getUpdateTime();
}
