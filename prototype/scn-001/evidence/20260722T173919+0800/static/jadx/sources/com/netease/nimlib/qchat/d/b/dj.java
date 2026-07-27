package com.netease.nimlib.qchat.d.b;

import com.netease.nimlib.sdk.qchat.enums.QChatPushMsgType;

/* JADX INFO: loaded from: classes4.dex */
public class dj extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.netease.nimlib.qchat.model.t f16345b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.netease.nimlib.push.packet.b.c f16346c;

    public dj(com.netease.nimlib.qchat.model.t tVar) {
        this.f16345b = tVar;
        com.netease.nimlib.push.packet.b.c cVar = new com.netease.nimlib.push.packet.b.c();
        this.f16346c = cVar;
        cVar.a(1, tVar.isPushShowNoDetail() ? 2 : 1);
        this.f16346c.a(2, tVar.isNoDisturbOpen() ? 1 : 2);
        this.f16346c.a(3, tVar.a());
        this.f16346c.a(4, tVar.b());
        this.f16346c.a(5, tVar.c());
        this.f16346c.a(6, tVar.d());
        QChatPushMsgType pushMsgType = tVar.getPushMsgType();
        if (pushMsgType != null) {
            this.f16346c.a(7, pushMsgType.getValue());
        }
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        bVar.a(this.f16346c);
        com.netease.nimlib.log.b.J("************ QChatUpdateDndPushConfigRequest begin ****************");
        com.netease.nimlib.log.b.a(b(), c(), "property", this.f16346c);
        com.netease.nimlib.log.b.J("************ QChatUpdateDndPushConfigRequest end ****************");
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return (byte) 24;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 29;
    }

    public com.netease.nimlib.qchat.model.t d() {
        return this.f16345b;
    }
}
