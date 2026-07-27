package com.netease.nimlib.sdk.qchat.model;

import com.netease.nimlib.sdk.qchat.enums.QChatRoleOption;
import com.netease.nimlib.sdk.qchat.enums.QChatRoleResource;
import com.netease.nimlib.sdk.qchat.enums.QChatRoleType;
import java.io.Serializable;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public interface QChatChannelCategoryRole extends Serializable {
    long getCategoryId();

    long getCreateTime();

    String getExt();

    String getIcon();

    String getName();

    long getParentRoleId();

    Map<QChatRoleResource, QChatRoleOption> getResourceAuths();

    long getRoleId();

    long getServerId();

    QChatRoleType getType();

    long getUpdateTime();
}
