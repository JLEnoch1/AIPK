package com.netease.nimlib.sdk.qchat.result;

import com.netease.nimlib.sdk.qchat.model.QChatServerRole;
import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public class QChatUpdateServerRoleResult implements Serializable {
    private final QChatServerRole role;

    public QChatUpdateServerRoleResult(QChatServerRole qChatServerRole) {
        this.role = qChatServerRole;
    }

    public QChatServerRole getRole() {
        return this.role;
    }

    public String toString() {
        return "QChatUpdateServerRoleResult{role=" + this.role + '}';
    }
}
