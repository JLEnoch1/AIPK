package com.netease.nimlib.sdk.qchat.result;

import com.netease.nimlib.sdk.qchat.model.QChatServerMember;
import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public class QChatUpdateServerMemberInfoResult implements Serializable {
    private QChatServerMember member;

    public QChatUpdateServerMemberInfoResult(QChatServerMember qChatServerMember) {
        this.member = qChatServerMember;
    }

    public QChatServerMember getMember() {
        return this.member;
    }

    public String toString() {
        return "QChatUpdateServerMemberInfoResult{member=" + this.member + '}';
    }
}
