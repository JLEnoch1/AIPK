package com.netease.nimlib.sdk.qchat.result;

import com.netease.nimlib.sdk.qchat.model.QChatChannelRole;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class QChatGetExistingChannelRolesByServerRoleIdsResult implements Serializable {
    private final List<QChatChannelRole> roleList;

    public QChatGetExistingChannelRolesByServerRoleIdsResult(List<QChatChannelRole> list) {
        this.roleList = list;
    }

    public List<QChatChannelRole> getRoleList() {
        return this.roleList;
    }

    public String toString() {
        return "QChatGetExistingChannelRolesByServerRoleIdsResult{roleList=" + this.roleList + '}';
    }
}
