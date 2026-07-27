package com.netease.nimlib.sdk.qchat.result;

import com.netease.nimlib.sdk.qchat.model.QChatServerRole;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class QChatGetChannelCategoryBlackWhiteRolesByPageResult extends QChatGetByPageResult implements Serializable {
    private List<QChatServerRole> roleList;

    public QChatGetChannelCategoryBlackWhiteRolesByPageResult(List<QChatServerRole> list) {
        this.roleList = list;
    }

    public List<QChatServerRole> getRoleList() {
        return this.roleList;
    }

    @Override // com.netease.nimlib.sdk.qchat.result.QChatGetByPageResult
    public String toString() {
        return "QChatGetChannelCategoryBlackWhiteRolesByPageResult{hasMore=" + this.hasMore + ", nextTimeTag=" + this.nextTimeTag + ", roleList=" + this.roleList + '}';
    }

    public QChatGetChannelCategoryBlackWhiteRolesByPageResult(boolean z, long j, List<QChatServerRole> list) {
        super(z, j);
        this.roleList = list;
    }
}
