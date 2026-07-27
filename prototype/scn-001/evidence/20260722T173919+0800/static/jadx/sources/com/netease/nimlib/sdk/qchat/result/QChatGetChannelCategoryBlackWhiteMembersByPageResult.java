package com.netease.nimlib.sdk.qchat.result;

import com.netease.nimlib.sdk.qchat.model.QChatServerMember;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class QChatGetChannelCategoryBlackWhiteMembersByPageResult extends QChatGetByPageResult implements Serializable {
    private List<QChatServerMember> memberList;

    public QChatGetChannelCategoryBlackWhiteMembersByPageResult(List<QChatServerMember> list) {
        this.memberList = list;
    }

    public List<QChatServerMember> getMemberList() {
        return this.memberList;
    }

    @Override // com.netease.nimlib.sdk.qchat.result.QChatGetByPageResult
    public String toString() {
        return "QChatGetChannelCategoryBlackWhiteMembersByPageResult{hasMore=" + this.hasMore + ", nextTimeTag=" + this.nextTimeTag + ", memberList=" + this.memberList + '}';
    }

    public QChatGetChannelCategoryBlackWhiteMembersByPageResult(boolean z, long j, List<QChatServerMember> list) {
        super(z, j);
        this.memberList = list;
    }
}
