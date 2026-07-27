package com.netease.nimlib.sdk.qchat.result;

import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public class QChatGenerateInviteCodeResult implements Serializable {
    private final long expireTime;
    private final String inviteCode;
    private final long requestId;
    private final long serverId;

    public QChatGenerateInviteCodeResult(long j, long j2, String str, long j3) {
        this.serverId = j;
        this.requestId = j2;
        this.inviteCode = str;
        this.expireTime = j3;
    }

    public long getExpireTime() {
        return this.expireTime;
    }

    public String getInviteCode() {
        return this.inviteCode;
    }

    public long getRequestId() {
        return this.requestId;
    }

    public long getServerId() {
        return this.serverId;
    }

    public String toString() {
        return "QChatGenerateInviteCodeResult{serverId=" + this.serverId + ", requestId=" + this.requestId + ", inviteCode='" + this.inviteCode + "', expireTime=" + this.expireTime + "}\n";
    }
}
