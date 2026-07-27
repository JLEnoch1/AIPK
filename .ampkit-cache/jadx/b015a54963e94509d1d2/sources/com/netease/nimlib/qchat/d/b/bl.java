package com.netease.nimlib.qchat.d.b;

/* JADX INFO: loaded from: classes4.dex */
public class bl extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.netease.nimlib.push.packet.b.c f16280b;

    public bl(long j, Integer num) {
        com.netease.nimlib.push.packet.b.c cVar = new com.netease.nimlib.push.packet.b.c();
        this.f16280b = cVar;
        cVar.a(1, j);
        if (num != null) {
            cVar.a(2, num.intValue());
        }
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        bVar.a(this.f16280b);
        com.netease.nimlib.log.b.J("************ QChatGetServersByPageRequest begin ****************");
        com.netease.nimlib.log.b.a(b(), c(), "property", this.f16280b);
        com.netease.nimlib.log.b.J("************ QChatGetServersByPageRequest end ****************");
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return (byte) 24;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 35;
    }
}
