package com.netease.nimlib.qchat.model;

import com.netease.nimlib.sdk.qchat.model.QChatInviteApplyServerMemberInfo;

/* JADX INFO: loaded from: classes4.dex */
public class a implements QChatInviteApplyServerMemberInfo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f16529a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f16530b;

    public static a a(com.netease.nimlib.push.packet.b.c cVar) {
        if (cVar == null) {
            return null;
        }
        a aVar = new a();
        aVar.f16529a = cVar.e(1);
        aVar.f16530b = cVar.e(2);
        return aVar;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatInviteApplyServerMemberInfo
    public long getExpireTime() {
        return this.f16530b;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatInviteApplyServerMemberInfo
    public long getRequestId() {
        return this.f16529a;
    }
}
