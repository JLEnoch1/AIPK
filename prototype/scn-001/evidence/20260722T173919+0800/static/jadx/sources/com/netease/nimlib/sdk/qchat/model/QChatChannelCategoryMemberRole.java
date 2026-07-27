package com.netease.nimlib.sdk.qchat.model;

import com.netease.nimlib.sdk.qchat.enums.QChatMemberType;
import com.netease.nimlib.sdk.qchat.enums.QChatRoleOption;
import com.netease.nimlib.sdk.qchat.enums.QChatRoleResource;
import java.io.Serializable;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public interface QChatChannelCategoryMemberRole extends Serializable {
    String getAccid();

    String getAvatar();

    long getCategoryId();

    long getCreateTime();

    String getCustom();

    long getId();

    String getInviter();

    Long getJoinTime();

    String getNick();

    Map<QChatRoleResource, QChatRoleOption> getResourceAuths();

    long getServerId();

    QChatMemberType getType();

    long getUpdateTime();
}
