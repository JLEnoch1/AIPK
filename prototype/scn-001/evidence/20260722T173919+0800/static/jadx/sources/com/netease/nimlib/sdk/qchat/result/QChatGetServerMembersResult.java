package com.netease.nimlib.sdk.qchat.result;

import com.netease.nimlib.sdk.qchat.model.QChatServerMember;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class QChatGetServerMembersResult implements Serializable {
    private final List<QChatServerMember> serverMembers;

    public QChatGetServerMembersResult(List<QChatServerMember> list) {
        this.serverMembers = list;
    }

    public List<QChatServerMember> getServerMembers() {
        return this.serverMembers;
    }

    public String toString() {
        return "QChatGetServerMembersResult{serverMembers=" + this.serverMembers + '}';
    }
}
