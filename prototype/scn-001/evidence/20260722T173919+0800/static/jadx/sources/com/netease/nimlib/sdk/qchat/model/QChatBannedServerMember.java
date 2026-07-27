package com.netease.nimlib.sdk.qchat.model;

import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public interface QChatBannedServerMember extends Serializable {
    String getAccid();

    long getBanTime();

    long getCreateTime();

    String getCustom();

    long getServerId();

    long getUpdateTime();

    boolean isValid();
}
