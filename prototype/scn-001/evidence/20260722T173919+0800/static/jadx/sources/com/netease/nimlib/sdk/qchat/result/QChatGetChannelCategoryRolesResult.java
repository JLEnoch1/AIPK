package com.netease.nimlib.sdk.qchat.result;

import com.netease.nimlib.sdk.qchat.model.QChatChannelCategoryRole;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class QChatGetChannelCategoryRolesResult implements Serializable {
    private final List<QChatChannelCategoryRole> roleList;

    public QChatGetChannelCategoryRolesResult(List<QChatChannelCategoryRole> list) {
        this.roleList = list;
    }

    public List<QChatChannelCategoryRole> getRoleList() {
        return this.roleList;
    }

    public String toString() {
        return "QChatGetChannelCategoryRolesResult{roleList=" + this.roleList + '}';
    }
}
