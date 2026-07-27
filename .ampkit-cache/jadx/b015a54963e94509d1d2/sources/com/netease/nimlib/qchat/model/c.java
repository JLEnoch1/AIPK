package com.netease.nimlib.qchat.model;

import com.netease.nimlib.sdk.qchat.model.QChatBannedServerMember;

/* JADX INFO: loaded from: classes4.dex */
public class c implements QChatBannedServerMember {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f16550a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f16551b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f16552c;
    private long d;
    private boolean e;
    private long f;
    private long g;

    public static c a(com.netease.nimlib.push.packet.b.c cVar) {
        if (cVar == null) {
            return null;
        }
        c cVar2 = new c();
        cVar2.f16550a = cVar.e(1);
        cVar2.f16551b = cVar.c(3);
        cVar2.f16552c = cVar.c(4);
        cVar2.d = cVar.e(5);
        if (cVar.g(6)) {
            cVar2.e = cVar.d(6) != 0;
        } else {
            cVar2.e = true;
        }
        cVar2.f = cVar.e(7);
        cVar2.g = cVar.e(8);
        return cVar2;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatBannedServerMember
    public String getAccid() {
        return this.f16551b;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatBannedServerMember
    public long getBanTime() {
        return this.d;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatBannedServerMember
    public long getCreateTime() {
        return this.f;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatBannedServerMember
    public String getCustom() {
        return this.f16552c;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatBannedServerMember
    public long getServerId() {
        return this.f16550a;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatBannedServerMember
    public long getUpdateTime() {
        return this.g;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatBannedServerMember
    public boolean isValid() {
        return this.e;
    }
}
