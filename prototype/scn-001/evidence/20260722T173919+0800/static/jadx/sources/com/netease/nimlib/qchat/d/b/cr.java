package com.netease.nimlib.qchat.d.b;

import androidx.annotation.NonNull;
import com.netease.nimlib.sdk.qchat.enums.QChatSubscribeOperateType;

/* JADX INFO: loaded from: classes4.dex */
public abstract class cr extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f16322b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final QChatSubscribeOperateType f16323c;

    protected cr(int i, QChatSubscribeOperateType qChatSubscribeOperateType) {
        this.f16322b = i;
        this.f16323c = qChatSubscribeOperateType;
    }

    @Override // com.netease.nimlib.biz.d.a
    @NonNull
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        com.netease.nimlib.push.packet.b.c cVar = new com.netease.nimlib.push.packet.b.c();
        cVar.a(1, this.f16322b);
        cVar.a(2, this.f16323c.getValue());
        bVar.a(cVar);
        com.netease.nimlib.log.b.a(b(), c(), "subReqProp", cVar);
        return a(bVar);
    }

    public abstract com.netease.nimlib.push.packet.c.b a(com.netease.nimlib.push.packet.c.b bVar);

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return (byte) 25;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 9;
    }

    public QChatSubscribeOperateType d() {
        return this.f16323c;
    }
}
