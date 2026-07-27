package com.netease.nimlib.sdk.qchat.result;

import com.netease.nimlib.sdk.qchat.model.QChatChannelRole;
import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public class QChatUpdateChannelRoleResult implements Serializable {
    private final QChatChannelRole role;

    public QChatUpdateChannelRoleResult(QChatChannelRole qChatChannelRole) {
        this.role = qChatChannelRole;
    }

    public QChatChannelRole getRole() {
        return this.role;
    }

    public String toString() {
        return "QChatUpdateChannelRoleResult{role=" + this.role + '}';
    }
}
