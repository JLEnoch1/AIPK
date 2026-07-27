package com.netease.nimlib.sdk.qchat.result;

import com.netease.nimlib.sdk.qchat.model.QChatServerRoleMember;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class QChatGetMembersFromServerRoleResult implements Serializable {
    private final List<QChatServerRoleMember> roleMemberList;

    public QChatGetMembersFromServerRoleResult(List<QChatServerRoleMember> list) {
        this.roleMemberList = list;
    }

    public List<QChatServerRoleMember> getRoleMemberList() {
        return this.roleMemberList;
    }

    public String toString() {
        return "QChatGetMembersFromServerRoleResult{roleMemberList=" + this.roleMemberList + '}';
    }
}
