package com.netease.nimlib.biz.d.b;

/* JADX INFO: loaded from: classes4.dex */
public class c extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f14443b;

    public c(long j) {
        this.f14443b = j;
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        bVar.a(this.f14443b);
        com.netease.nimlib.log.b.J("************GetFriendsRequest begin ****************");
        com.netease.nimlib.log.b.a(b(), c(), "timetag = " + this.f14443b);
        com.netease.nimlib.log.b.J("************ GetFriendsRequest end ******************");
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return com.netease.nimlib.v2.l.a.g(m());
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 4;
    }
}
