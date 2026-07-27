package com.netease.nimlib.qchat.d.b;

/* JADX INFO: loaded from: classes4.dex */
public class l extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.netease.nimlib.push.packet.b.c f16370b;

    public l(com.netease.nimlib.push.packet.b.c cVar) {
        this.f16370b = cVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        bVar.a(this.f16370b);
        com.netease.nimlib.log.b.J("************ QChatCheckPermissionsRequest begin ****************");
        com.netease.nimlib.log.b.a(b(), c(), "property", this.f16370b);
        com.netease.nimlib.log.b.J("************ QChatCheckPermissionsRequest end ****************");
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return (byte) 24;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 126;
    }
}
