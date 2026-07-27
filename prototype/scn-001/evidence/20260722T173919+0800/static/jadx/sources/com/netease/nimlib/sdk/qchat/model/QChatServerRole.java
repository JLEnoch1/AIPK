package com.netease.nimlib.sdk.qchat.model;

import com.netease.nimlib.sdk.qchat.enums.QChatRoleOption;
import com.netease.nimlib.sdk.qchat.enums.QChatRoleResource;
import com.netease.nimlib.sdk.qchat.enums.QChatRoleType;
import java.io.Serializable;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public interface QChatServerRole extends Serializable {
    long getCreateTime();

    String getExtension();

    String getIcon();

    long getMemberCount();

    String getName();

    long getPriority();

    Map<QChatRoleResource, QChatRoleOption> getResourceAuths();

    long getRoleId();

    long getServerId();

    QChatRoleType getType();

    long getUpdateTime();
}
