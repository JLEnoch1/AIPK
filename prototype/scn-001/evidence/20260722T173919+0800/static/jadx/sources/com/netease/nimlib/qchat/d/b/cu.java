package com.netease.nimlib.qchat.d.b;

import androidx.annotation.NonNull;
import com.netease.nimlib.sdk.qchat.enums.QChatSubscribeOperateType;
import com.umeng.analytics.pro.ei;

/* JADX INFO: loaded from: classes4.dex */
public abstract class cu extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f16326b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final QChatSubscribeOperateType f16327c;

    public cu(int i, QChatSubscribeOperateType qChatSubscribeOperateType) {
        this.f16326b = i;
        this.f16327c = qChatSubscribeOperateType;
    }

    @Override // com.netease.nimlib.biz.d.a
    @NonNull
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        com.netease.nimlib.push.packet.b.c cVar = new com.netease.nimlib.push.packet.b.c();
        cVar.a(1, this.f16326b);
        cVar.a(2, this.f16327c.getValue());
        bVar.a(cVar);
        com.netease.nimlib.log.b.a(b(), c(), "subReqProp", cVar);
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return (byte) 24;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return ei.m;
    }

    public int e() {
        return this.f16326b;
    }

    public QChatSubscribeOperateType f() {
        return this.f16327c;
    }
}
