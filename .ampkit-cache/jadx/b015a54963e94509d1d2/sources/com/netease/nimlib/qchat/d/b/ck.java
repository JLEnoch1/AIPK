package com.netease.nimlib.qchat.d.b;

/* JADX INFO: loaded from: classes4.dex */
public class ck extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.netease.nimlib.push.packet.b.c f16314b;

    public ck(com.netease.nimlib.push.packet.b.c cVar) {
        this.f16314b = cVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        bVar.a(this.f16314b);
        com.netease.nimlib.log.b.J("************ QChatSearchMsgByPageRequest begin ****************");
        com.netease.nimlib.log.b.a(b(), c(), "property", this.f16314b);
        com.netease.nimlib.log.b.J("************ QChatSearchMsgByPageRequest end ****************");
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return (byte) 24;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 94;
    }
}
