package com.netease.nimlib.sdk.qchat.result;

import com.netease.nimlib.sdk.qchat.model.QChatChannelCategoryMemberRole;
import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public class QChatAddChannelCategoryMemberRoleResult implements Serializable {
    private final QChatChannelCategoryMemberRole role;

    public QChatAddChannelCategoryMemberRoleResult(QChatChannelCategoryMemberRole qChatChannelCategoryMemberRole) {
        this.role = qChatChannelCategoryMemberRole;
    }

    public QChatChannelCategoryMemberRole getRole() {
        return this.role;
    }

    public String toString() {
        return "QChatAddChannelCategoryMemberRoleResult{role=" + this.role + '}';
    }
}
