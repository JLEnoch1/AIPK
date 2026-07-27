package com.netease.nimlib.qchat.model;

import com.netease.nimlib.sdk.qchat.model.QChatInviteApplyServerMemberInfo;

/* JADX INFO: loaded from: classes4.dex */
public class m implements QChatInviteApplyServerMemberInfo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f16580a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f16581b;

    public static m a(com.netease.nimlib.push.packet.b.c cVar) {
        if (cVar == null) {
            return null;
        }
        m mVar = new m();
        mVar.f16580a = cVar.e(1);
        mVar.f16581b = cVar.e(2);
        return mVar;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatInviteApplyServerMemberInfo
    public long getExpireTime() {
        return this.f16581b;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatInviteApplyServerMemberInfo
    public long getRequestId() {
        return this.f16580a;
    }
}
