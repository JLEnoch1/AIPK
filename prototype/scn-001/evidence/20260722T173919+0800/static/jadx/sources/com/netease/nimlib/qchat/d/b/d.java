package com.netease.nimlib.qchat.d.b;

/* JADX INFO: loaded from: classes4.dex */
public class d extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.netease.nimlib.push.packet.b.c f16335b;

    public d(com.netease.nimlib.push.packet.b.c cVar) {
        this.f16335b = cVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        bVar.a(this.f16335b);
        com.netease.nimlib.log.b.J("************ QChatAddChannelCategoryRoleRequest begin ****************");
        com.netease.nimlib.log.b.a(b(), c(), "property", this.f16335b);
        com.netease.nimlib.log.b.J("************ QChatAddChannelCategoryRoleRequest end ****************");
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return (byte) 24;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 83;
    }
}
