package com.netease.nimlib.sdk.qchat.result;

import com.netease.nimlib.sdk.qchat.model.QChatMemberRole;
import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public class QChatAddMemberRoleResult implements Serializable {
    private final QChatMemberRole role;

    public QChatAddMemberRoleResult(QChatMemberRole qChatMemberRole) {
        this.role = qChatMemberRole;
    }

    public QChatMemberRole getRole() {
        return this.role;
    }

    public String toString() {
        return "QChatAddMemberRoleResult{role=" + this.role + '}';
    }
}
