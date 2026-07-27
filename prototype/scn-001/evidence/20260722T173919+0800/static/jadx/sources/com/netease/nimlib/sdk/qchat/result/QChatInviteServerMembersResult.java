package com.netease.nimlib.sdk.qchat.result;

import com.netease.nimlib.qchat.model.m;
import com.netease.nimlib.sdk.qchat.model.QChatInviteApplyServerMemberInfo;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class QChatInviteServerMembersResult implements Serializable {
    private List<String> bannedAccids;
    private final List<String> failedAccids;
    private QChatInviteApplyServerMemberInfo inviteServerMemberInfo;

    public QChatInviteServerMembersResult(List<String> list, List<String> list2, m mVar) {
        if (list != null) {
            this.failedAccids = new ArrayList(list);
        } else {
            this.failedAccids = new ArrayList(0);
        }
        if (list2 != null) {
            this.bannedAccids = new ArrayList(list2);
        } else {
            this.bannedAccids = new ArrayList(0);
        }
        this.inviteServerMemberInfo = mVar;
    }

    public List<String> getBannedAccids() {
        return this.bannedAccids;
    }

    public List<String> getFailedAccids() {
        return this.failedAccids;
    }

    public QChatInviteApplyServerMemberInfo getInviteServerMemberInfo() {
        return this.inviteServerMemberInfo;
    }

    public String toString() {
        return "QChatInviteServerMembersResult{failedAccids=" + this.failedAccids + ", bannedAccids=" + this.bannedAccids + ", inviteServerMemberInfo=" + this.inviteServerMemberInfo + '}';
    }
}
