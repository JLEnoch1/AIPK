package com.netease.nimlib.qchat.d.b;

/* JADX INFO: loaded from: classes4.dex */
public class bh extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.netease.nimlib.push.packet.b.c f16276b;

    public bh(long j, long j2, Integer num) {
        com.netease.nimlib.push.packet.b.c cVar = new com.netease.nimlib.push.packet.b.c();
        this.f16276b = cVar;
        cVar.a(1, j);
        cVar.a(2, j2);
        if (num != null) {
            cVar.a(3, num.intValue());
        }
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        bVar.a(this.f16276b);
        com.netease.nimlib.log.b.J("************ QChatGetServerMembersByPageRequest begin ****************");
        com.netease.nimlib.log.b.a(b(), c(), "property", this.f16276b);
        com.netease.nimlib.log.b.J("************ QChatGetServerMembersByPageRequest end ****************");
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return (byte) 24;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 47;
    }
}
