package com.netease.nimlib.qchat.d.b;

/* JADX INFO: loaded from: classes4.dex */
public class c extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.netease.nimlib.push.packet.b.c f16297b;

    public c(com.netease.nimlib.push.packet.b.c cVar) {
        this.f16297b = cVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        bVar.a(this.f16297b);
        com.netease.nimlib.log.b.J("************ QChatAddChannelCategoryMemberRoleRequest begin ****************");
        com.netease.nimlib.log.b.a(b(), c(), "property", this.f16297b);
        com.netease.nimlib.log.b.J("************ QChatAddChannelCategoryMemberRoleRequest end ****************");
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return (byte) 24;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 87;
    }
}
