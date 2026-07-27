package com.netease.nimlib.biz.d.l;

/* JADX INFO: loaded from: classes4.dex */
public class t extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f14576b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f14577c;
    private long d;
    private String e;
    private int f;
    private boolean g;

    public t(long j, long j2, long j3, String str, int i, boolean z) {
        this.f14576b = j;
        this.f14577c = j2;
        this.d = j3;
        this.e = str;
        this.f = i;
        this.g = z;
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        bVar.a(this.f14576b);
        bVar.a(this.f14577c);
        bVar.a(this.d);
        bVar.a(this.e);
        bVar.a(this.f);
        bVar.a(this.g);
        com.netease.nimlib.log.b.J("************SearchRoamingTeamMsgRequest begin ****************");
        com.netease.nimlib.log.b.a(b(), c(), "tid = " + this.f14576b);
        com.netease.nimlib.log.b.a(b(), c(), "fromTime = " + this.f14577c);
        com.netease.nimlib.log.b.a(b(), c(), "endTime = " + this.d);
        com.netease.nimlib.log.b.a(b(), c(), "keyword = " + this.e);
        com.netease.nimlib.log.b.a(b(), c(), "limit = " + this.f);
        com.netease.nimlib.log.b.a(b(), c(), "reverse = " + this.g);
        com.netease.nimlib.log.b.J("************ SearchRoamingTeamMsgRequest end ******************");
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return com.netease.nimlib.v2.l.a.b(m());
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 24;
    }
}
