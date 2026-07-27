package com.netease.nimlib.chatroom.c;

/* JADX INFO: loaded from: classes4.dex */
public class g extends c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private byte f14908b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f14909c;
    private int d;

    public g(byte b2, long j, int i) {
        this.f14908b = b2;
        this.f14909c = j;
        this.d = i;
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        bVar.a(this.f14908b);
        bVar.a(this.f14909c);
        bVar.a(this.d);
        com.netease.nimlib.log.b.J("************ FetchMembersByPageRequest begin ****************");
        com.netease.nimlib.log.b.a(b(), c(), "type = " + ((int) this.f14908b));
        com.netease.nimlib.log.b.a(b(), c(), "time = " + this.f14909c);
        com.netease.nimlib.log.b.a(b(), c(), "limit = " + this.d);
        com.netease.nimlib.log.b.J("************ FetchMembersByPageRequest end ****************");
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 8;
    }
}
