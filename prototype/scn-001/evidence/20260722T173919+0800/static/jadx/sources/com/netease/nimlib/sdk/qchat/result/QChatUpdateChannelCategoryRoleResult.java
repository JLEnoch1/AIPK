package com.netease.nimlib.sdk.qchat.result;

import com.netease.nimlib.sdk.qchat.model.QChatChannelCategoryRole;
import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public class QChatUpdateChannelCategoryRoleResult implements Serializable {
    private final QChatChannelCategoryRole role;

    public QChatUpdateChannelCategoryRoleResult(QChatChannelCategoryRole qChatChannelCategoryRole) {
        this.role = qChatChannelCategoryRole;
    }

    public QChatChannelCategoryRole getRole() {
        return this.role;
    }

    public String toString() {
        return "QChatUpdateChannelCategoryRoleResult{role=" + this.role + '}';
    }
}
