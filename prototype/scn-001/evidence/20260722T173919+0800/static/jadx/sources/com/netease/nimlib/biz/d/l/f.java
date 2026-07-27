package com.netease.nimlib.biz.d.l;

/* JADX INFO: loaded from: classes4.dex */
public class f extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.netease.nimlib.push.packet.b.c f14552b;

    public f(String str, Long l, boolean z) {
        com.netease.nimlib.push.packet.b.c cVar = new com.netease.nimlib.push.packet.b.c();
        this.f14552b = cVar;
        cVar.a(0, str);
        this.f14552b.a(1, l.longValue());
        if (z) {
            return;
        }
        this.f14552b.a(2, 1);
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        bVar.a(this.f14552b);
        com.netease.nimlib.log.b.J("************FetchTeamMsgAckDetailRequest begin ****************");
        com.netease.nimlib.log.b.a(b(), c(), "msg", this.f14552b);
        com.netease.nimlib.log.b.J("************ FetchTeamMsgAckDetailRequest end ******************");
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return com.netease.nimlib.v2.l.a.b(m());
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 30;
    }
}
